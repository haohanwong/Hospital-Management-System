import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.util.Duration;

public class HospitalManagement extends Application {
	
	static final int STAFF_CAPACITY = 100;
    static final int DOCTOR_CAPACITY = 25;
    static final int PATIENT_CAPACITY = 100;
    static final int MEDICINE_CAPACITY = 100;
    static final int LAB_CAPACITY = 25;
    static final int FACILITY_CAPACITY = 20;
    
    static ArrayList<Staff> staff = new ArrayList<Staff>(STAFF_CAPACITY);
    static ArrayList<Doctor> doctor = new ArrayList<Doctor>(DOCTOR_CAPACITY);
    static ArrayList<Patient> patient = new ArrayList<Patient>(PATIENT_CAPACITY);
    static ArrayList<Medicine> medicine = new ArrayList<Medicine>(MEDICINE_CAPACITY);
    static ArrayList<Lab> lab = new ArrayList<Lab>(LAB_CAPACITY);
    static ArrayList<Facility> facility = new ArrayList<Facility>(FACILITY_CAPACITY);
    
    @Override
    public void start(Stage primaryStage) {
    	
        primaryStage.setTitle("Hospital Management System");

        // Logo
        Image logoImage = new Image(getClass().getResourceAsStream("medical_app.gif"));

        ImageView logoView = new ImageView(logoImage);
        logoView.setFitWidth(300);  
        logoView.setPreserveRatio(true);
        
        StackPane logoPane = new StackPane(logoView);
        logoPane.setStyle("-fx-border-color: black; -fx-border-width: 5; -fx-border-radius: 10; -fx-padding: 10;");
        logoPane.setMaxWidth(300);
        
        // Advertisement label
        Label advertisement = new Label("Welcome to the HMS");
        advertisement.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, FontPosture.ITALIC, 66));
        advertisement.setTextFill(Color.WHITE);
        advertisement.setStyle("-fx-effect: dropshadow(gaussian, black, 10, 0.8, 0, 0);"); // Adding drop shadow for extra emphasis
        advertisement.setTextAlignment(TextAlignment.CENTER);
        
        Label advertisement1 = new Label("Hospital Management System");
        advertisement1.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, FontPosture.ITALIC, 40));
        advertisement1.setTextFill(Color.WHITE);
        advertisement1.setStyle("-fx-effect: dropshadow(gaussian, black, 10, 0.8, 0, 0);"); // Adding drop shadow for extra emphasis
        advertisement1.setTextAlignment(TextAlignment.CENTER);

        // Date and Time label
        Label dateTimeLabel = new Label();
        dateTimeLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20)); // Set the font weight and size
        updateDateTime(dateTimeLabel);

        Timeline clock = new Timeline(new KeyFrame(Duration.ZERO, e -> updateDateTime(dateTimeLabel)),
                new KeyFrame(Duration.seconds(1)));
        clock.setCycleCount(Timeline.INDEFINITE);
        clock.play();

        // Buttons 
        Button manageDoctors = createStyledButton("Manage Doctors");
        manageDoctors.setOnAction(e -> new Doctor().start(new Stage()));

        Button manageFacilities = createStyledButton("Manage Facilities");
        manageFacilities.setOnAction(e -> new Facility().start(new Stage()));

        Button manageLabs = createStyledButton("Manage Labs");
        manageLabs.setOnAction(e -> new Lab().start(new Stage()));

        Button manageMedicines = createStyledButton("Manage Medicines");
        manageMedicines.setOnAction(e -> new Medicine().start(new Stage()));

        Button managePatients = createStyledButton("Manage Patients");
        managePatients.setOnAction(e -> new Patient().start(new Stage()));

        Button manageStaff = createStyledButton("Manage Staff");
        manageStaff.setOnAction(e -> new Staff().start(new Stage()));
        
        Button Exit = createExitButton("Exit");
        Exit.setOnAction(e -> primaryStage.close());
        
        // Layout
        VBox layout = new VBox(20);  
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.TOP_CENTER);
        layout.setStyle("-fx-background-color: #ECFAFF;"); 
        layout.getChildren().addAll(
                logoPane,
                advertisement,
                advertisement1,
                
                manageDoctors,
                manageFacilities,
                manageLabs,
                manageMedicines,
                managePatients,
                manageStaff,
                Exit,
                dateTimeLabel
        );

        // Scene setup
        Scene scene = new Scene(layout, 800, 950);  
        primaryStage.setScene(scene);
        primaryStage.show();
        primaryStage.setResizable(true);
        primaryStage.setMaximized(true);
    }

    private void updateDateTime(Label dateTimeLabel) {
        SimpleDateFormat sdf = new SimpleDateFormat("EEE, MMM d, yyyy hh:mm:ss a");
        dateTimeLabel.setText(sdf.format(new Date()));
    }

    private Button createStyledButton(String text) {
        Button button = new Button(text);
        button.setPrefWidth(700);  
        button.setPrefHeight(50);  
        
        button.setStyle("-fx-border-color: black; -fx-border-width: 5; -fx-border-radius: 10; -fx-padding: 10; -fx-font-size: 16px; -fx-background-color: #2196F3; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 10;");
        
        button.setOnMouseEntered(e -> button.setStyle("-fx-border-color: black; -fx-border-width: 5; -fx-border-radius: 10; -fx-padding: 10; -fx-font-size: 16px; -fx-background-color: #929CA2; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 10;"));
        button.setOnMouseExited(e -> button.setStyle("-fx-border-color: black; -fx-border-width: 5; -fx-border-radius: 10; -fx-padding: 10; -fx-font-size: 16px; -fx-background-color: #2196F3; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 10;"));

        return button;
    }
    
    private Button createExitButton(String text) {
        Button button = new Button(text);
        button.setPrefWidth(700);  
        button.setPrefHeight(50);      
        
        button.setStyle("-fx-border-color: black; -fx-border-width: 5; -fx-border-radius: 10; -fx-padding: 10; -fx-font-size: 16px; -fx-background-color: #f44336; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 10;");
        
        button.setOnMouseEntered(e -> button.setStyle("-fx-border-color: black; -fx-border-width: 5; -fx-border-radius: 10; -fx-padding: 10; -fx-font-size: 16px; -fx-background-color: #929CA2; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 10;"));
        button.setOnMouseExited(e ->button.setStyle("-fx-border-color: black; -fx-border-width: 5; -fx-border-radius: 10; -fx-padding: 10; -fx-font-size: 16px; -fx-background-color: #f44336; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 10;"));

        return button;
    }

    public static void main(String[] args) {
        doctor.add(new Doctor("D879", "Dr. Wong Hao Han", "Neurosurgery", "12:00 - 17:00", "MBBS, MD", 879));
     	doctor.add(new Doctor("D520", "Dr. Moses Ko Xiang Yiik", "Gynecology", "08:00 - 18:00", "MBBS, MD", 520));
     	doctor.add(new Doctor("D001", "Dr. John Smith", "Cardiology", "09:00 - 17:00", "MBBS, MD", 101));
     	doctor.add(new Doctor("D002", "Dr. Emily Brown", "Neurology", "10:00 - 18:00", "MBBS, DM", 102));
     	doctor.add(new Doctor("D003", "Dr. Michael Lee", "Orthopedics", "08:00 - 16:00", "MBBS, MS", 103));
     	doctor.add(new Doctor("D004", "Dr. Sarah Johnson", "Pediatrics", "11:00 - 19:00", "MBBS, MD", 104));
     	doctor.add(new Doctor("D005", "Dr. David Wilson", "Dermatology", "09:30 - 17:30", "MBBS, MD", 105));
     	doctor.add(new Doctor("D006", "Dr. Olivia Martinez", "Ophthalmology", "08:30 - 16:30", "MBBS, MS", 106));
     	doctor.add(new Doctor("D007", "Dr. William Anderson", "Gastroenterology", "07:00 - 15:00", "MBBS, DM", 107));
     	doctor.add(new Doctor("D008", "Dr. Isabella Hernandez", "Endocrinology", "12:00 - 20:00", "MBBS, MD", 108));
     	doctor.add(new Doctor("D009", "Dr. James Thomas", "Pulmonology", "09:00 - 17:00", "MBBS, MD", 109));
     	
     	
     	facility.add(new Facility("F101", "Clinics"));
        facility.add(new Facility("F208", "Rehabilitation Centers"));
        facility.add(new Facility("F009", "Urgent Care"));
        facility.add(new Facility("F108", "Surgical Centers"));
        facility.add(new Facility("F305", "Diagnostic Labs"));
        facility.add(new Facility("F207", "Maternity Wards"));
        facility.add(new Facility("F401", "Radiology Centers"));
        facility.add(new Facility("F502", "Pharmacies"));
        facility.add(new Facility("F606", "Dialysis Centers"));
        facility.add(new Facility("F704", "Cancer Treatment Centers"));
     	
        
        lab.add(new Lab("L001", "Blood Test", 50));
        lab.add(new Lab("L208", "X-Ray", 100));
        lab.add(new Lab("L603", "MRI", 300));
        lab.add(new Lab("L201", "CT Scan", 250));
        lab.add(new Lab("L305", "Urine Test", 40));
        lab.add(new Lab("L402", "ECG", 150));
        lab.add(new Lab("L504", "Ultrasound", 200));
        lab.add(new Lab("L702", "Liver Function Test", 80));
        lab.add(new Lab("L803", "Kidney Function Test", 70));
        lab.add(new Lab("L909", "Thyroid Test", 60));
        
        
        medicine.add(new Medicine("M101", "Paracetamol", "XYZ Pharma", "2025-12-31", 10, 100));
        medicine.add(new Medicine("M102", "Ibuprofen", "ABC Pharma", "2024-11-30", 15, 150));
        medicine.add(new Medicine("M103", "Amoxicillin", "LMN Pharma", "2027-10-15", 20, 200));
        medicine.add(new Medicine("M104", "Aspirin", "PQR Pharma", "2026-03-15", 5, 250));
        medicine.add(new Medicine("M105", "Metformin", "JKL Pharma", "2025-07-22", 12, 180));
        medicine.add(new Medicine("M106", "Atorvastatin", "DEF Pharma", "2025-05-12", 30, 300));
        medicine.add(new Medicine("M107", "Ciprofloxacin", "GHI Pharma", "2024-12-01", 25, 220));
        medicine.add(new Medicine("M108", "Omeprazole", "MNO Pharma", "2026-02-28", 18, 90));
        medicine.add(new Medicine("M109", "Lisinopril", "STU Pharma", "2025-09-15", 22, 175));
        medicine.add(new Medicine("M110", "Clopidogrel", "VWX Pharma", "2025-12-31", 28, 210));
        
        
        patient.add(new Patient("P001", "John Doe", "Flu", "Male", "Admitted", 30));
        patient.add(new Patient("P002", "Jane Smith", "Cold", "Female", "Discharged", 25));
        patient.add(new Patient("P003", "Alice Johnson", "Flu", "Female", "Admitted", 40));
        patient.add(new Patient("P004", "Bob Williams", "Asthma", "Male", "Admitted", 35));
        patient.add(new Patient("P005", "Charlie Brown", "Diabetes", "Male", "Discharged", 50));
        patient.add(new Patient("P006", "Diana Roberts", "Hypertension", "Female", "Admitted", 60));
        patient.add(new Patient("P007", "Eve White", "Asthma", "Female", "Discharged", 45));
        patient.add(new Patient("P008", "Frank Black", "Cold", "Male", "Admitted", 55));
        patient.add(new Patient("P009", "Grace Green", "Anemia", "Female", "Discharged", 29));
        patient.add(new Patient("P010", "Henry Walker", " Cold", "Male", "Admitted", 38));

        
        staff.add(new Staff("S101", "John Doe", "Male", "Manager", 6000));
        staff.add(new Staff("S102", "Jane Smith", "Female", "Receptionist", 7500));
        staff.add(new Staff("S103", "Sam Wilson", "Male", "Trainer", 7000));
        staff.add(new Staff("S104", "Alice Brown", "Female", "Nurse", 8000));
        staff.add(new Staff("S105", "Bob Martin", "Male", "Accountant", 9000));
        staff.add(new Staff("S106", "Clara Davis", "Female", "Lab Technician", 6500));
        staff.add(new Staff("S107", "David Clark", "Male", "Security Guard", 5000));
        staff.add(new Staff("S108", "Evelyn Green", "Female", "Cleaner", 4000));
        staff.add(new Staff("S109", "Frank Miller", "Male", "Pharmacist", 8500));
        staff.add(new Staff("S110", "Grace Lewis", "Female", "Administrator", 9500));
        
        
     launch(args);
     
    }
}
