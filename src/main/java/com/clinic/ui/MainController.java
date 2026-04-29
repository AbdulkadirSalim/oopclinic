package com.clinic.ui;

import com.clinic.exception.DatabaseException;
import com.clinic.exception.ValidationException;
import com.clinic.model.*;
import com.clinic.repository.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Main controller for the Clinic Appointment System UI.
 * Demonstrates: Exception handling, Generics
 */
public class MainController {

    // Repository instances - using generics
    private PatientRepository patientRepository;
    private DoctorRepository doctorRepository;
    private DoctorAvailabilityRepository availabilityRepository;
    private AppointmentRepository appointmentRepository;

    // Observable lists for UI binding
    private ObservableList<Patient> patientList;
    private ObservableList<Doctor> doctorList;
    private ObservableList<DoctorAvailability> availabilityList;
    private ObservableList<Appointment> appointmentList;
    private ObservableList<String> availableDatesList;

    // FXML Injected Fields - Register Patient Tab
    @FXML
    private TextField patientNameField;
    @FXML
    private DatePicker patientDobPicker;
    @FXML
    private ComboBox<String> genderComboBox;
    @FXML
    private Label patientMessageLabel;
    @FXML
    private TableView<Patient> patientTableView;

    // Doctors & Availability Tab
    @FXML
    private TableView<Doctor> doctorTableView;
    @FXML
    private TableView<DoctorAvailability> availabilityTableView;

    // Book Appointment Tab
    @FXML
    private ComboBox<Patient> patientComboBox;
    @FXML
    private ComboBox<Doctor> doctorComboBox;
    @FXML
    private DatePicker appointmentDatePicker;
    @FXML
    private Label appointmentMessageLabel;
    @FXML
    private ListView<String> availableDatesListView;

    // All Appointments Tab
    @FXML
    private TableView<Appointment> appointmentTableView;

    // Status Bar
    @FXML
    private Label statusLabel;

    /**
     * Initialize the controller
     */
    @FXML
    public void initialize() {
        try {
            // Initialize repositories
            patientRepository = new PatientRepository();
            doctorRepository = new DoctorRepository();
            availabilityRepository = new DoctorAvailabilityRepository();
            appointmentRepository = new AppointmentRepository();

            // Initialize observable lists
            patientList = FXCollections.observableArrayList();
            doctorList = FXCollections.observableArrayList();
            availabilityList = FXCollections.observableArrayList();
            appointmentList = FXCollections.observableArrayList();
            availableDatesList = FXCollections.observableArrayList();

            // Initialize gender ComboBox
            genderComboBox.getItems().addAll("Male", "Female", "Other");

            // Setup table columns
            setupPatientTable();
            setupDoctorTable();
            setupAvailabilityTable();
            setupAppointmentTable();

            // Load initial data
            loadAllData();

            statusLabel.setText("Connected to database successfully");
        } catch (DatabaseException e) {
            statusLabel.setText("Database Error: " + e.getMessage());
            showErrorAlert("Database Error", e.getMessage());
        }
    }

    /**
     * Setup patient table columns
     */
    private void setupPatientTable() {
        TableColumn<Patient, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Patient, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<Patient, String> dobCol = new TableColumn<>("Date of Birth");
        dobCol.setCellValueFactory(new PropertyValueFactory<>("dateOfBirth"));

        TableColumn<Patient, String> genderCol = new TableColumn<>("Gender");
        genderCol.setCellValueFactory(new PropertyValueFactory<>("gender"));

        patientTableView.getColumns().addAll(idCol, nameCol, dobCol, genderCol);
        patientTableView.setItems(patientList);
    }

    /**
     * Setup doctor table columns
     */
    private void setupDoctorTable() {
        TableColumn<Doctor, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Doctor, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<Doctor, String> specCol = new TableColumn<>("Specialization");
        specCol.setCellValueFactory(new PropertyValueFactory<>("specialization"));

        doctorTableView.getColumns().addAll(idCol, nameCol, specCol);
        doctorTableView.setItems(doctorList);
    }

    /**
     * Setup availability table columns
     */
    private void setupAvailabilityTable() {
        TableColumn<DoctorAvailability, String> doctorCol = new TableColumn<>("Doctor");
        doctorCol.setCellValueFactory(new PropertyValueFactory<>("doctorName"));

        TableColumn<DoctorAvailability, String> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(new PropertyValueFactory<>("availableDate"));

        TableColumn<DoctorAvailability, Boolean> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(cellData -> {
            boolean available = cellData.getValue().isAvailable();
            return new javafx.beans.property.SimpleBooleanProperty(available);
        });
        statusCol.setCellFactory(column -> new TableCell<DoctorAvailability, Boolean>() {
            @Override
            protected void updateItem(Boolean item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText("");
                } else {
                    setText(item ? "Available" : "Booked");
                    setStyle(item ? "-fx-text-fill: green;" : "-fx-text-fill: red;");
                }
            }
        });

        availabilityTableView.getColumns().addAll(doctorCol, dateCol, statusCol);
        availabilityTableView.setItems(availabilityList);
    }

    /**
     * Setup appointment table columns
     */
    private void setupAppointmentTable() {
        TableColumn<Appointment, Integer> idCol = new TableColumn<>("Appointment ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("appointmentId"));

        TableColumn<Appointment, String> patientCol = new TableColumn<>("Patient Name");
        patientCol.setCellValueFactory(new PropertyValueFactory<>("patientName"));

        TableColumn<Appointment, String> doctorCol = new TableColumn<>("Doctor Name");
        doctorCol.setCellValueFactory(new PropertyValueFactory<>("doctorName"));

        TableColumn<Appointment, String> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(new PropertyValueFactory<>("appointmentDate"));

        TableColumn<Appointment, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        appointmentTableView.getColumns().addAll(idCol, patientCol, doctorCol, dateCol, statusCol);
        appointmentTableView.setItems(appointmentList);
    }

    /**
     * Load all data from database
     */
    private void loadAllData() {
        try {
            loadPatients();
            loadDoctors();
            loadAvailability();
            loadAppointments();
            loadComboBoxes();
        } catch (DatabaseException e) {
            showErrorAlert("Error Loading Data", e.getMessage());
        }
    }

    /**
     * Load patients from database
     */
    private void loadPatients() throws DatabaseException {
        List<Patient> patients = patientRepository.findAll();
        patientList.clear();
        patientList.addAll(patients);
    }

    /**
     * Load doctors from database
     */
    private void loadDoctors() throws DatabaseException {
        List<Doctor> doctors = doctorRepository.findAll();
        doctorList.clear();
        doctorList.addAll(doctors);
    }

    /**
     * Load availability from database
     */
    private void loadAvailability() throws DatabaseException {
        List<DoctorAvailability> availability = availabilityRepository.findAll();
        availabilityList.clear();
        availabilityList.addAll(availability);
    }

    /**
     * Load appointments from database
     */
    private void loadAppointments() throws DatabaseException {
        List<Appointment> appointments = appointmentRepository.findAll();
        appointmentList.clear();
        appointmentList.addAll(appointments);
    }

    /**
     * Load data into combo boxes
     */
    private void loadComboBoxes() {
        patientComboBox.setItems(patientList);
        doctorComboBox.setItems(doctorList);
    }

    /**
     * Register a new patient
     */
    @FXML
    private void registerPatient() {
        try {
            // Validate input
            String name = patientNameField.getText().trim();
            LocalDate dob = patientDobPicker.getValue();
            String gender = genderComboBox.getValue();

            validatePatientInput(name, dob, gender);

            // Create and save patient
            Patient patient = new Patient(name, dob, gender);
            Patient savedPatient = patientRepository.save(patient);

            // Refresh the list
            loadPatients();
            loadComboBoxes();

            // Show success message
            patientMessageLabel.setText("Patient registered successfully! ID: " + savedPatient.getId());
            patientMessageLabel.setStyle("-fx-text-fill: green;");

            // Clear form
            clearPatientForm();

            statusLabel.setText("Patient registered: " + savedPatient.getName());

        } catch (ValidationException e) {
            patientMessageLabel.setText("Validation Error: " + e.getMessage());
            patientMessageLabel.setStyle("-fx-text-fill: red;");
        } catch (DatabaseException e) {
            patientMessageLabel.setText("Database Error: " + e.getMessage());
            patientMessageLabel.setStyle("-fx-text-fill: red;");
            showErrorAlert("Database Error", e.getMessage());
        }
    }

    /**
     * Validate patient input
     */
    private void validatePatientInput(String name, LocalDate dob, String gender) throws ValidationException {
        if (name == null || name.isEmpty()) {
            throw new ValidationException("Patient name is required", "name");
        }
        if (name.length() < 2) {
            throw new ValidationException("Patient name must be at least 2 characters", "name");
        }
        if (dob == null) {
            throw new ValidationException("Date of birth is required", "dateOfBirth");
        }
        if (dob.isAfter(LocalDate.now())) {
            throw new ValidationException("Date of birth cannot be in the future", "dateOfBirth");
        }
        if (gender == null || gender.isEmpty()) {
            throw new ValidationException("Gender is required", "gender");
        }
    }

    /**
     * Clear patient registration form
     */
    @FXML
    private void clearPatientForm() {
        patientNameField.clear();
        patientDobPicker.setValue(null);
        genderComboBox.setValue(null);
        patientMessageLabel.setText("");
    }

    /**
     * Check availability for selected doctor
     */
    @FXML
    private void checkAvailability() {
        try {
            Doctor selectedDoctor = doctorComboBox.getValue();

            if (selectedDoctor == null) {
                appointmentMessageLabel.setText("Please select a doctor first");
                appointmentMessageLabel.setStyle("-fx-text-fill: red;");
                return;
            }

            // Get available dates for the doctor
            List<DoctorAvailability> availableDates = availabilityRepository
                    .findAvailableDatesByDoctorId(selectedDoctor.getId());

            // Update the list view
            availableDatesList.clear();
            for (DoctorAvailability avail : availableDates) {
                availableDatesList.add(avail.getAvailableDate().toString());
            }
            availableDatesListView.setItems(availableDatesList);

            appointmentMessageLabel.setText("Found " + availableDates.size() + " available dates");
            appointmentMessageLabel.setStyle("-fx-text-fill: green;");

        } catch (DatabaseException e) {
            appointmentMessageLabel.setText("Error checking availability: " + e.getMessage());
            appointmentMessageLabel.setStyle("-fx-text-fill: red;");
        }
    }

    /**
     * Book an appointment
     */
    @FXML
    private void bookAppointment() {
        try {
            // Get selected values
            Patient selectedPatient = patientComboBox.getValue();
            Doctor selectedDoctor = doctorComboBox.getValue();
            LocalDate selectedDate = appointmentDatePicker.getValue();

            // Validate input
            if (selectedPatient == null) {
                throw new ValidationException("Please select a patient", "patient");
            }
            if (selectedDoctor == null) {
                throw new ValidationException("Please select a doctor", "doctor");
            }
            if (selectedDate == null) {
                throw new ValidationException("Please select an appointment date", "appointmentDate");
            }
            if (selectedDate.isBefore(LocalDate.now())) {
                throw new ValidationException("Appointment date cannot be in the past", "appointmentDate");
            }

            // Check if date is available
            boolean isAvailable = availabilityRepository.isDateAvailable(selectedDoctor.getId(), selectedDate);
            if (!isAvailable) {
                throw new ValidationException("Selected date is not available for this doctor", "appointmentDate");
            }

            // Create and save appointment
            Appointment appointment = new Appointment(
                    selectedPatient.getId(),
                    selectedDoctor.getId(),
                    selectedDate);

            Appointment savedAppointment = appointmentRepository.save(appointment);

            // Mark the date as unavailable
            availabilityRepository.markAsUnavailable(selectedDoctor.getId(), selectedDate);

            // Refresh data
            loadAvailability();
            loadAppointments();

            // Show success message
            appointmentMessageLabel
                    .setText("Appointment booked successfully! ID: " + savedAppointment.getAppointmentId());
            appointmentMessageLabel.setStyle("-fx-text-fill: green;");

            // Clear form
            clearAppointmentForm();

            statusLabel.setText(
                    "Appointment booked for " + selectedPatient.getName() + " with " + selectedDoctor.getName());

        } catch (ValidationException e) {
            appointmentMessageLabel.setText("Validation Error: " + e.getMessage());
            appointmentMessageLabel.setStyle("-fx-text-fill: red;");
        } catch (DatabaseException e) {
            appointmentMessageLabel.setText("Database Error: " + e.getMessage());
            appointmentMessageLabel.setStyle("-fx-text-fill: red;");
            showErrorAlert("Database Error", e.getMessage());
        }
    }

    /**
     * Clear appointment booking form
     */
    @FXML
    private void clearAppointmentForm() {
        patientComboBox.setValue(null);
        doctorComboBox.setValue(null);
        appointmentDatePicker.setValue(null);
        availableDatesList.clear();
        appointmentMessageLabel.setText("");
    }

    /**
     * Refresh appointments list
     */
    @FXML
    private void refreshAppointments() {
        try {
            loadAppointments();
            loadAvailability();
            statusLabel.setText("Appointments refreshed");
        } catch (DatabaseException e) {
            showErrorAlert("Error Refreshing", e.getMessage());
        }
    }

    /**
     * Show error alert dialog
     */
    private void showErrorAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    /**
     * Show info alert dialog
     */
    private void showInfoAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}