package myform;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class test extends Frame implements ActionListener{
	
	private static final long serialVersionUID = 1L;
	String url = "jdbc:mysql://localhost:3306/myform";
    String user = "root";   
    String password = "Dipak@1195"; 
    Scanner sc = new Scanner(System.in);
    Connection conn = null;
    PreparedStatement preparedStatement = null;
    
    TextField t1, t2, t3;
    TextField t4;
    TextArea ta1;
    Checkbox r1, r2;
    Checkbox c1,c2,c3,c4;

    public test() {
        super(" Admission form");
            
        setSize(500, 500);
        setLayout(null);

        Label l1, l2, l3, l4, l5, l6 ;
        CheckboxGroup cbg = new CheckboxGroup();
        
        Button submit = new Button("Submit");

        r1 = new Checkbox("Male", cbg, false);
        r2 = new Checkbox("Female", cbg, true);
        
        c1= new Checkbox("Java");
        c2= new Checkbox("javascript");
        c3= new Checkbox("python");
        c4= new Checkbox("c");
        

        l1 = new Label("First Name");
        l2 = new Label("Middle Name");
        l3 = new Label("Last Name");
        l4 = new Label("Gender");
        l5 = new Label("Address");
        l6 = new Label("Select Programming Language");
        Label l7 = new Label("Mail ID");



        t1 = new TextField();
        t2 = new TextField();
        t3 = new TextField();
        t4 = new TextField();
        ta1 = new TextArea();

        l1.setBounds(30, 50, 80, 20);
        t1.setBounds(120, 50, 300, 25);

        l2.setBounds(30, 90, 80, 20);
        t2.setBounds(120, 90, 300, 25);

        l3.setBounds(30, 130, 80, 20);
        t3.setBounds(120, 130, 300, 25);
        
        l7.setBounds(30, 170, 80, 20);
        t4.setBounds(120, 170, 300, 25);

        l4.setBounds(30, 210, 80, 20);
        r1.setBounds(120, 210, 80, 25);
        r2.setBounds(210, 210, 100, 25);

        l5.setBounds(30, 250, 80, 20);
        ta1.setBounds(120, 250, 300, 120);
        
        l6.setBounds(30, 380, 200, 20);
        c1.setBounds(30, 410, 80, 20);
        c2.setBounds(130, 410, 80, 20);
        c3.setBounds(230, 410, 80, 20);
        c4.setBounds(330, 410, 80, 20);
        
        submit.setBounds(150, 450, 100, 30);


        add(l1);
        add(t1);

        add(l2);
        add(t2);

        add(l3);
        add(t3);

        add(l4);
        add(r1);
        add(r2);

        add(l5);
        add(ta1);
        
        add(l6);
        add(c1);
        add(c2);
        add(c3);
        add(c4);
       
        add(l7);
        add(t4);

        submit.addActionListener(this);
        add(submit);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
                System.exit(0);
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new test();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        System.out.println("First Name: " + t1.getText());
        System.out.println("Middle Name: " + t2.getText());
        System.out.println("Last Name: " + t3.getText());
        System.out.println("mail id: " + t4.getText());
        System.out.println("Gender: " + (r1.getState() ? "Male" : "Female"));
        System.out.println("Address: " + ta1.getText());
        
        String result = "Selected Languages: ";
        if (c1.getState()) result += "Java ";
        if (c2.getState()) result += "javascript";
        if (c3.getState()) result += "python ";
        if (c4.getState()) result += "C ";

		  try {
				
	            Class.forName("com.mysql.cj.jdbc.Driver");
	            conn = DriverManager.getConnection(url, user, password);
	            String sql = "INSERT INTO form (first_name, middle_name, last_name, mail_id, gender, address, language) VALUES (?, ?, ?, ?, ?, ?, ?)";

	            preparedStatement = conn.prepareStatement(sql);

	       
	            String value1 = t1.getText();
	            String value2 = t2.getText();
	            String value3 = t3.getText();
	            String value7 = t4.getText();
	            String value4= (r1.getState() ? "Male" : "Female");
	            String value5= ta1.getText();
	            String value6 = "";
	            if (c1.getState()) value6 += "Java ";
	            if (c2.getState()) value6 += "javascript ";
	            if (c3.getState()) value6 += "python";
	            if (c4.getState()) value6 += "C ";
	       
	            preparedStatement.setString(1, value1);
	            preparedStatement.setString(2, value2);
	            preparedStatement.setString(3, value3);
				preparedStatement.setString(4, value7); 
	            preparedStatement.setString(5, value4);
	            preparedStatement.setString(6, value5);
	            preparedStatement.setString(7, value6);

	            
	     
	            int rowsAffected = preparedStatement.executeUpdate();
	            if (rowsAffected > 0) {
	                System.out.println("Record inserted successfully!");
	            } else {
	                System.out.println("Failed to insert record.");
	            }

	        } catch (ClassNotFoundException e3) {
	            System.err.println("JDBC Driver not found: " + e3.getMessage());
	        } catch (SQLException e4) {
	            System.err.println("Database error: " + e4.getMessage());
	        } finally {

	            try {
	                if (preparedStatement != null) preparedStatement.close();
	                if (conn != null) conn.close();
	          
	            } catch (SQLException e5) {
	                System.err.println("Error closing resources: " + e5.getMessage());
	            }
	        }
        
    }




		
		
}


