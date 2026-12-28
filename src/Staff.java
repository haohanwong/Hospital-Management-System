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
import java.util.List;

public class Staff extends HospitalManagement {

    private TableView<Staff> table;
    private TextField idField, nameField, sexField, designationField, salaryField;
    private static List<Staff> staffList = staff;
    
    private String id;
    private String name;
    private String sex;
    private String designation;
    private int salary;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Manage Staff");

        // Header Label
        Label headerLabel = new Label("STAFF LIST");
        headerLabel.setFont(new Font("Arial", 24));
        headerLabel.setStyle("-fx-text-fill: #3f51b5; -fx-font-weight: BOLD");

        // Buttons
        Button addButton = createButton("Add Staff", "#3f51b5");
        Button showButton = createButton("Show Staff Info", "#3f51b5");
        Button findButton = createButton("Find Staff", "#3f51b5");
        Button exitButton = createButton("Exit", "#f44336");
        
        Button deleteButton = createButton("Delete Staff", "#3EFF00 ");

        // Table setup
        table = new TableView<>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setPlaceholder(new Label("No data available."));
        table.setStyle("-fx-background-color: #f5f5f5; -fx-border-color: #B0B0B0;");

        TableColumn<Staff, String> idColumn = new TableColumn<>("Staff ID");
        idColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getId()));

        TableColumn<Staff, String> nameColumn = new TableColumn<>("Name");
        nameColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getName()));

        TableColumn<Staff, String> sexColumn = new TableColumn<>("Gender");
        sexColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getSex()));

        TableColumn<Staff, String> designationColumn = new TableColumn<>("Designation");
        designationColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getDesignation()));

        TableColumn<Staff, Integer> salaryColumn = new TableColumn<>("Salary");
        salaryColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getSalary()).asObject());
        
        table.getColumns().addAll(idColumn, nameColumn, sexColumn, designationColumn, salaryColumn);

        table.setRowFactory(tv -> new TableRow<Staff>() {
            @Override
            protected void updateItem(Staff item, boolean empty) {
                super.updateItem(item, empty);
                setStyle(item != null ? (getIndex() % 2 == 0 ? "-fx-background-color: #F8F8F8;" : "-fx-background-color: #F2FCFF;") : "");
            }
        });

        // Top Section with Header and Clock
        HBox topSection = new HBox(20, headerLabel, createSpacer(), createClockLabel());
        topSection.setPadding(new Insets(10));
        topSection.setAlignment(Pos.CENTER);

        // Form Layout
        GridPane formGrid = createFormGrid();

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

        primaryStage.setScene(new Scene(mainLayout, 1000, 600));
        primaryStage.setResizable(false);
        primaryStage.show();

        // Button Actions
        addButton.setOnAction(e -> addStaff());
        showButton.setOnAction(e -> showStaff());
        findButton.setOnAction(e -> findStaff());
        deleteButton.setOnAction(e -> deleteStaff());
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

        idField = new TextField();
        nameField = new TextField();
        sexField = new TextField();
        designationField = new TextField();
        salaryField = new TextField();

        formGrid.add(new Label("ID:"), 0, 0);
        formGrid.add(idField, 1, 0);

        formGrid.add(new Label("Name:"), 0, 1);
        formGrid.add(nameField, 1, 1);

        formGrid.add(new Label("Gender:"), 0, 2);
        formGrid.add(sexField, 1, 2);

        formGrid.add(new Label("Designation:"), 0, 3);
        formGrid.add(designationField, 1, 3);

        formGrid.add(new Label("Salary:"), 0, 4); 
        formGrid.add(salaryField, 1, 4);  

        return formGrid;
    }

    private void addStaff() {

        if (idField.getText().isEmpty() || nameField.getText().isEmpty() ||
                sexField.getText().isEmpty() || designationField.getText().isEmpty() || salaryField.getText().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Invalid Input", "Please fill out all fields.");
            return;
        }

        if (staffList.stream().anyMatch(staff -> staff.getId().equals(id))) {
            showAlert(Alert.AlertType.WARNING, "Duplicate ID", "A staff member with this ID already exists. Please use a different ID.");
            return;
        }
        
        String id = idField.getText();
        String name = nameField.getText();
        String sex = sexField.getText();
        String designation = designationField.getText();
        int salary = Integer.parseInt(salaryField.getText());  

        staffList.add(new Staff(id, name, sex, designation, salary)); 
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Staff Added Successfully");
        alert.setHeaderText(null); 
        alert.setContentText("Staff added. Current facilityList size: " + staffList.size());
        alert.showAndWait();
        
        showStaff();
        clearFields(idField, nameField, sexField, designationField, salaryField); 
    }


    private void showStaff() {
        table.getItems().clear();
        table.getItems().addAll(staffList);
    }

    private void findStaff() {
        String id = idField.getText();
        String name = nameField.getText();
        String designation = designationField.getText();

        if (id.isEmpty() && name.isEmpty() && designation.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Invalid Input", "Please enter an ID, Name, or Designation to search.");
            return;
        }

        table.getItems().clear();
        staffList.stream()
                .filter(staff -> (id.isEmpty() || staff.getId().equals(id)) &&
                                 (name.isEmpty() || staff.getName().equals(name)) &&
                                 (designation.isEmpty() || staff.getDesignation().equals(designation)))
                .forEach(staff -> table.getItems().add(staff));

        if (table.getItems().isEmpty()) {
            showAlert(Alert.AlertType.INFORMATION, "Staff Not Found", "No staff member found with the provided ID, Name, or Designation.");
        }
    }
    
    private void deleteStaff() {
        Staff selectedStaff = table.getSelectionModel().getSelectedItem();
        if (selectedStaff != null) {
            staffList.remove(selectedStaff);  
            table.getItems().remove(selectedStaff);  
            showAlert(Alert.AlertType.INFORMATION, "Staff Deleted", "The selected staff member has been deleted.");
        } else {
            showAlert(Alert.AlertType.WARNING, "No Selection", "Please select a staff member to delete.");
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

    public Staff() {
    	id =" ";
    	name =" ";
    	sex =" ";
    	designation =" ";
    	salary = 0;
    }
    
    public Staff(String id, String name, String sex, String designation, int salary) {
        this.id = id;
        this.name = name;
        this.sex = sex;
        this.designation = designation;
        this.salary = salary;  // Initialize the salary
    }
    
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSex() {
        return sex;
    }

    public String getDesignation() {
        return designation;
    }

    public int getSalary() {
        return salary;
    }

    
    public static void main(String[] args) {
        launch(args);
    }
     
       
}

