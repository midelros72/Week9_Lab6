package application;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class EmploymentFormPane extends GridPane {

    // Database credentials
    private static final String URL = "jdbc:mysql://localhost:3306/week9_labWork_michael";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "1977R0w3n@";

    public EmploymentFormPane() {
        setAlignment(Pos.TOP_CENTER);
        setPadding(new Insets(20));
        setHgap(10);
        setVgap(10);

        // Title
        Text title = new Text("Employment Application Form");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        add(title, 0, 0, 2, 1);

        // First and Last Name
        Label lblFirstName = new Label("First name *");
        TextField tfFirstName = new TextField();
        Label lblLastName = new Label("Last name *");
        TextField tfLastName = new TextField();
        add(lblFirstName, 0, 1);
        add(tfFirstName, 1, 1);
        add(lblLastName, 2, 1);
        add(tfLastName, 3, 1);

        // Email
        Label lblEmail = new Label("Email *");
        TextField tfEmail = new TextField();
        add(lblEmail, 0, 2);
        add(tfEmail, 1, 2, 3, 1);

        // Portfolio Website
        Label lblPortfolio = new Label("Portfolio website");
        TextField tfPortfolio = new TextField("http://");
        add(lblPortfolio, 0, 3);
        add(tfPortfolio, 1, 3, 3, 1);

        // Position
        Label lblPosition = new Label("Position you are applying for *");
        TextField tfPosition = new TextField();
        add(lblPosition, 0, 4);
        add(tfPosition, 1, 4, 3, 1);

        // Salary and Start date
        Label lblSalary = new Label("Salary requirements");
        TextField tfSalary = new TextField();
        Label lblStart = new Label("When can you start?");
        TextField tfStart = new TextField();
        add(lblSalary, 0, 5);
        add(tfSalary, 1, 5);
        add(lblStart, 2, 5);
        add(tfStart, 3, 5);

        // Phone and Fax
        Label lblPhone = new Label("Phone *");
        TextField tfPhone = new TextField();
        Label lblFax = new Label("Fax");
        TextField tfFax = new TextField();
        add(lblPhone, 0, 6);
        add(tfPhone, 1, 6);
        add(lblFax, 2, 6);
        add(tfFax, 3, 6);

        // Relocation
        Label lblRelocate = new Label("Are you willing to relocate?");
        ToggleGroup relocateGroup = new ToggleGroup();
        RadioButton rbYes = new RadioButton("Yes");
        RadioButton rbNo = new RadioButton("No");
        RadioButton rbNotSure = new RadioButton("Not sure");
        rbYes.setToggleGroup(relocateGroup);
        rbNo.setToggleGroup(relocateGroup);
        rbNotSure.setToggleGroup(relocateGroup);
        add(lblRelocate, 0, 7);
        add(rbYes, 1, 7);
        add(rbNo, 2, 7);
        add(rbNotSure, 3, 7);

        // Last company
        Label lblCompany = new Label("Last company you worked for");
        TextField tfCompany = new TextField();
        add(lblCompany, 0, 8);
        add(tfCompany, 1, 8, 3, 1);

        // Reference / Comments
        Label lblReference = new Label("Reference / Comments / Questions");
        TextArea taReference = new TextArea();
        taReference.setPrefRowCount(8);
        add(lblReference, 0, 9);
        add(taReference, 0, 10, 4, 1);

        // Submit button
        Button btnSubmit = new Button("Submit");
        add(btnSubmit, 0, 11);

        // Read button
        Button btnRead = new Button("Read");
        add(btnRead, 1, 11);

        // Submit button action: Insert into Database
        btnSubmit.setOnAction(e -> {
            try {
                // Get form values
                String firstName = tfFirstName.getText();
                String lastName = tfLastName.getText();
                String email = tfEmail.getText();
                String portfolio = tfPortfolio.getText();
                String position = tfPosition.getText();
                String salaryText = tfSalary.getText();
                String startDate = tfStart.getText();
                String phone = tfPhone.getText();
                String fax = tfFax.getText();
                String relocate = ((RadioButton) relocateGroup.getSelectedToggle()).getText();
                String lastCompany = tfCompany.getText();
                String reference = taReference.getText();

                double salary = 0.0;
                if (!salaryText.isEmpty()) {
                    salary = Double.parseDouble(salaryText);
                }

                // Connect to MySQL
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                System.out.println("Connection Established Successfully");

                // SQL Insert Statement
                String sql = "INSERT INTO Employee (FirstName, LastName, Email, PortfolioWebsite, " +
                        "PositionApplied, SalaryRequirements, StartDate, Phone, Fax, " +
                        "WillingToRelocate, LastCompany, ReferenceComments) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

                PreparedStatement pstmt = conn.prepareStatement(sql);
                pstmt.setString(1, firstName);
                pstmt.setString(2, lastName);
                pstmt.setString(3, email);
                pstmt.setString(4, portfolio);
                pstmt.setString(5, position);
                pstmt.setDouble(6, salary);
                pstmt.setString(7, startDate);
                pstmt.setString(8, phone);
                pstmt.setString(9, fax);
                pstmt.setString(10, relocate);
                pstmt.setString(11, lastCompany);
                pstmt.setString(12, reference);

                int rows = pstmt.executeUpdate();
                if (rows > 0) {
                    showAlert(Alert.AlertType.INFORMATION, "Success", "Application Submitted Successfully!");

                    // Clear all fields after submission
                    tfFirstName.clear();
                    tfLastName.clear();
                    tfEmail.clear();
                    tfPortfolio.setText("http://");
                    tfPosition.clear();
                    tfSalary.clear();
                    tfStart.clear();
                    tfPhone.clear();
                    tfFax.clear();
                    relocateGroup.selectToggle(null);
                    tfCompany.clear();
                    taReference.clear();
                }

                conn.close();
            } catch (Exception ex) {
                ex.printStackTrace();
                showAlert(Alert.AlertType.ERROR, "Error", "Failed to submit application: " + ex.getMessage());
            }
        });

        // Read button action: Read from Database
        btnRead.setOnAction(e -> {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);

                String sql = "SELECT * FROM Employee";
                PreparedStatement pstmt = conn.prepareStatement(sql);
                java.sql.ResultSet rs = pstmt.executeQuery();

                StringBuilder sb = new StringBuilder();
                while (rs.next()) {
                    sb.append("Name: ").append(rs.getString("FirstName")).append(" ").append(rs.getString("LastName")).append("\n");
                    sb.append("Email: ").append(rs.getString("Email")).append("\n");
                    sb.append("Portfolio: ").append(rs.getString("PortfolioWebsite")).append("\n");
                    sb.append("Position: ").append(rs.getString("PositionApplied")).append("\n");
                    sb.append("Salary: ").append(rs.getDouble("SalaryRequirements")).append("\n");
                    sb.append("Start Date: ").append(rs.getString("StartDate")).append("\n");
                    sb.append("Phone: ").append(rs.getString("Phone")).append("\n");
                    sb.append("Fax: ").append(rs.getString("Fax")).append("\n");
                    sb.append("Relocate: ").append(rs.getString("WillingToRelocate")).append("\n");
                    sb.append("Last Company: ").append(rs.getString("LastCompany")).append("\n");
                    sb.append("Reference: ").append(rs.getString("ReferenceComments")).append("\n");
                    sb.append("-----------------------------------\n");
                }

                taReference.setText(sb.toString());
                conn.close();
            } catch (Exception ex) {
                ex.printStackTrace();
                showAlert(Alert.AlertType.ERROR, "Error", "Failed to read data: " + ex.getMessage());
            }
        });
    }

    // Helper: Show alert
    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
