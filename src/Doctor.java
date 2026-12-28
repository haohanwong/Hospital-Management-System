import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Doctor extends HospitalManagement {

    private TableView<Doctor> table;
    private TextField idField, nameField, specialistField, timingsField, qualificationField, roomField;
    private static List<Doctor> doctorList = doctor; 

	 private String id;
     private String name;
     private String specialist;
     private String workTime;
     private String qualification;
     private int roomNumber;
          
	@Override
    public void start(Stage primaryStage) {
    	
        Label headerLabel = new Label("DOCTOR LIST");
        headerLabel.setFont(new Font("Arial", 24));
        headerLabel.setAlignment(Pos.CENTER);
        headerLabel.setPadding(new Insets(10));
        headerLabel.setStyle("-fx-text-fill: #3f51b5; -fx-font-weight: BOLD");

        table = new TableView<>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setPlaceholder(new Label("No data available."));
        table.setStyle("-fx-background-color: #f5f5f5; -fx-border-color: #B0B0B0 ");

        TableColumn<Doctor, String> idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getId()));

        TableColumn<Doctor, String> nameColumn = new TableColumn<>("Name");
        nameColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getName()));

        TableColumn<Doctor, String> specialistColumn = new TableColumn<>("Specialist");
        specialistColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getSpecialist()));
        
        TableColumn<Doctor, String> workTimeColumn = new TableColumn<>("Work Time");
        workTimeColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getWorkTime()));

        TableColumn<Doctor, String> qualificationColumn = new TableColumn<>("Qualification");
        qualificationColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getQualification()));

        TableColumn<Doctor, Integer> roomColumn = new TableColumn<>("Room No");
        roomColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getRoomNumber()).asObject());
        
        table.setRowFactory(tv -> new TableRow<Doctor>() {
            @Override
            protected void updateItem(Doctor item, boolean empty) {
                super.updateItem(item, empty);
                if (item != null) {
                    setStyle(getIndex() % 2 == 0 ? "-fx-background-color: #F8F8F8 ;" : "-fx-background-color: #F2FCFF    ;");
                } else {
                    setStyle("");
                }
            }
        });
        
        table.getColumns().addAll(idColumn, nameColumn, specialistColumn, workTimeColumn, qualificationColumn, roomColumn);

        HBox topSection = new HBox(20);
        topSection.setPadding(new Insets(10));
        topSection.setAlignment(Pos.CENTER);
        
        Label dateTimeLabel = new Label();
        dateTimeLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16)); // Set the font weight and size
        updateDateTime(dateTimeLabel);
        
        Timeline clock = new Timeline(new KeyFrame(Duration.ZERO, e -> updateDateTime(dateTimeLabel)),
                new KeyFrame(Duration.seconds(1)));
        clock.setCycleCount(Timeline.INDEFINITE);
        clock.play();

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        topSection.getChildren().addAll(headerLabel, spacer, dateTimeLabel);

        GridPane formGrid = new GridPane();
        formGrid.setPadding(new Insets(20));
        formGrid.setVgap(10);
        formGrid.setHgap(15);
        formGrid.setStyle("-fx-border-width: 1px; -fx-padding: 10px;");

        Label idLabel = new Label("ID:");
        idField = new TextField();
        formGrid.add(idLabel, 0, 0);
        formGrid.add(idField, 1, 0);

        Label nameLabel = new Label("Name:");
        nameField = new TextField();
        formGrid.add(nameLabel, 0, 1);
        formGrid.add(nameField, 1, 1);

        Label specializationLabel = new Label("Specialist:");
        specialistField = new TextField();
        formGrid.add(specializationLabel, 0, 2);
        formGrid.add(specialistField, 1, 2);

        Label timingsLabel = new Label("Timings:");
        timingsField = new TextField();
        formGrid.add(timingsLabel, 0, 3);
        formGrid.add(timingsField, 1, 3);

        Label qualificationLabel = new Label("Qualification:");
        qualificationField = new TextField();
        formGrid.add(qualificationLabel, 0, 4);
        formGrid.add(qualificationField, 1, 4);

        Label roomLabel = new Label("Room Number:");
        roomField = new TextField();
        formGrid.add(roomLabel, 0, 5);
        formGrid.add(roomField, 1, 5);

        Button addButton = new Button("Add Doctor");
        addButton.setStyle("-fx-background-color: #3f51b5; -fx-text-fill: white; -fx-padding: 10px;");
        addButton.setOnAction(e -> addDoctor());

        VBox formSection = new VBox(15);
        formSection.setPadding(new Insets(10));
        formSection.getChildren().add(formGrid);
        formSection.setStyle("-fx-border-color: #ccc; -fx-border-width: 2; -fx-background-color: #e9f7ef;-fx-font-weight: bold;");

        HBox buttonSection = new HBox(30);
        buttonSection.setPadding(new Insets(10));
        buttonSection.setAlignment(Pos.CENTER);

        Button showDoctorsButton = new Button("Show Doctor Info");
        showDoctorsButton.setStyle("-fx-background-color: #3f51b5; -fx-text-fill: white; -fx-padding: 10px;-fx-font-weight: bold;");
        showDoctorsButton.setOnAction(e -> showDoctors());

        Button findDoctorButton = new Button("Find Doctor");
        findDoctorButton.setStyle("-fx-background-color: #3f51b5; -fx-text-fill: white; -fx-padding: 10px;-fx-font-weight: bold;");
        findDoctorButton.setOnAction(e -> findDoctor());
        
        Button deleteButton = new Button("Delete");
        deleteButton.setStyle("-fx-background-color: #f44336; -fx-text-fill: white; -fx-padding: 10px;-fx-font-weight: bold;");
        deleteButton.setOnAction(e -> deleteDoctor());
        
        Button existButton = new Button("Exit");
        existButton.setStyle("-fx-background-color: #3EFF00 ; -fx-text-fill: white; -fx-padding: 10px;-fx-font-weight: bold;");
        existButton.setOnAction(e -> primaryStage.close());
        

        buttonSection.getChildren().addAll(addButton, showDoctorsButton, findDoctorButton,deleteButton,existButton);

        formSection.getChildren().add(buttonSection);

        BorderPane mainLayout = new BorderPane();
        mainLayout.setTop(topSection);
        mainLayout.setCenter(table);
        mainLayout.setBottom(formSection);

        primaryStage.setTitle("Doctor List");
        Scene scene = new Scene(mainLayout, 1000, 600);
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    private void updateDateTime(Label dateTimeLabel) {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("EEE, dd/MM/yyyy HH:mm:ss");
        LocalDateTime now = LocalDateTime.now();
        dateTimeLabel.setText(dtf.format(now));
    }

    private void addDoctor() {
        if (idField.getText().isEmpty() || nameField.getText().isEmpty() ||
            specialistField.getText().isEmpty() || timingsField.getText().isEmpty() ||
            qualificationField.getText().isEmpty() || roomField.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Invalid Input");
            alert.setHeaderText(null);
            alert.setContentText("Please fill out all fields.");
            alert.showAndWait();
            return;
        }

        String id = idField.getText();
        for (Doctor doctor : doctorList) {
            if (doctor.getId().equals(id)) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Duplicate ID");
                alert.setHeaderText(null);
                alert.setContentText("A doctor with this ID already exists. Please use a different ID.");
                alert.showAndWait();
                return;
            }
        }
        
        String name = nameField.getText();
        String specialist = specialistField.getText();
        String timings = timingsField.getText();
        String qualification = qualificationField.getText();
        int roomNumber = Integer.parseInt(roomField.getText());

        Doctor newDoctor = new Doctor(id, name, specialist, timings, qualification, roomNumber);
        doctorList.add(newDoctor);
        
        System.out.println("Doctor added. Current doctorList size: " + doctorList.size());
        Alert alert = new Alert(Alert.AlertType.INFORMATION); 
        alert.setTitle("Doctor Added Successfully");
        alert.setHeaderText(null);
        alert.setContentText("Doctor has been successfully added.\nCurrent doctor list size: " + doctorList.size());
        alert.showAndWait();

        showDoctors();
        clearFields();
    }

    private void showDoctors() {
        table.getItems().clear();
        table.getItems().addAll(doctorList);
 
        System.out.println("Showing all doctors. doctorList size: " + doctor.size());
    }

    private void findDoctor() {
        String id = idField.getText().trim();
        String specialist = specialistField.getText().trim();

        if (id.isEmpty() && specialist.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Invalid Input");
            alert.setHeaderText(null);
            alert.setContentText("Please enter an ID or Specialization to search.");
            alert.showAndWait();
            return;
        }

        List<Doctor> foundDoctors = new ArrayList<>();

        for (Doctor doctor : doctorList) {
            if (!id.isEmpty() && doctor.getId().equalsIgnoreCase(id)) {
                foundDoctors.add(doctor);
            }
            if (!specialist.isEmpty() && doctor.getSpecialist().equalsIgnoreCase(specialist)) {
                foundDoctors.add(doctor);
            }
        }

        if (foundDoctors.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Doctor Not Found");
            alert.setHeaderText(null);
            alert.setContentText("No doctor found with the provided ID or Specialization.");
            alert.showAndWait();
        } else {
            table.getItems().clear();
            table.getItems().addAll(foundDoctors);
        }
        
        System.out.println("Searching completed. Found doctors: " + foundDoctors.size());
    }

    private void deleteDoctor() {
        Doctor selectedDoctor = table.getSelectionModel().getSelectedItem();
        if (selectedDoctor != null) {
            doctorList.remove(selectedDoctor);  
            table.getItems().remove(selectedDoctor);  
            showAlert(Alert.AlertType.INFORMATION, "Doctor Deleted", "The selected doctor has been deleted.");
        } else {
            showAlert(Alert.AlertType.WARNING, "No Selection", "Please select a doctor to delete.");
        }
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
    
	private void clearFields() {
        idField.clear();
        nameField.clear();
        specialistField.clear();
        timingsField.clear();
        qualificationField.clear();
        roomField.clear();
    }
	
	public Doctor() {
		id = "";
		name = "";
		specialist = "";
		workTime = "";
		qualification ="";
		roomNumber = 0;
	}
	
	public Doctor(String id, String name, String specialist, String workTime, String qualification, int roomNumber) {
        this.id = id;
        this.name = name;
        this.specialist = specialist;
        this.workTime = workTime;
        this.qualification = qualification;
        this.roomNumber = roomNumber;
    }
	
     public String getId() {
         return id;
     }

     public String getName() {
         return name;
     }

     public String getSpecialist() {
         return specialist;
     }

     public String getWorkTime() {
         return workTime;
     }

     public String getQualification() {
         return qualification;
     }

     public int getRoomNumber() {
         return roomNumber;
     }

    public static void main(String[] args) {
        launch(args);
    }
}

    


    
