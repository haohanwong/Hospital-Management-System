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

public class Lab extends HospitalManagement {

    private TableView<Lab> table;
    private TextField idField, testField, costField;
    private static List<Lab> labList = lab;
    
    private String id;
    private String test;
    private int cost;

    @Override
    public void start(Stage primaryStage) {

        // Header Label
        Label headerLabel = new Label("LABS LIST");
        headerLabel.setFont(new Font("Arial", 24));
        headerLabel.setStyle("-fx-text-fill: #3f51b5;-fx-font-weight: BOLD");

        // Buttons
        Button addButton = createButton("Add Lab", "#3f51b5");
        Button showButton = createButton("Show Lab Info", "#3f51b5");
        Button findButton = createButton("Find Lab", "#3f51b5");
        Button deleteButton = createButton("Delete Lab", "#f44336");

        Button exitButton = createButton("Exit", "#3EFF00 ");

        // Table setup
        table = new TableView<>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setPlaceholder(new Label("No data available."));
        table.setStyle("-fx-background-color: #f5f5f5; -fx-border-color: #B0B0B0;");
        
        TableColumn<Lab, String> idColumn = new TableColumn<>("Lab ID");
        idColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getId()));

        TableColumn<Lab, String> testColumn = new TableColumn<>("Lab Name");
        testColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getTest()));

        TableColumn<Lab, Integer> costColumn = new TableColumn<>("Cost");
        costColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getCost()).asObject());

        table.getColumns().addAll(idColumn, testColumn, costColumn);

        table.setRowFactory(tv -> new TableRow<Lab>() {
            @Override
            protected void updateItem(Lab item, boolean empty) {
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

        primaryStage.setTitle("Manage Labs");
        primaryStage.setScene(new Scene(mainLayout, 1000, 600));
        primaryStage.setResizable(false);
        primaryStage.show();

        // Button Actions
        addButton.setOnAction(e -> addLab());
        showButton.setOnAction(e -> showLab());
        findButton.setOnAction(e -> findLab());
        deleteButton.setOnAction(e -> deleteLab());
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
        testField = new TextField();
        costField = new TextField();

        formGrid.add(new Label("Test ID:"), 0, 0);
        formGrid.add(idField, 1, 0);
        formGrid.add(new Label("Test Name:"), 0, 1);
        formGrid.add(testField, 1, 1);
        formGrid.add(new Label("Cost:"), 0, 2);
        formGrid.add(costField, 1, 2);

        return formGrid;
    }

    private void updateDateTime(Label dateTimeLabel) {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("EEE, dd/MM/yyyy HH:mm:ss");
        dateTimeLabel.setText(dtf.format(LocalDateTime.now()));
    }

    private void addLab() {
    	 if (testField.getText().isEmpty() || costField.getText().isEmpty()) {
    	            Alert alert = new Alert(Alert.AlertType.WARNING);
    	            alert.setTitle("Invalid Input");
    	            alert.setHeaderText(null);
    	            alert.setContentText("Please fill out all fields.");
    	            alert.showAndWait();
    	            return;
    	        }

    	        String test = testField.getText();
    	        for (Lab lab : labList) {
    	            if (lab.getTest().equals(test)) {
    	                Alert alert = new Alert(Alert.AlertType.WARNING);
    	                alert.setTitle("Duplicate Name Lab");
    	                alert.setHeaderText(null);
    	                alert.setContentText("A lab with this name already exists. Please use a different name.");
    	                alert.showAndWait();
    	                return;
    	            }
    	        }
    	        
    	        String id = idField.getText();
    	        int cost = Integer.parseInt(costField.getText());

    	        Lab newLab = new Lab(id, test, cost);
    	        labList.add(newLab);

    	        System.out.println("Lab added. Current labList size: " + labList.size());
                Alert alert = new Alert(Alert.AlertType.INFORMATION); 
                alert.setTitle("Lab Added Successfully");
                alert.setHeaderText(null); 
                alert.setContentText("Lab added. Current labList size: " + lab.size());
                alert.showAndWait();
                
                showLab();
    	        clearFields();
    }

    private void showLab() {
        table.getItems().clear();
        table.getItems().addAll(labList);
        
        System.out.println("Showing all labs. labList size: " + lab.size());
    }

    private void findLab() {
    	String id = idField.getText();
        String test = testField.getText();
      
        Lab foundById = null;
        if (!id.isEmpty()) {
            foundById = labList.stream().filter(lab -> lab.getId().equals(id)).findFirst().orElse(null);
        }

        Lab foundByName = null;
        if (!test.isEmpty()) {
            foundByName = labList.stream().filter(facility -> facility.getTest().equals(test)).findFirst().orElse(null);
        }

        table.getItems().clear();
        if (foundById != null) {
            table.getItems().add(foundById);
        }
        if (foundByName != null && foundByName != foundById) { // Avoid duplicate if both match
            table.getItems().add(foundByName);
        }

        if (foundById == null && foundByName == null) {
            showAlert(Alert.AlertType.INFORMATION, "Lab Not Found", "No lab found with the provided ID or Name.");
        }
    }
    
    private void deleteLab() {
        Lab selectedLab = table.getSelectionModel().getSelectedItem();
        if (selectedLab != null) {
            labList.remove(selectedLab);  
            table.getItems().remove(selectedLab);  
            showAlert(Alert.AlertType.INFORMATION, "Lab Deleted", "The selected lab has been deleted.");
        } else {
            showAlert(Alert.AlertType.WARNING, "No Selection", "Please select a lab to delete.");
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
        testField.clear();
        costField.clear();
    }
    
    public Lab() {
    	id =" ";
    	test=" ";
    	cost=0;
    }
    
    public Lab(String id, String test, int cost) {
        this.id = id;
        this.test = test;
        this.cost = cost;
    }
    
    public String getId() {
        return id;
    }

	public String getTest() {
        return test;
    }

    public int getCost() {
        return cost;
    }

    public static void main(String[] args) {
        launch(args);
    }
 }
