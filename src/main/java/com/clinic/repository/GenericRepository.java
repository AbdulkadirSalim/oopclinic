package com.clinic.repository;

import com.clinic.exception.DatabaseException;
import com.clinic.util.DatabaseConfig;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Generic repository class for database operations.
 * Demonstrates: Generics, Exception handling
 * 
 * @param <T> The entity type
 */
public abstract class GenericRepository<T> {

    protected Connection connection;

    public GenericRepository() throws DatabaseException {
        try {
            Class.forName(DatabaseConfig.getDriver());
            this.connection = DriverManager.getConnection(
                    DatabaseConfig.getDatabaseUrl(),
                    DatabaseConfig.getUsername(),
                    DatabaseConfig.getPassword());
        } catch (ClassNotFoundException e) {
            throw new DatabaseException("Database driver not found", e);
        } catch (SQLException e) {
            throw new DatabaseException("Failed to connect to database", e, e.getSQLState());
        }
    }

    /**
     * Find all records of type T
     * 
     * @return List of all entities
     * @throws DatabaseException if database error occurs
     */
    public abstract List<T> findAll() throws DatabaseException;

    /**
     * Find a record by ID
     * 
     * @param id The ID to search for
     * @return Optional containing the entity if found
     * @throws DatabaseException if database error occurs
     */
    public abstract Optional<T> findById(int id) throws DatabaseException;

    /**
     * Save a new entity
     * 
     * @param entity The entity to save
     * @return The saved entity with generated ID
     * @throws DatabaseException if database error occurs
     */
    public abstract T save(T entity) throws DatabaseException;

    /**
     * Update an existing entity
     * 
     * @param entity The entity to update
     * @return true if update was successful
     * @throws DatabaseException if database error occurs
     */
    public abstract boolean update(T entity) throws DatabaseException;

    /**
     * Delete an entity by ID
     * 
     * @param id The ID of the entity to delete
     * @return true if deletion was successful
     * @throws DatabaseException if database error occurs
     */
    public abstract boolean delete(int id) throws DatabaseException;

    /**
     * Execute a query and return results
     * 
     * @param sql    The SQL query
     * @param params Query parameters
     * @return List of results
     * @throws DatabaseException if database error occurs
     */
    protected List<T> executeQuery(String sql, Object... params) throws DatabaseException {
        List<T> results = new ArrayList<>();
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            setParameters(stmt, params);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    results.add(mapResultSet(rs));
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Query execution failed: " + e.getMessage(), e, e.getSQLState());
        }
        return results;
    }

    /**
     * Execute an update (INSERT, UPDATE, DELETE)
     * 
     * @param sql    The SQL statement
     * @param params Statement parameters
     * @return Number of affected rows
     * @throws DatabaseException if database error occurs
     */
    protected int executeUpdate(String sql, Object... params) throws DatabaseException {
        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            setParameters(stmt, params);
            int affectedRows = stmt.executeUpdate();

            // Get generated keys if it's an insert
            if (sql.trim().toUpperCase().startsWith("INSERT")) {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        return generatedKeys.getInt(1);
                    }
                }
            }
            return affectedRows;
        } catch (SQLException e) {
            throw new DatabaseException("Update execution failed: " + e.getMessage(), e, e.getSQLState());
        }
    }

    /**
     * Set parameters for a prepared statement
     * 
     * @param stmt   The prepared statement
     * @param params The parameters to set
     * @throws SQLException if parameter setting fails
     */
    protected void setParameters(PreparedStatement stmt, Object... params) throws SQLException {
        for (int i = 0; i < params.length; i++) {
            stmt.setObject(i + 1, params[i]);
        }
    }

    /**
     * Map a ResultSet to an entity
     * 
     * @param rs The ResultSet
     * @return The mapped entity
     * @throws SQLException if mapping fails
     */
    protected abstract T mapResultSet(ResultSet rs) throws SQLException;

    /**
     * Close the database connection
     */
    public void close() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            System.err.println("Error closing connection: " + e.getMessage());
        }
    }
}