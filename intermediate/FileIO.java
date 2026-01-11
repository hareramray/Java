/**
 * FILE I/O IN JAVA - Reading, Writing, File Operations
 * @author Java Learning Collection
 */
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class FileIO {

    public static void main(String[] args) {
        String testFile = "test_output.txt";
        String dataFile = "data_output.txt";
        
        // ==================== WRITING TO FILE ====================
        System.out.println("=== WRITING TO FILE ===");
        
        // Using FileWriter
        try (FileWriter writer = new FileWriter(testFile)) {
            writer.write("Hello, World!\n");
            writer.write("This is line 2.\n");
            writer.write("This is line 3.\n");
            System.out.println("Written to " + testFile);
        } catch (IOException e) {
            System.out.println("Error writing: " + e.getMessage());
        }
        
        // Using BufferedWriter (more efficient)
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(dataFile))) {
            writer.write("Buffered content line 1");
            writer.newLine();
            writer.write("Buffered content line 2");
            System.out.println("Written to " + dataFile);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        // Using PrintWriter
        try (PrintWriter pw = new PrintWriter(new FileWriter("print_output.txt"))) {
            pw.println("PrintWriter line 1");
            pw.printf("Formatted: %d + %.2f = %.2f%n", 10, 5.5, 15.5);
            System.out.println("Written to print_output.txt");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        // ==================== READING FROM FILE ====================
        System.out.println("\n=== READING FROM FILE ===");
        
        // Using BufferedReader
        try (BufferedReader reader = new BufferedReader(new FileReader(testFile))) {
            String line;
            System.out.println("Contents of " + testFile + ":");
            while ((line = reader.readLine()) != null) {
                System.out.println("  " + line);
            }
        } catch (IOException e) {
            System.out.println("Error reading: " + e.getMessage());
        }
        
        // Using Scanner
        try (Scanner scanner = new Scanner(new File(testFile))) {
            System.out.println("\nUsing Scanner:");
            while (scanner.hasNextLine()) {
                System.out.println("  " + scanner.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }
        
        // ==================== NIO.2 (Java 7+) ====================
        System.out.println("\n=== NIO.2 API ===");
        
        Path nioFile = Paths.get("nio_output.txt");
        
        // Write using Files class
        try {
            List<String> lines = Arrays.asList(
                "NIO Line 1",
                "NIO Line 2", 
                "NIO Line 3"
            );
            Files.write(nioFile, lines);
            System.out.println("Written to " + nioFile);
            
            // Read all lines
            List<String> readLines = Files.readAllLines(nioFile);
            System.out.println("Read from " + nioFile + ": " + readLines);
            
            // Read as string
            String content = Files.readString(nioFile);
            System.out.println("Content: " + content.replace("\n", " | "));
            
        } catch (IOException e) {
            System.out.println("NIO Error: " + e.getMessage());
        }
        
        // ==================== FILE OPERATIONS ====================
        System.out.println("\n=== FILE OPERATIONS ===");
        
        File file = new File(testFile);
        
        System.out.println("Name: " + file.getName());
        System.out.println("Path: " + file.getAbsolutePath());
        System.out.println("Exists: " + file.exists());
        System.out.println("Is File: " + file.isFile());
        System.out.println("Is Dir: " + file.isDirectory());
        System.out.println("Size: " + file.length() + " bytes");
        System.out.println("Readable: " + file.canRead());
        System.out.println("Writable: " + file.canWrite());
        
        // ==================== DIRECTORY OPERATIONS ====================
        System.out.println("\n=== DIRECTORY OPERATIONS ===");
        
        File dir = new File("test_directory");
        
        // Create directory
        if (dir.mkdir()) {
            System.out.println("Created: " + dir.getName());
        }
        
        // List files in current directory
        File currentDir = new File(".");
        String[] fileList = currentDir.list();
        System.out.println("Files in current directory:");
        for (String f : fileList) {
            System.out.println("  " + f);
        }
        
        // ==================== BINARY FILES ====================
        System.out.println("\n=== BINARY FILES ===");
        
        // Write binary data
        try (DataOutputStream dos = new DataOutputStream(
                new FileOutputStream("binary_output.dat"))) {
            dos.writeInt(42);
            dos.writeDouble(3.14159);
            dos.writeUTF("Hello Binary!");
            System.out.println("Binary data written");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        // Read binary data
        try (DataInputStream dis = new DataInputStream(
                new FileInputStream("binary_output.dat"))) {
            System.out.println("Int: " + dis.readInt());
            System.out.println("Double: " + dis.readDouble());
            System.out.println("String: " + dis.readUTF());
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        // ==================== OBJECT SERIALIZATION ====================
        System.out.println("\n=== OBJECT SERIALIZATION ===");
        
        PersonData person = new PersonData("Alice", 25, "alice@email.com");
        
        // Serialize object
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream("person.ser"))) {
            oos.writeObject(person);
            System.out.println("Object serialized: " + person);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        // Deserialize object
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream("person.ser"))) {
            PersonData loaded = (PersonData) ois.readObject();
            System.out.println("Object deserialized: " + loaded);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        // Cleanup test files
        new File(testFile).delete();
        new File(dataFile).delete();
        new File("print_output.txt").delete();
        new File("nio_output.txt").delete();
        new File("binary_output.dat").delete();
        new File("person.ser").delete();
        dir.delete();
        
        System.out.println("\n=== EXERCISES ===");
        System.out.println("1. Create a CSV reader/writer");
        System.out.println("2. Implement a simple file search");
        System.out.println("3. Create a configuration file reader");
    }
}

// ==================== SERIALIZABLE CLASS ====================

class PersonData implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    
    private String name;
    private int age;
    private transient String email; // Not serialized
    
    public PersonData(String name, int age, String email) {
        this.name = name;
        this.age = age;
        this.email = email;
    }
    
    @Override
    public String toString() {
        return "PersonData{name='" + name + "', age=" + age + 
               ", email='" + email + "'}";
    }
}
