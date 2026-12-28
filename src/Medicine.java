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

public class Medicine extends HospitalManagement {

    private TableView<Medicine> table;
    private TextField idField, nameField, manufacturerField, expiryDateField, costField, quantityField;
    private static List<Medicine> medicineList = medicine;
    
    private String id;
    private String name;
    private String manufacturer;
    private String expiryDate;
    private int cost;
    private int quantity;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Manage Medicines");

        // Header Label
        Label headerLabel = new Label("MEDICINES LIST");
        headerLabel.setFont(new Font("Arial", 24));
        headerLabel.setStyle("-fx-text-fill: #3f51b5;-fx-font-weight: BOLD");

        // Buttons
        Button addButton = createButton("Add Medicine", "#3f51b5");
        Button showButton = createButton("Show Medicine Info", "#3f51b5");
        Button findButton = createButton("Find Medicine", "#3f51b5");
        Button deleteButton = createButton("Delete Medicine", "#f44336");
        Button exitButton = createButton("Exit", "#3EFF00 ");

        // Table setup
        table = new TableView<>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setPlaceholder(new Label("No data available."));
        table.setStyle("-fx-background-color: #f5f5f5; -fx-border-color: #B0B0B0;");

        TableColumn<Medicine, String> idColumn = new TableColumn<>("Medicine ID");
        idColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getId()));

        TableColumn<Medicine, String> nameColumn = new TableColumn<>("Medicine Name");
        nameColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getName()));

        TableColumn<Medicine, String> manufacturerColumn = new TableColumn<>("Manufacturer");
        manufacturerColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getManufacturer()));

        TableColumn<Medicine, String> expiryDateColumn = new TableColumn<>("Expiry Date");
        expiryDateColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getExpiryDate()));

        TableColumn<Medicine, Integer> costColumn = new TableColumn<>("Cost");
        costColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getCost()).asObject());

        TableColumn<Medicine, Integer> quantityColumn = new TableColumn<>("Quantity");
        quantityColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getQuantity()).asObject());

        table.getColumns().addAll(idColumn, nameColumn, manufacturerColumn, expiryDateColumn, costColumn, quantityColumn);

        table.setRowFactory(tv -> new TableRow<Medicine>() {
            @Override
            protected void updateItem(Medicine item, boolean empty) {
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
        addButton.setOnAction(e -> addMedicine());
        showButton.setOnAction(e -> showMedicine());
        findButton.setOnAction(e -> findMedicine());
        deleteButton.setOnAction(e -> deleteMedicine());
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
        manufacturerField = new TextField();
        expiryDateField = new TextField();
        costField = new TextField();
        quantityField = new TextField();

        formGrid.add(new Label("ID:"), 0, 0);
        formGrid.add(idField, 1, 0);
        formGrid.add(new Label("Name:"), 0, 1);
        formGrid.add(nameField, 1, 1);
        formGrid.add(new Label("Manufacturer:"), 0, 2);
        formGrid.add(manufacturerField, 1, 2);
        formGrid.add(new Label("Expiry Date:"), 0, 3);
        formGrid.add(expiryDateField, 1, 3);
        formGrid.add(new Label("Cost:"), 0, 4);
        formGrid.add(costField, 1, 4);
        formGrid.add(new Label("Quantity:"), 0, 5);
        formGrid.add(quantityField, 1, 5);

        return formGrid;
    }

    private void updateDateTime(Label dateTimeLabel) {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("EEE, dd/MM/yyyy HH:mm:ss");
        dateTimeLabel.setText(dtf.format(LocalDateTime.now()));
    }

    private void addMedicine() {
        
        if (idField.getText().isEmpty() || nameField.getText().isEmpty() ||
                manufacturerField.getText().isEmpty() || expiryDateField.getText().isEmpty() || costField.getText().isEmpty() || quantityField.getText().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Invalid Input", "Please fill out all fields.");
            return;
        }

        if (medicineList.stream().anyMatch(medicine -> medicine.getId().equals(id))) {
            showAlert(Alert.AlertType.WARNING, "Duplicate ID", "A medicine with this ID already exists. Please use a different ID.");
            return;
        }
        
        String id = idField.getText();
        String name = nameField.getText();
        String manufacturer = manufacturerField.getText();
        String expiryDate = expiryDateField.getText();
        int cost = Integer.parseInt(costField.getText());
        int quantity = Integer.parseInt(quantityField.getText());     

        medicineList.add(new Medicine(id, name, manufacturer, expiryDate, cost, quantity));
        Alert alert = new Alert(Alert.AlertType.INFORMATION); // Change to INFORMATION type
        alert.setTitle("Medicine Added Successfully");
        alert.setHeaderText(null); // No header text
        alert.setContentText("Medicine added. Current facilityList size: " + medicine.size());
        alert.showAndWait();
        
        showMedicine();
        clearFields();
    }

    private void showMedicine() {
        table.getItems().clear();
        table.getItems().addAll(medicineList);
        
        System.out.println("Showing all medicine. medicineList size: " + medicine.size());
    }

    private void findMedicine() {
        String id = idField.getText();
        String name = nameField.getText();

        if (id.isEmpty() && name.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Invalid Input", "Please enter an ID or Name to search.");
            return;
        }

        Medicine foundById = null;
        if (!id.isEmpty()) {
            foundById = medicineList.stream().filter(medicine -> medicine.getId().equals(id)).findFirst().orElse(null);
        }

        Medicine foundByName = null;
        if (!name.isEmpty()) {
            foundByName = medicineList.stream().filter(medicine -> medicine.getName().equals(name)).findFirst().orElse(null);
        }

        table.getItems().clear();
        if (foundById != null) {
            table.getItems().add(foundById);
        }
        if (foundByName != null && foundByName != foundById) { // Avoid duplicate if both match
            table.getItems().add(foundByName);
        }

        if (foundById == null && foundByName == null) {
            showAlert(Alert.AlertType.INFORMATION, "Medicine Not Found", "No medicine found with the provided ID or Name.");
        }
    }
    
    private void deleteMedicine() {
        Medicine selectedMedicine = table.getSelectionModel().getSelectedItem();
        if (selectedMedicine != null) {
            medicineList.remove(selectedMedicine);  
            table.getItems().remove(selectedMedicine); 
            showAlert(Alert.AlertType.INFORMATION, "Medicine Deleted", "The selected medicine has been deleted.");
        } else {
            showAlert(Alert.AlertType.WARNING, "No Selection", "Please select a medicine to delete.");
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
        manufacturerField.clear();
        expiryDateField.clear();
        costField.clear();
        quantityField.clear();
    }
    
    public Medicine() {
    	id=" ";
    	name=" ";
    	manufacturer=" ";
    	expiryDate=" ";
    	cost=0;
    	quantity=0;
    }
    
    public Medicine(String id, String name, String manufacturer, String expiryDate, int cost, int quantity) {
        this.id = id;
        this.name = name;
        this.manufacturer = manufacturer;
        this.expiryDate = expiryDate;
        this.cost = cost;
        this.quantity = quantity;
    }
    
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public int getCost() {
        return cost;
    }

    public int getQuantity() {
        return quantity;
    }

    public static void main(String[] args) {
        launch(args);
    }

}
