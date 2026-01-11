
/**
 * ============================================================================
 * JDBC DATABASE PROGRAMMING - Complete Database Operations
 * ============================================================================
 * JDBC connections, CRUD operations, transactions, and connection pooling.
 * 
 * @author Hareram Ray
 * @version 1.0
 * @since 2026-01-11
 */
import java.sql.*;
import java.util.*;

public class JDBCComplete {

    // Database configuration (H2 in-memory for demo)
    private static final String URL = "jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    public static void main(String[] args) {

        try {
            // =====================================================================
            // SECTION 1: ESTABLISHING CONNECTION
            // =====================================================================
            System.out.println("=".repeat(60));
            System.out.println("SECTION 1: ESTABLISHING CONNECTION");
            System.out.println("=".repeat(60));

            // Load driver (optional for modern JDBC)
            Class.forName("org.h2.Driver");
            System.out.println("Driver loaded successfully");

            // Get connection
            try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
                System.out.println("Connected to: " + conn.getMetaData().getURL());
                System.out.println("Driver: " + conn.getMetaData().getDriverName());

                // Initialize database
                initializeDatabase(conn);

                // =====================================================================
                // SECTION 2: STATEMENT (Simple SQL)
                // =====================================================================
                System.out.println("\n" + "=".repeat(60));
                System.out.println("SECTION 2: STATEMENT (Simple SQL)");
                System.out.println("=".repeat(60));

                try (Statement stmt = conn.createStatement()) {
                    // Execute query
                    ResultSet rs = stmt.executeQuery("SELECT * FROM users");

                    System.out.println("All users:");
                    while (rs.next()) {
                        System.out.printf("  ID: %d, Name: %s, Email: %s%n",
                                rs.getInt("id"),
                                rs.getString("name"),
                                rs.getString("email"));
                    }
                }

                // =====================================================================
                // SECTION 3: PREPARED STATEMENT (Parameterized)
                // =====================================================================
                System.out.println("\n" + "=".repeat(60));
                System.out.println("SECTION 3: PREPARED STATEMENT");
                System.out.println("=".repeat(60));

                // Insert with PreparedStatement (prevents SQL injection)
                String insertSQL = "INSERT INTO users (name, email, age) VALUES (?, ?, ?)";
                try (PreparedStatement pstmt = conn.prepareStatement(insertSQL,
                        Statement.RETURN_GENERATED_KEYS)) {

                    pstmt.setString(1, "Diana");
                    pstmt.setString(2, "diana@email.com");
                    pstmt.setInt(3, 28);

                    int affected = pstmt.executeUpdate();
                    System.out.println("Inserted " + affected + " row(s)");

                    // Get generated key
                    ResultSet keys = pstmt.getGeneratedKeys();
                    if (keys.next()) {
                        System.out.println("Generated ID: " + keys.getInt(1));
                    }
                }

                // Select with PreparedStatement
                String selectSQL = "SELECT * FROM users WHERE age > ?";
                try (PreparedStatement pstmt = conn.prepareStatement(selectSQL)) {
                    pstmt.setInt(1, 25);

                    ResultSet rs = pstmt.executeQuery();
                    System.out.println("\nUsers older than 25:");
                    while (rs.next()) {
                        System.out.printf("  %s (%d years old)%n",
                                rs.getString("name"), rs.getInt("age"));
                    }
                }

                // =====================================================================
                // SECTION 4: BATCH OPERATIONS
                // =====================================================================
                System.out.println("\n" + "=".repeat(60));
                System.out.println("SECTION 4: BATCH OPERATIONS");
                System.out.println("=".repeat(60));

                String batchSQL = "INSERT INTO users (name, email, age) VALUES (?, ?, ?)";
                try (PreparedStatement pstmt = conn.prepareStatement(batchSQL)) {

                    String[][] newUsers = {
                            { "Eve", "eve@email.com", "22" },
                            { "Frank", "frank@email.com", "35" },
                            { "Grace", "grace@email.com", "29" }
                    };

                    for (String[] user : newUsers) {
                        pstmt.setString(1, user[0]);
                        pstmt.setString(2, user[1]);
                        pstmt.setInt(3, Integer.parseInt(user[2]));
                        pstmt.addBatch();
                    }

                    int[] results = pstmt.executeBatch();
                    System.out.println("Batch inserted " + results.length + " rows");
                }

                // =====================================================================
                // SECTION 5: TRANSACTIONS
                // =====================================================================
                System.out.println("\n" + "=".repeat(60));
                System.out.println("SECTION 5: TRANSACTIONS");
                System.out.println("=".repeat(60));

                // Disable auto-commit
                conn.setAutoCommit(false);

                try {
                    // Transfer money example
                    String debitSQL = "UPDATE accounts SET balance = balance - ? WHERE id = ?";
                    String creditSQL = "UPDATE accounts SET balance = balance + ? WHERE id = ?";

                    try (PreparedStatement debit = conn.prepareStatement(debitSQL);
                            PreparedStatement credit = conn.prepareStatement(creditSQL)) {

                        double amount = 100.0;

                        // Debit from account 1
                        debit.setDouble(1, amount);
                        debit.setInt(2, 1);
                        debit.executeUpdate();

                        // Credit to account 2
                        credit.setDouble(1, amount);
                        credit.setInt(2, 2);
                        credit.executeUpdate();

                        // Commit transaction
                        conn.commit();
                        System.out.println("Transfer of $" + amount + " completed");
                    }

                    // Show account balances
                    showAccounts(conn);

                } catch (SQLException e) {
                    conn.rollback();
                    System.out.println("Transaction rolled back: " + e.getMessage());
                } finally {
                    conn.setAutoCommit(true);
                }

                // =====================================================================
                // SECTION 6: RESULT SET METADATA
                // =====================================================================
                System.out.println("\n" + "=".repeat(60));
                System.out.println("SECTION 6: RESULT SET METADATA");
                System.out.println("=".repeat(60));

                try (Statement stmt = conn.createStatement()) {
                    ResultSet rs = stmt.executeQuery("SELECT * FROM users");
                    ResultSetMetaData meta = rs.getMetaData();

                    System.out.println("Table columns:");
                    for (int i = 1; i <= meta.getColumnCount(); i++) {
                        System.out.printf("  %s (%s) - Nullable: %s%n",
                                meta.getColumnName(i),
                                meta.getColumnTypeName(i),
                                meta.isNullable(i) == ResultSetMetaData.columnNullable ? "Yes" : "No");
                    }
                }

                // =====================================================================
                // SECTION 7: DATABASE METADATA
                // =====================================================================
                System.out.println("\n" + "=".repeat(60));
                System.out.println("SECTION 7: DATABASE METADATA");
                System.out.println("=".repeat(60));

                DatabaseMetaData dbMeta = conn.getMetaData();
                System.out.println("Database: " + dbMeta.getDatabaseProductName() +
                        " " + dbMeta.getDatabaseProductVersion());
                System.out.println("JDBC Driver: " + dbMeta.getDriverName() +
                        " " + dbMeta.getDriverVersion());
                System.out.println("Supports transactions: " + dbMeta.supportsTransactions());
                System.out.println("Supports batch updates: " + dbMeta.supportsBatchUpdates());

                // List tables
                ResultSet tables = dbMeta.getTables(null, null, "%", new String[] { "TABLE" });
                System.out.println("\nTables:");
                while (tables.next()) {
                    System.out.println("  " + tables.getString("TABLE_NAME"));
                }

                // =====================================================================
                // SECTION 8: CALLABLE STATEMENT (Stored Procedures)
                // =====================================================================
                System.out.println("\n" + "=".repeat(60));
                System.out.println("SECTION 8: CALLABLE STATEMENT");
                System.out.println("=".repeat(60));

                // Create stored procedure
                try (Statement stmt = conn.createStatement()) {
                    stmt.execute("""
                                CREATE ALIAS IF NOT EXISTS GET_USER_COUNT AS $$
                                int getUserCount(Connection conn) throws SQLException {
                                    ResultSet rs = conn.createStatement()
                                        .executeQuery("SELECT COUNT(*) FROM users");
                                    rs.next();
                                    return rs.getInt(1);
                                }
                                $$
                            """);
                }

                // Call stored procedure
                try (CallableStatement cstmt = conn.prepareCall("{? = call GET_USER_COUNT()}")) {
                    cstmt.registerOutParameter(1, Types.INTEGER);
                    cstmt.execute();
                    int count = cstmt.getInt(1);
                    System.out.println("User count from procedure: " + count);
                }

                // =====================================================================
                // SECTION 9: DAO PATTERN EXAMPLE
                // =====================================================================
                System.out.println("\n" + "=".repeat(60));
                System.out.println("SECTION 9: DAO PATTERN");
                System.out.println("=".repeat(60));

                UserDAO userDAO = new UserDAO(conn);

                // Create
                User newUser = new User(0, "Henry", "henry@email.com", 27);
                userDAO.create(newUser);
                System.out.println("Created: " + newUser.getName());

                // Read
                User found = userDAO.findById(1);
                System.out.println("Found: " + found);

                // Update
                found.setAge(31);
                userDAO.update(found);
                System.out.println("Updated: " + userDAO.findById(1));

                // Find all
                List<User> allUsers = userDAO.findAll();
                System.out.println("Total users: " + allUsers.size());

                // Delete
                userDAO.delete(allUsers.get(allUsers.size() - 1).getId());
                System.out.println("Deleted last user");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("\n" + "=".repeat(60));
        System.out.println("PROGRAM COMPLETE");
        System.out.println("=".repeat(60));
    }

    private static void initializeDatabase(Connection conn) throws SQLException {
        try (Statement stmt = conn.createStatement()) {
            // Create users table
            stmt.execute("""
                        CREATE TABLE IF NOT EXISTS users (
                            id INT AUTO_INCREMENT PRIMARY KEY,
                            name VARCHAR(100) NOT NULL,
                            email VARCHAR(100) UNIQUE,
                            age INT
                        )
                    """);

            // Create accounts table
            stmt.execute("""
                        CREATE TABLE IF NOT EXISTS accounts (
                            id INT PRIMARY KEY,
                            owner VARCHAR(100),
                            balance DECIMAL(10,2)
                        )
                    """);

            // Insert sample data
            stmt.execute("INSERT INTO users (name, email, age) VALUES ('Alice', 'alice@email.com', 25)");
            stmt.execute("INSERT INTO users (name, email, age) VALUES ('Bob', 'bob@email.com', 30)");
            stmt.execute("INSERT INTO users (name, email, age) VALUES ('Charlie', 'charlie@email.com', 35)");

            stmt.execute("INSERT INTO accounts VALUES (1, 'Alice', 1000.00)");
            stmt.execute("INSERT INTO accounts VALUES (2, 'Bob', 500.00)");

            System.out.println("Database initialized with sample data");
        }
    }

    private static void showAccounts(Connection conn) throws SQLException {
        try (Statement stmt = conn.createStatement()) {
            ResultSet rs = stmt.executeQuery("SELECT * FROM accounts");
            System.out.println("Account balances:");
            while (rs.next()) {
                System.out.printf("  %s: $%.2f%n",
                        rs.getString("owner"), rs.getDouble("balance"));
            }
        }
    }
}

// ============================================================================
// USER ENTITY
// ============================================================================

class User {
    private int id;
    private String name;
    private String email;
    private int age;

    public User(int id, String name, String email, int age) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
    }

    // Getters and setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "User{id=" + id + ", name='" + name + "', email='" + email + "', age=" + age + "}";
    }
}

// ============================================================================
// USER DAO (Data Access Object)
// ============================================================================

class UserDAO {
    private final Connection conn;

    public UserDAO(Connection conn) {
        this.conn = conn;
    }

    public void create(User user) throws SQLException {
        String sql = "INSERT INTO users (name, email, age) VALUES (?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, user.getName());
            pstmt.setString(2, user.getEmail());
            pstmt.setInt(3, user.getAge());
            pstmt.executeUpdate();

            ResultSet keys = pstmt.getGeneratedKeys();
            if (keys.next()) {
                user.setId(keys.getInt(1));
            }
        }
    }

    public User findById(int id) throws SQLException {
        String sql = "SELECT * FROM users WHERE id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return mapRow(rs);
            }
        }
        return null;
    }

    public List<User> findAll() throws SQLException {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM users";
        try (Statement stmt = conn.createStatement()) {
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                users.add(mapRow(rs));
            }
        }
        return users;
    }

    public void update(User user) throws SQLException {
        String sql = "UPDATE users SET name = ?, email = ?, age = ? WHERE id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, user.getName());
            pstmt.setString(2, user.getEmail());
            pstmt.setInt(3, user.getAge());
            pstmt.setInt(4, user.getId());
            pstmt.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM users WHERE id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }

    private User mapRow(ResultSet rs) throws SQLException {
        return new User(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("email"),
                rs.getInt("age"));
    }
}
