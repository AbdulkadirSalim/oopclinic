package com.clinic.repository;

import com.clinic.exception.DatabaseException;
import com.clinic.model.Appointment;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Repository class for Appointment entity.
 * Demonstrates: Generics, Exception handling
 */
public class AppointmentRepository extends GenericRepository<Appointment> {

    public AppointmentRepository() throws DatabaseException {
        super();
    }

    @Override
    public List<Appointment> findAll() throws DatabaseException {
        String sql = "SELECT a.appointment_id, a.patient_id, p.name as patient_name, " +
                "a.doctor_id, d.name as doctor_name, a.appointment_date, a.status, a.created_at " +
                "FROM appointments a " +
                "JOIN patients p ON a.patient_id = p.patient_id " +
                "JOIN doctors d ON a.doctor_id = d.doctor_id " +
                "ORDER BY a.appointment_date DESC, a.appointment_id";
        return executeQuery(sql);
    }

    @Override
    public Optional<Appointment> findById(int id) throws DatabaseException {
        String sql = "SELECT a.appointment_id, a.patient_id, p.name as patient_name, " +
                "a.doctor_id, d.name as doctor_name, a.appointment_date, a.status, a.created_at " +
                "FROM appointments a " +
                "JOIN patients p ON a.patient_id = p.patient_id " +
                "JOIN doctors d ON a.doctor_id = d.doctor_id " +
                "WHERE a.appointment_id = ?";
        List<Appointment> results = executeQuery(sql, id);
        return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
    }

    /**
     * Find appointments by patient ID
     * 
     * @param patientId The patient ID
     * @return List of appointments for the patient
     * @throws DatabaseException if database error occurs
     */
    public List<Appointment> findByPatientId(int patientId) throws DatabaseException {
        String sql = "SELECT a.appointment_id, a.patient_id, p.name as patient_name, " +
                "a.doctor_id, d.name as doctor_name, a.appointment_date, a.status, a.created_at " +
                "FROM appointments a " +
                "JOIN patients p ON a.patient_id = p.patient_id " +
                "JOIN doctors d ON a.doctor_id = d.doctor_id " +
                "WHERE a.patient_id = ? " +
                "ORDER BY a.appointment_date DESC";
        return executeQuery(sql, patientId);
    }

    /**
     * Find appointments by doctor ID
     * 
     * @param doctorId The doctor ID
     * @return List of appointments for the doctor
     * @throws DatabaseException if database error occurs
     */
    public List<Appointment> findByDoctorId(int doctorId) throws DatabaseException {
        String sql = "SELECT a.appointment_id, a.patient_id, p.name as patient_name, " +
                "a.doctor_id, d.name as doctor_name, a.appointment_date, a.status, a.created_at " +
                "FROM appointments a " +
                "JOIN patients p ON a.patient_id = p.patient_id " +
                "JOIN doctors d ON a.doctor_id = d.doctor_id " +
                "WHERE a.doctor_id = ? " +
                "ORDER BY a.appointment_date DESC";
        return executeQuery(sql, doctorId);
    }

    /**
     * Find appointments by date
     * 
     * @param date The appointment date
     * @return List of appointments on the specified date
     * @throws DatabaseException if database error occurs
     */
    public List<Appointment> findByDate(LocalDate date) throws DatabaseException {
        String sql = "SELECT a.appointment_id, a.patient_id, p.name as patient_name, " +
                "a.doctor_id, d.name as doctor_name, a.appointment_date, a.status, a.created_at " +
                "FROM appointments a " +
                "JOIN patients p ON a.patient_id = p.patient_id " +
                "JOIN doctors d ON a.doctor_id = d.doctor_id " +
                "WHERE a.appointment_date = ? " +
                "ORDER BY a.appointment_id";
        return executeQuery(sql, date);
    }

    /**
     * Check if an appointment already exists for a doctor on a date
     * 
     * @param doctorId The doctor ID
     * @param date     The appointment date
     * @return true if an appointment exists
     * @throws DatabaseException if database error occurs
     */
    public boolean existsByDoctorAndDate(int doctorId, LocalDate date) throws DatabaseException {
        String sql = "SELECT COUNT(*) FROM appointments WHERE doctor_id = ? AND appointment_date = ?";
        try (java.sql.PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, doctorId);
            stmt.setObject(2, date);
            try (java.sql.ResultSet rs = stmt.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        } catch (java.sql.SQLException e) {
            throw new DatabaseException("Error checking appointment existence: " + e.getMessage(), e);
        }
    }

    @Override
    public Appointment save(Appointment appointment) throws DatabaseException {
        String sql = "INSERT INTO appointments (patient_id, doctor_id, appointment_date, status) " +
                "VALUES (?, ?, ?, ?)";
        int generatedId = executeUpdate(sql, appointment.getPatientId(),
                appointment.getDoctorId(),
                appointment.getAppointmentDate(),
                appointment.getStatus());
        appointment.setAppointmentId(generatedId);
        return appointment;
    }

    @Override
    public boolean update(Appointment appointment) throws DatabaseException {
        String sql = "UPDATE appointments SET patient_id = ?, doctor_id = ?, " +
                "appointment_date = ?, status = ? WHERE appointment_id = ?";
        int result = executeUpdate(sql, appointment.getPatientId(),
                appointment.getDoctorId(),
                appointment.getAppointmentDate(),
                appointment.getStatus(),
                appointment.getAppointmentId());
        return result > 0;
    }

    @Override
    public boolean delete(int id) throws DatabaseException {
        String sql = "DELETE FROM appointments WHERE appointment_id = ?";
        int result = executeUpdate(sql, id);
        return result > 0;
    }

    @Override
    protected Appointment mapResultSet(ResultSet rs) throws SQLException {
        Appointment appointment = new Appointment();
        appointment.setAppointmentId(rs.getInt("appointment_id"));
        appointment.setPatientId(rs.getInt("patient_id"));
        appointment.setPatientName(rs.getString("patient_name"));
        appointment.setDoctorId(rs.getInt("doctor_id"));
        appointment.setDoctorName(rs.getString("doctor_name"));

        java.sql.Date date = rs.getDate("appointment_date");
        if (date != null) {
            appointment.setAppointmentDate(date.toLocalDate());
        }

        appointment.setStatus(rs.getString("status"));

        Timestamp createdAt = rs.getTimestamp("created_at");
        if (createdAt != null) {
            appointment.setCreatedAt(createdAt.toLocalDateTime());
        }

        return appointment;
    }
}