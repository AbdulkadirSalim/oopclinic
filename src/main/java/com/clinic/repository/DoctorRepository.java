package com.clinic.repository;

import com.clinic.exception.DatabaseException;
import com.clinic.model.Doctor;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

/**
 * Repository class for Doctor entity.
 * Demonstrates: Generics, Exception handling
 */
public class DoctorRepository extends GenericRepository<Doctor> {

    public DoctorRepository() throws DatabaseException {
        super();
    }

    @Override
    public List<Doctor> findAll() throws DatabaseException {
        String sql = "SELECT doctor_id, name, specialization FROM doctors ORDER BY name";
        return executeQuery(sql);
    }

    @Override
    public Optional<Doctor> findById(int id) throws DatabaseException {
        String sql = "SELECT doctor_id, name, specialization FROM doctors WHERE doctor_id = ?";
        List<Doctor> results = executeQuery(sql, id);
        return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
    }

    /**
     * Find doctors by specialization
     * 
     * @param specialization The specialization to search for
     * @return List of doctors with the specified specialization
     * @throws DatabaseException if database error occurs
     */
    public List<Doctor> findBySpecialization(String specialization) throws DatabaseException {
        String sql = "SELECT doctor_id, name, specialization FROM doctors WHERE specialization = ? ORDER BY name";
        return executeQuery(sql, specialization);
    }

    @Override
    public Doctor save(Doctor doctor) throws DatabaseException {
        String sql = "INSERT INTO doctors (name, specialization) VALUES (?, ?)";
        int generatedId = executeUpdate(sql, doctor.getName(), doctor.getSpecialization());
        doctor.setId(generatedId);
        return doctor;
    }

    @Override
    public boolean update(Doctor doctor) throws DatabaseException {
        String sql = "UPDATE doctors SET name = ?, specialization = ? WHERE doctor_id = ?";
        int result = executeUpdate(sql, doctor.getName(), doctor.getSpecialization(), doctor.getId());
        return result > 0;
    }

    @Override
    public boolean delete(int id) throws DatabaseException {
        String sql = "DELETE FROM doctors WHERE doctor_id = ?";
        int result = executeUpdate(sql, id);
        return result > 0;
    }

    @Override
    protected Doctor mapResultSet(ResultSet rs) throws SQLException {
        Doctor doctor = new Doctor();
        doctor.setId(rs.getInt("doctor_id"));
        doctor.setName(rs.getString("name"));
        doctor.setSpecialization(rs.getString("specialization"));
        return doctor;
    }
}