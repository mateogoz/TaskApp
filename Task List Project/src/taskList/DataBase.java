package taskList;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import java.sql.*;


public class DataBase {

    // SQLite file name
    private static final String DB_URL = "jdbc:sqlite:tasks.db";

    //initalize database
    public DataBase() {
        createTables();
    }

    
    //creates connection to SQLite
    public Connection connect() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(DB_URL);
        } catch (SQLException e) {
            System.out.println("Error connecting to database: " + e.getMessage());
        }
        return conn;
    }

    //create tables for users and tasks
    private void createTables() {
    	/*
    	 * creates table
    	 * 1)creates unique id for user
    	 * 2)enforces unique username
    	 * 3)enforces a password
    	 */
        String userTableSQL = """
            CREATE TABLE IF NOT EXISTS users (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                username TEXT UNIQUE NOT NULL,
                password TEXT NOT NULL
            );
        """;
        /*
    	 * creates table
    	 * 1)creates unique id for task
    	 * 2)enforces title
    	 * 3)asks for discription
    	 * 4)asks for assignee
    	 * 5)see who its created by
    	 * 6)give it priority
    	 * 7)creates references for assigee and creator
    	 */
        String taskTableSQL = """
            CREATE TABLE IF NOT EXISTS tasks (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                title TEXT NOT NULL,
                description TEXT,
                assigned_to INTEGER NOT NULL,
                created_by INTEGER NOT NULL,
                priority INTEGER DEFAULT 0,
                completed INTEGER DEFAULT 0,
                FOREIGN KEY (assigned_to) REFERENCES users(id),
                FOREIGN KEY (created_by) REFERENCES users(id)
            );
        """;
        //checks if created successfully
        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {
            stmt.execute(userTableSQL);
            stmt.execute(taskTableSQL);
            System.out.println("Database and tables created successfully.");
        } catch (SQLException e) {
            System.out.println("Error creating tables: " + e.getMessage());
        }
    }

    //method to close database
    public static void closeResources(Connection conn, PreparedStatement ps, ResultSet rs) {
        try {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
            if (conn != null) conn.close();
        } catch (SQLException e) {
            System.out.println("Error closing database resources: " + e.getMessage());
        }
    }
}