package com.clinic.repository;

import com.clinic.exception.DatabaseException;
import com.clinic.model.DoctorAvailability;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Repository class for DoctorAvailability entity.
 * Demonstrates: Generics, Exception handling
 */
public class DoctorAvailabilityRepository extends GenericRepository<DoctorAvailability> {

    public DoctorAvailabilityRepository() throws DatabaseException {
        super();
    }

    @Override
    public List<DoctorAvailability> findAll() throws DatabaseException {
        String sql = "SELECT da.availability_id, da.doctor_id, d.name as doctor_name, " +
                "da.available_date, da.is_available " +
                "FROM doctor_availability da " +
                "JOIN doctors d ON da.doctor_id = d.doctor_id " +
                "ORDER BY da.available_date, d.name";
        return executeQuery(sql);
    }

    @Override
    public Optional<DoctorAvailability> findById(int id) throws DatabaseException {
        String sql = "SELECT da.availability_id, da.doctor_id, d.name as doctor_name, " +
                "da.available_date, da.is_available " +
                "FROM doctor_availability da " +
                "JOIN doctors d ON da.doctor_id = d.doctor_id " +
                "WHERE da.availability_id = ?";
        List<DoctorAvailability> results = executeQuery(sql, id);
        return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
    }

    /**
     * Find availability for a specific doctor
     * 
     * @param doctorId The doctor ID
     * @return List of availability records for the doctor
     * @throws DatabaseException if database error occurs
     */
    public List<DoctorAvailability> findByDoctorId(int doctorId) throws DatabaseException {
        String sql = "SELECT da.availability_id, da.doctor_id, d.name as doctor_name, " +
                "da.available_date, da.is_available " +
                "FROM doctor_availability da " +
                "JOIN doctors d ON da.doctor_id = d.doctor_id " +
                "WHERE da.doctor_id = ? " +
                "ORDER BY da.available_date";
        return executeQuery(sql, doctorId);
    }

    /**
     * Find available dates for a specific doctor
     * 
     * @param doctorId The doctor ID
     * @return List of available dates
     * @throws DatabaseException if database error occurs
     */
    public List<DoctorAvailability> findAvailableDatesByDoctorId(int doctorId) throws DatabaseException {
        String sql = "SELECT da.availability_id, da.doctor_id, d.name as doctor_name, " +
                "da.available_date, da.is_available " +
                "FROM doctor_availability da " +
                "JOIN doctors d ON da.doctor_id = d.doctor_id " +
                "WHERE da.doctor_id = ? AND da.is_available = true AND da.available_date >= CURRENT_DATE " +
                "ORDER BY da.available_date";
        return executeQuery(sql, doctorId);
    }

    /**
     * Find all available dates across all doctors
     * 
     * @return List of all available dates
     * @throws DatabaseException if database error occurs
     */
    public List<DoctorAvailability> findAllAvailable() throws DatabaseException {
        String sql = "SELECT da.availability_id, da.doctor_id, d.name as doctor_name, " +
                "da.available_date, da.is_available " +
                "FROM doctor_availability da " +
                "JOIN doctors d ON da.doctor_id = d.doctor_id " +
                "WHERE da.is_available = true AND da.available_date >= CURRENT_DATE " +
                "ORDER BY da.available_date, d.name";
        return executeQuery(sql);
    }

    /**
     * Check if a specific date is available for a doctor
     * 
     * @param doctorId The doctor ID
     * @param date     The date to check
     * @return true if the date is available
     * @throws DatabaseException if database error occurs
     */
    public boolean isDateAvailable(int doctorId, LocalDate date) throws DatabaseException {
        String sql = "SELECT is_available FROM doctor_availability WHERE doctor_id = ? AND available_date = ?";
        try (java.sql.PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, doctorId);
            stmt.setObject(2, date);
            try (java.sql.ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getBoolean("is_available");
                }
                return false;
            }
        } catch (java.sql.SQLException e) {
            throw new DatabaseException("Error checking availability: " + e.getMessage(), e);
        }
    }

    /**
     * Mark a date as unavailable (booked)
     * 
     * @param doctorId The doctor ID
     * @param date     The date to mark as unavailable
     * @return true if update was successful
     * @throws DatabaseException if database error occurs
     */
    public boolean markAsUnavailable(int doctorId, LocalDate date) throws DatabaseException {
        String sql = "UPDATE doctor_availability SET is_available = false " +
                "WHERE doctor_id = ? AND available_date = ?";
        int result = executeUpdate(sql, doctorId, date);
        return result > 0;
    }

    /**
     * Mark a date as available (cancelled)
     * 
     * @param doctorId The doctor ID
     * @param date     The date to mark as available
     * @return true if update was successful
     * @throws DatabaseException if database error occurs
     */
    public boolean markAsAvailable(int doctorId, LocalDate date) throws DatabaseException {
        String sql = "UPDATE doctor_availability SET is_available = true " +
                "WHERE doctor_id = ? AND available_date = ?";
        int result = executeUpdate(sql, doctorId, date);
        return result > 0;
    }

    @Override
    public DoctorAvailability save(DoctorAvailability availability) throws DatabaseException {
        String sql = "INSERT INTO doctor_availability (doctor_id, available_date, is_available) " +
                "VALUES (?, ?, ?)";
        int generatedId = executeUpdate(sql, availability.getDoctorId(),
                availability.getAvailableDate(),
                availability.isAvailable());
        availability.setAvailabilityId(generatedId);
        return availability;
    }

    @Override
    public boolean update(DoctorAvailability availability) throws DatabaseException {
        String sql = "UPDATE doctor_availability SET doctor_id = ?, available_date = ?, " +
                "is_available = ? WHERE availability_id = ?";
        int result = executeUpdate(sql, availability.getDoctorId(),
                availability.getAvailableDate(),
                availability.isAvailable(),
                availability.getAvailabilityId());
        return result > 0;
    }

    @Override
    public boolean delete(int id) throws DatabaseException {
        String sql = "DELETE FROM doctor_availability WHERE availability_id = ?";
        int result = executeUpdate(sql, id);
        return result > 0;
    }

    @Override
    protected DoctorAvailability mapResultSet(ResultSet rs) throws SQLException {
        DoctorAvailability availability = new DoctorAvailability();
        availability.setAvailabilityId(rs.getInt("availability_id"));
        availability.setDoctorId(rs.getInt("doctor_id"));
        availability.setDoctorName(rs.getString("doctor_name"));

        java.sql.Date date = rs.getDate("available_date");
        if (date != null) {
            availability.setAvailableDate(date.toLocalDate());
        }

        availability.setAvailable(rs.getBoolean("is_available"));
        return availability;
    }
}