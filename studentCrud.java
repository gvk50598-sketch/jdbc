import java.sql.*;
import java.util.Scanner;
public class StudentCRUD {
static final String URL = "jdbc:oracle:thin:@localhost:1521:xe";
static final String USER = "system";
static final String PASS = "password";
public static void main(String[] args) {
  try {
// Load Oracle Driver
Class.forName("oracle.jdbc.driver.OracleDriver");
// Establish Connection
Connection con = DriverManager.getConnection(URL, USER, PASS);
System.out.println("Connected to Oracle Database Successfully!");
Scanner sc = new Scanner(System.in);
int choice;
do {
System.out.println("\n===== STUDENTS CRUD MENU =====");
System.out.println("1. Insert Student");
System.out.println("2. View Students");
System.out.println("3. Update Student Name");
System.out.println("4. Delete Student");
System.out.println("5. Exit");
System.out.print("Enter your choice: ");
choice = sc.nextInt();
switch (choice) {
    // INSERT
case 1:
System.out.print("Enter Roll No: ");
int sid = sc.nextInt();
sc.nextLine();
System.out.print("Enter Name: ");
String sname = sc.nextLine();
System.out.print("Enter Age: ");
int age = sc.nextInt();
String insertQuery = "INSERT INTO students VALUES (?, ?, ?)";
PreparedStatement psInsert = con.prepareStatement(insertQuery);
psInsert.setInt(1, sid);
psInsert.setString(2, sname);
psInsert.setInt(3, age);
int rowsInserted = psInsert.executeUpdate();
    System.out.println(rowsInserted + " 1 row inserted");
psInsert.close();
break;
// VIEW
case 2:
String selectQuery = "SELECT * FROM students";
Statement stmt = con.createStatement();
ResultSet rs = stmt.executeQuery(selectQuery);
System.out.println("\nRollNo Name Age");
while (rs.next()) {
System.out.println(
rs.getInt("sid") + " " +
rs.getString("sname") + " " +
rs.getInt("age") + " "
);
}
rs.close();
stmt.close();
break;
// UPDATE (Only Name for simplicity)
case 3:
System.out.print("Enter Roll No to update: ");
int updateRoll = sc.nextInt();
sc.nextLine();
System.out.print("Enter New Name: ");
String newName = sc.nextLine();
    String updateQuery = "UPDATE students SET sname=? WHERE sid=?";
PreparedStatement psUpdate = con.prepareStatement(updateQuery);
psUpdate.setString(1, newName);
psUpdate.setInt(2, updateRoll);
int rowsUpdated = psUpdate.executeUpdate();
System.out.println(rowsUpdated + " 1 record updated successfully.");
psUpdate.close();
break;
// DELETE
  case 4:
System.out.print("Enter Roll No to delete: ");
int deleteRoll = sc.nextInt();
String deleteQuery = "DELETE FROM students WHERE sid=?";
PreparedStatement psDelete = con.prepareStatement(deleteQuery);
psDelete.setInt(1, deleteRoll);
int rowsDeleted = psDelete.executeUpdate();
System.out.println(rowsDeleted + " 1 record deleted successfully.");
psDelete.close();
break;
case 5:
System.out.println("Exiting Application...");
break;
default:
System.out.println("Invalid Choice!");
}
} while (choice != 5);
con.close();
    } catch (Exception e) {
e.printStackTrace();
}
}
}
