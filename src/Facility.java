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

public class Facility extends HospitalManagement {

    private TableView<Facility> table;
    private TextField idField, nameField;
    private static List<Facility> facilityList = facility;
    
	private String id;
    private String name;
    
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Manage Facilities");

        // Header Label
        Label headerLabel = new Label("FACILITIES LIST");
        headerLabel.setFont(new Font("Arial", 24));
        headerLabel.setStyle("-fx-text-fill: #3f51b5;-fx-font-weight: BOLD");

        // Buttons
        Button addButton = createButton("Add Facility", "#3f51b5");
        Button showButton = createButton("Show Facility Info", "#3f51b5");
        Button findButton = createButton("Find Facility", "#3f51b5");
        Button deleteButton = createButton("Delete Facility", "#f44336");
        Button exitButton = createButton("Exit", "#3EFF00 ");

        // Table setup
        table = new TableView<>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setPlaceholder(new Label("No data available."));
        table.setStyle("-fx-background-color: #f5f5f5; -fx-border-color: #B0B0B0;");

        TableColumn<Facility, String> idColumn = new TableColumn<>("Facility ID");
        idColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getId()));

        TableColumn<Facility, String> nameColumn = new TableColumn<>("Facility Name");
        nameColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getName()));

        table.setRowFactory(tv -> new TableRow<Facility>() {
            @Override
            protected void updateItem(Facility item, boolean empty) {
                super.updateItem(item, empty);
                setStyle(item != null ? (getIndex() % 2 == 0 ? "-fx-background-color: #F8F8F8;" : "-fx-background-color: #F2FCFF;") : "");
            }
        }); 
        
        table.getColumns().addAll(idColumn, nameColumn);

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

        primaryStage.setTitle("Manage Facilities");
        primaryStage.setScene(new Scene(mainLayout, 1000, 600));
        primaryStage.setResizable(false);
        primaryStage.show();

        // Button Actions
        addButton.setOnAction(e -> addFacility());
        showButton.setOnAction(e -> showFacility());
        findButton.setOnAction(e -> findFacility());
        deleteButton.setOnAction(e -> deleteFacility());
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
        dateTimeLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16)); // Set the font weight and size
        updateDateTime(dateTimeLabel);

        Timeline clock = new Timeline(new KeyFrame(Duration.ZERO, e -> updateDateTime(dateTimeLabel)),
                new KeyFrame(Duration.seconds(1)));
        clock.setCycleCount(Timeline.INDEFINITE);
        clock.play();

        return dateTimeLabel;
    }

    private GridPane createFormGrid() {
        GridPane formGrid = new GridPane();
        formGrid.setPadding(new Insets(10));
        formGrid.setVgap(8);
        formGrid.setHgap(10);

        idField = new TextField();
        nameField = new TextField();

        formGrid.add(new Label("ID:"), 0, 0);
        formGrid.add(idField, 1, 0);
        formGrid.add(new Label("Name:"), 0, 1);
        formGrid.add(nameField, 1, 1);

        return formGrid;
    }

    private void updateDateTime(Label dateTimeLabel) {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("EEE, dd/MM/yyyy HH:mm:ss");
        dateTimeLabel.setText(dtf.format(LocalDateTime.now()));
    }

    private void addFacility() {
        if (idField.getText().isEmpty() || nameField.getText().isEmpty() ) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Invalid Input");
                alert.setHeaderText(null);
                alert.setContentText("Please fill out all fields.");
                alert.showAndWait();
                return;
            }

            String id = idField.getText();
            for (Facility facility : facilityList) {
                if (facility.getId().equals(id)) {
                    Alert alert = new Alert(Alert.AlertType.WARNING);
                    alert.setTitle("Duplicate ID");
                    alert.setHeaderText(null);
                    alert.setContentText("A facility with this ID already exists. Please use a different ID.");
                    alert.showAndWait();
                    return;
                }
            }
            
            String name = nameField.getText();

            Facility newFacility = new Facility(id, name);
            facilityList.add(newFacility);

            System.out.println("Facility added. Current facilityList size: " + facilityList.size());
            Alert alert = new Alert(Alert.AlertType.INFORMATION); 
            alert.setTitle("Facility Added Successfully");
            alert.setHeaderText(null); 
            alert.setContentText("Facility added. Current facilityList size: " + facilityList.size());
            alert.showAndWait();

            showFacility();
            clearFields();
    }

    private void showFacility() {
        table.getItems().clear();
        table.getItems().addAll(facilityList);
    }

    private void findFacility() {
        String id = idField.getText();

        if (id.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Invalid Input", "Please enter an ID to search.");
            return;
        }

        Facility foundFacility = facilityList.stream().filter(facility -> facility.getId().equals(id)).findFirst().orElse(null);

        if (foundFacility == null) {
            showAlert(Alert.AlertType.INFORMATION, "Facility Not Found", "No facility found with ID: " + id);
        } else {
            table.getItems().clear();
            table.getItems().add(foundFacility);
        }
    }
    
    private void deleteFacility() {
        Facility selectedFacility = table.getSelectionModel().getSelectedItem();
        if (selectedFacility != null) {
            facilityList.remove(selectedFacility);  
            table.getItems().remove(selectedFacility);  
            showAlert(Alert.AlertType.INFORMATION, "Facility Deleted", "The selected facility has been deleted.");
        } else {
            showAlert(Alert.AlertType.WARNING, "No Selection", "Please select a facility to delete.");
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
    }

    public Facility() {
    	id=" ";
    	name=" ";
    }
    
	public Facility(String id, String name) {
        this.id = id;
        this.name = name;
    }
    
	 public String getId() {
         return id;
     }

     public String getName() {
         return name;
     }
	
    public static void main(String[] args) {
        launch(args);
    }
 }
