import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

public class Patient extends HospitalManagement {

    private TableView<Patient> table;
    private TextField idField, nameField, diseaseField, sexField, admitStatusField, ageField;
    private static List<Patient> patientList = patient;
    
    private String id;
    private String name;
    private String disease;
    private String sex;
    private String admitStatus;
    private int age;

    @Override
    public void start(Stage primaryStage) {

        // Header Label
        Label headerLabel = new Label("PATIENT LIST");
        headerLabel.setFont(new Font("Arial", 24));
        headerLabel.setStyle("-fx-text-fill: #3f51b5;-fx-font-weight: BOLD");
        
        // Labels and TextFields
        Label idLabel = new Label("ID:");
        idField = new TextField();

        Label nameLabel = new Label("Name:");
        nameField = new TextField();

        Label diagnosisLabel = new Label("Diagnosis:");
        diseaseField = new TextField();

        Label genderLabel = new Label("Gender:");
        sexField = new TextField();

        Label statusLabel = new Label("Status:");
        admitStatusField = new TextField();

        Label ageLabel = new Label("Age:");
        ageField = new TextField();

        // Buttons
        Button addButton = createButton("Add Patient", "#3f51b5");
        Button showButton = createButton("Show Patient Info", "#3f51b5");
        Button findButton = createButton("Find Patient", "#3f51b5");
        Button deleteButton = createButton("Delete Patient", "#f44336");
        Button exitButton = createButton("Exit", "#3EFF00 ");

        // Table setup
        table = new TableView<>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setPlaceholder(new Label("No data available."));
        table.setStyle("-fx-background-color: #f5f5f5; -fx-border-color: #B0B0B0;");

        TableColumn<Patient, String> idColumn = new TableColumn<>("Patient ID");
        idColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getId()));

        TableColumn<Patient, String> nameColumn = new TableColumn<>("Patient Name");
        nameColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getName()));

        TableColumn<Patient, String> diagnosisColumn = new TableColumn<>("Disease");
        diagnosisColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getDisease()));

        TableColumn<Patient, String> genderColumn = new TableColumn<>("Gender");
        genderColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getSex()));

        TableColumn<Patient, String> statusColumn = new TableColumn<>("Status");
        statusColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getAdmitStatus()));

        TableColumn<Patient, Integer> ageColumn = new TableColumn<>("Age");
        ageColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleObjectProperty<>(data.getValue().getAge()));
        
        table.getColumns().addAll(idColumn, nameColumn, diagnosisColumn, genderColumn, statusColumn, ageColumn);

        table.setRowFactory(tv -> new TableRow<Patient>() {
            @Override
            protected void updateItem(Patient item, boolean empty) {
                super.updateItem(item, empty);
                setStyle(item != null ? (getIndex() % 2 == 0 ? "-fx-background-color: #F8F8F8;" : "-fx-background-color: #F2FCFF;") : "");
            }
        });

        // Form Layout
        GridPane formGrid = createFormGrid();
        
     // Top Section with Header and Clock
        HBox topSection = new HBox(20, headerLabel, createSpacer(), createClockLabel());
        topSection.setPadding(new Insets(10));
        topSection.setAlignment(Pos.CENTER);

        // Button Layout
        HBox buttonSection = new HBox(20, addButton, showButton, findButton, deleteButton, exitButton);
        buttonSection.setPadding(new Insets(10));
        buttonSection.setAlignment(Pos.CENTER);

        // Form Section with Border
        VBox formSection = new VBox(15, formGrid, buttonSection);
        formSection.setPadding(new Insets(10));
        formSection.setStyle("-fx-border-color: #ccc; -fx-border-width: 2; -fx-background-color: #e9f7ef;-fx-font-weight: bold;");

        // Main Layout
        BorderPane mainLayout = new BorderPane();
        mainLayout.setTop(topSection);
        mainLayout.setCenter(table);
        mainLayout.setBottom(formSection);

        primaryStage.setTitle("Manage Patients");
        primaryStage.setScene(new Scene(mainLayout, 1000, 600));
        primaryStage.setResizable(false);
        primaryStage.show();

        // Button Actions
        addButton.setOnAction(e -> addPatient());
        showButton.setOnAction(e -> showPatient());
        findButton.setOnAction(e -> findPatient());
        deleteButton.setOnAction(e -> deletePatient());
        exitButton.setOnAction(e -> primaryStage.close());
    }

    private Button createButton(String text, String color) {
        Button button = new Button(text);
        button.setStyle("-fx-background-color: " + color + "; -fx-text-fill: white; -fx-padding: 10px; -fx-font-weight: bold;");
        return button;
    }
    
    private Region createSpacer() {
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        return spacer;
    }

    private Label createClockLabel() {
    	Label dateTimeLabel = new Label();
        dateTimeLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16)); 
        updateDateTime(dateTimeLabel);

        Timeline clock = new Timeline(new KeyFrame(Duration.ZERO, e -> updateDateTime(dateTimeLabel)),
                new KeyFrame(Duration.seconds(1)));
        clock.setCycleCount(Timeline.INDEFINITE);
        clock.play();

        return dateTimeLabel;
    }

    private void updateDateTime(Label dateTimeLabel) {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("EEE, dd/MM/yyyy HH:mm:ss");
        dateTimeLabel.setText(dtf.format(LocalDateTime.now()));
    }

	private GridPane createFormGrid() {
        GridPane formGrid = new GridPane();
        formGrid.setPadding(new Insets(10));
        formGrid.setVgap(8);
        formGrid.setHgap(10);

        formGrid.add(new Label("ID:"), 0, 0);
        formGrid.add(idField, 1, 0);

        formGrid.add(new Label("Name:"), 0, 1);
        formGrid.add(nameField, 1, 1);

        formGrid.add(new Label("Diagnosis:"), 0, 2);
        formGrid.add(diseaseField, 1, 2);

        formGrid.add(new Label("Gender:"), 0, 3);
        formGrid.add(sexField, 1, 3);

        formGrid.add(new Label("Status:"), 0, 4);
        formGrid.add(admitStatusField, 1, 4);

        formGrid.add(new Label("Age:"), 0, 5);
        formGrid.add(ageField, 1, 5);

        return formGrid;
    }

	private void addPatient() {

	    if (idField.getText().isEmpty() || nameField.getText().isEmpty() ||
	        diseaseField.getText().isEmpty() || sexField.getText().isEmpty() ||
	        admitStatusField.getText().isEmpty() || ageField.getText().isEmpty()) {
	        showAlert(Alert.AlertType.WARNING, "Invalid Input", "Please fill out all fields.");
	        return;
	    }

	    String id = idField.getText();
	    String name = nameField.getText();
	    String diagnosis = diseaseField.getText();
	    String gender = sexField.getText();
	    String status = admitStatusField.getText();
	    int age = Integer.parseInt(ageField.getText());  
	    
	    if (patientList.stream().anyMatch(patient -> patient.getId().equals(id))) {
	        showAlert(Alert.AlertType.WARNING, "Duplicate ID", "A patient with this ID already exists. Please use a different ID.");
	        return;
	    }

	    patientList.add(new Patient(id, name, diagnosis, gender, status, age));
        Alert alert = new Alert(Alert.AlertType.INFORMATION); 
        alert.setTitle("Patient Added Successfully");
        alert.setHeaderText(null); 
        alert.setContentText("Patient added. Current facilityList size: " + patient.size());
        alert.showAndWait();
	    showPatient(); 
	    clearFields(idField, nameField, diseaseField, sexField, admitStatusField, ageField);
	}

    private void showPatient() {
        table.getItems().clear();
        table.getItems().addAll(patientList);
    }

    private void findPatient() {
        String id = idField.getText();
        String name = nameField.getText();
        String sex = sexField.getText();
        String admitStatus = admitStatusField.getText();

        if (id.isEmpty() && name.isEmpty() && sex.isEmpty() && admitStatus.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Invalid Input", "Please enter at least one search criterion.");
            return;
        }

        List<Patient> filteredPatients = patientList.stream()
                .filter(patient -> (id.isEmpty() || patient.getId().equals(id)) &&
                                   (name.isEmpty() || patient.getName().equals(name)) &&
                                   (sex.isEmpty() || patient.getSex().equals(sex)) &&
                                   (admitStatus.isEmpty() || patient.getAdmitStatus().equals(admitStatus)))
                .collect(Collectors.toList());

        table.getItems().clear();
        table.getItems().addAll(filteredPatients);

        if (filteredPatients.isEmpty()) {
            showAlert(Alert.AlertType.INFORMATION, "No Results Found", "No patients found with the provided criteria.");
        }
    }
    
    private void deletePatient() {
        Patient selectedPatient = table.getSelectionModel().getSelectedItem();
        if (selectedPatient != null) {
            patientList.remove(selectedPatient);  
            table.getItems().remove(selectedPatient); 
            showAlert(Alert.AlertType.INFORMATION, "Patient Deleted", "The selected patient has been deleted.");
        } else {
            showAlert(Alert.AlertType.WARNING, "No Selection", "Please select a patient to delete.");
        }
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    private void clearFields(TextField... fields) {
        for (TextField field : fields) {
            field.clear();
        }
    }
    
    public Patient() {
    	id = "";
		name = "";
		disease = "";
		sex = "";
		admitStatus ="";
		age = 0;
    }
    
    public Patient(String id, String name, String disease, String sex, String admitStatus, int age) {
        this.id = id;
        this.name = name;
        this.disease = disease;
        this.sex = sex;
        this.admitStatus = admitStatus;
        this.age = age;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDisease() {
        return disease;
    }

    public String getSex() {
        return sex;
    }

    public String getAdmitStatus() {
        return admitStatus;
    }

    public int getAge() {
        return age;
    }
    
    public static void main(String[] args) {
        launch(args);
    }

}
