package com.clinic.repository;

import com.clinic.exception.DatabaseException;
import com.clinic.model.Patient;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Repository class for Patient entity.
 * Demonstrates: Generics, Exception handling
 */
public class PatientRepository extends GenericRepository<Patient> {

    public PatientRepository() throws DatabaseException {
        super();
    }

    @Override
    public List<Patient> findAll() throws DatabaseException {
        String sql = "SELECT patient_id, name, date_of_birth, gender FROM patients ORDER BY name";
        return executeQuery(sql);
    }

    @Override
    public Optional<Patient> findById(int id) throws DatabaseException {
        String sql = "SELECT patient_id, name, date_of_birth, gender FROM patients WHERE patient_id = ?";
        List<Patient> results = executeQuery(sql, id);
        return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
    }

    /**
     * Find a patient by name
     * 
     * @param name The name to search for
     * @return Optional containing the patient if found
     * @throws DatabaseException if database error occurs
     */
    public Optional<Patient> findByName(String name) throws DatabaseException {
        String sql = "SELECT patient_id, name, date_of_birth, gender FROM patients WHERE LOWER(name) = LOWER(?)";
        List<Patient> results = executeQuery(sql, name);
        return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
    }

    @Override
    public Patient save(Patient patient) throws DatabaseException {
        String sql = "INSERT INTO patients (name, date_of_birth, gender) VALUES (?, ?, ?)";
        int generatedId = executeUpdate(sql, patient.getName(), patient.getDateOfBirth(), patient.getGender());
        patient.setId(generatedId);
        return patient;
    }

    @Override
    public boolean update(Patient patient) throws DatabaseException {
        String sql = "UPDATE patients SET name = ?, date_of_birth = ?, gender = ? WHERE patient_id = ?";
        int result = executeUpdate(sql, patient.getName(), patient.getDateOfBirth(), patient.getGender(),
                patient.getId());
        return result > 0;
    }

    @Override
    public boolean delete(int id) throws DatabaseException {
        String sql = "DELETE FROM patients WHERE patient_id = ?";
        int result = executeUpdate(sql, id);
        return result > 0;
    }

    @Override
    protected Patient mapResultSet(ResultSet rs) throws SQLException {
        Patient patient = new Patient();
        patient.setId(rs.getInt("patient_id"));
        patient.setName(rs.getString("name"));

        java.sql.Date dob = rs.getDate("date_of_birth");
        if (dob != null) {
            patient.setDateOfBirth(dob.toLocalDate());
        }

        patient.setGender(rs.getString("gender"));
        return patient;
    }
}