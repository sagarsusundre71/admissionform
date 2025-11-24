package Myform;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class test extends Frame implements ActionListener {
	String url = "jdbc:mysql://localhost:3306/myform2";
    String user = "root";   
    String password = "root"; 
    Scanner sc = new Scanner(System.in);

    Connection conn = null;
    PreparedStatement preparedStatement = null;
    
    TextField t1, t2, t3;
    TextArea ta1;
    Checkbox r1, r2;
    Checkbox c1,c2,c3,c4;

    public test() {
        super("My Admission form");
            
        setSize(500, 500);
        setLayout(null);

        Label l1, l2, l3, l4, l5, l6 ;
        CheckboxGroup cbg = new CheckboxGroup();
        
        Button submit = new Button("Submit");

        r1 = new Checkbox("Male", cbg, false);
        r2 = new Checkbox("Female", cbg, false);
        
        c1= new Checkbox("Java");
        c2= new Checkbox("Python");
        c3= new Checkbox("C");
        c4= new Checkbox("C++");
        

        l1 = new Label("First Name");
        l2 = new Label("Middle Name");
        l3 = new Label("Last Name");
        l4 = new Label("Gender");
        l5 = new Label("Address");
        l6 = new Label("Select Programming Language");

        t1 = new TextField();
        t2 = new TextField();
        t3 = new TextField();

        ta1 = new TextArea();

        l1.setBounds(30, 50, 80, 20);
        t1.setBounds(120, 50, 300, 25);

        l2.setBounds(30, 90, 80, 20);
        t2.setBounds(120, 90, 300, 25);

        l3.setBounds(30, 130, 80, 20);
        t3.setBounds(120, 130, 300, 25);

        l4.setBounds(30, 170, 80, 20);
        r1.setBounds(120, 170, 80, 25);
        r2.setBounds(210, 170, 100, 25);

        l5.setBounds(30, 210, 80, 20);
        ta1.setBounds(120, 210, 300, 120);
        
        l6.setBounds(30, 350, 200, 20);
        c1.setBounds(30,370,80,20);
        c2.setBounds(130,370,80,20);
        c3.setBounds(230,370,80,20);
        c4.setBounds(330,370,80,20);
        
        submit.setBounds(120, 400, 80, 30);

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
        System.out.println("Gender: " + (r1.getState() ? "Male" : "Female"));
        System.out.println("Address: " + ta1.getText());
        
        String result = "Selected Languages: ";
        if (c1.getState()) result += "Java ";
        if (c2.getState()) result += "Python ";
        if (c3.getState()) result += "C ";
        if (c4.getState()) result += "C++ ";

		  try {
				
	            Class.forName("com.mysql.cj.jdbc.Driver");
	            conn = DriverManager.getConnection(url, user, password);
	            String sql = "INSERT INTO form (first_name, middle_name, last_name, gender, address, language) VALUES (?, ?, ?, ?, ?, ?)";
	            preparedStatement = conn.prepareStatement(sql);

	       
	            String value1 = t1.getText();
	            String value2 = t2.getText();
	            String value3 = t3.getText();
	            String value4= (r1.getState() ? "Male" : "Female");
	            String value5= ta1.getText();
	            String value6 = "";
	            if (c1.getState()) value6 += "Java ";
	            if (c2.getState()) value6 += "Python ";
	            if (c3.getState()) value6 += "C ";
	            if (c4.getState()) value6 += "C++ ";
	       
	            preparedStatement.setString(1, value1);
	            preparedStatement.setString(2, value2);
	            preparedStatement.setString(3, value3);
	            preparedStatement.setString(4, value4);
	            preparedStatement.setString(5, value5);
	            preparedStatement.setString(6, value6);

	     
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
    public Connection getConnection() {
        Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/myform2",
                "root",
                "root"
            );
            System.out.println("Database Connected Successfully!");
        } catch (Exception e) {
            System.out.println("Database Connection Failed: " + e.getMessage());
        }
        return conn;
    }

}


