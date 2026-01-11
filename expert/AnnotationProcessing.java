/**
 * ANNOTATION PROCESSING - Custom Annotations and Processing
 * @author Java Learning Collection
 */
import java.lang.annotation.*;
import java.lang.reflect.*;
import java.util.*;

public class AnnotationProcessing {

    public static void main(String[] args) throws Exception {
        
        // ==================== BUILT-IN ANNOTATIONS ====================
        System.out.println("=== BUILT-IN ANNOTATIONS ===");
        System.out.println("@Override - Method overrides superclass method");
        System.out.println("@Deprecated - Marks as deprecated");
        System.out.println("@SuppressWarnings - Suppress compiler warnings");
        System.out.println("@FunctionalInterface - Single abstract method interface");
        System.out.println("@SafeVarargs - Suppress varargs warnings");
        
        // ==================== RETENTION POLICIES ====================
        System.out.println("\n=== RETENTION POLICIES ===");
        System.out.println("SOURCE - Discarded by compiler");
        System.out.println("CLASS - In bytecode, not at runtime");
        System.out.println("RUNTIME - Available at runtime via reflection");
        
        // ==================== ELEMENT TYPES ====================
        System.out.println("\n=== ELEMENT TYPES ===");
        System.out.println("TYPE, METHOD, FIELD, PARAMETER, CONSTRUCTOR, etc.");
        
        // ==================== CUSTOM ANNOTATION EXAMPLE ====================
        System.out.println("\n=== USING CUSTOM ANNOTATIONS ===");
        
        UserService service = new UserService();
        
        // Process class-level annotation
        Class<?> clazz = service.getClass();
        if (clazz.isAnnotationPresent(Service.class)) {
            Service svc = clazz.getAnnotation(Service.class);
            System.out.println("Service: " + svc.name() + " v" + svc.version());
        }
        
        // Process method annotations
        for (Method method : clazz.getDeclaredMethods()) {
            if (method.isAnnotationPresent(Loggable.class)) {
                Loggable log = method.getAnnotation(Loggable.class);
                System.out.println("Loggable method: " + method.getName() + 
                    " (level=" + log.level() + ")");
            }
            
            if (method.isAnnotationPresent(Validate.class)) {
                System.out.println("Validated method: " + method.getName());
            }
        }
        
        // ==================== SIMPLE VALIDATION FRAMEWORK ====================
        System.out.println("\n=== VALIDATION FRAMEWORK ===");
        
        User validUser = new User("Alice", "alice@email.com", 25);
        User invalidUser = new User("", "invalid-email", -5);
        
        System.out.println("Valid user errors: " + Validator.validate(validUser));
        System.out.println("Invalid user errors: " + Validator.validate(invalidUser));
        
        // ==================== SIMPLE DEPENDENCY INJECTION ====================
        System.out.println("\n=== DEPENDENCY INJECTION ===");
        
        Container container = new Container();
        container.register(Logger.class, new ConsoleLogger());
        container.register(Database.class, new MySQLDatabase());
        
        Application app = container.create(Application.class);
        app.run();
        
        // ==================== SERIALIZATION ANNOTATIONS ====================
        System.out.println("\n=== JSON SERIALIZATION ===");
        
        Product product = new Product(1, "Laptop", 999.99, "secretKey123");
        String json = JsonSerializer.serialize(product);
        System.out.println("Serialized: " + json);
        
        // ==================== REPEATABLE ANNOTATIONS (Java 8+) ====================
        System.out.println("\n=== REPEATABLE ANNOTATIONS ===");
        
        Class<?> taskClass = ScheduledTask.class;
        Schedule[] schedules = taskClass.getAnnotationsByType(Schedule.class);
        for (Schedule s : schedules) {
            System.out.println("Schedule: " + s.cron());
        }
        
        System.out.println("\n=== EXERCISES ===");
        System.out.println("1. Create @Transactional annotation");
        System.out.println("2. Build @Cacheable annotation processor");
        System.out.println("3. Create @Test framework like JUnit");
    }
}

// ==================== CUSTOM ANNOTATIONS ====================

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface Service {
    String name();
    String version() default "1.0";
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface Loggable {
    String level() default "INFO";
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface Validate {}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface NotEmpty {
    String message() default "Field cannot be empty";
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface Email {
    String message() default "Invalid email format";
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface Min {
    int value();
    String message() default "Value below minimum";
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface Inject {}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface JsonField {
    String name() default "";
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface JsonIgnore {}

@Retention(RetentionPolicy.RUNTIME)
@Repeatable(Schedules.class)
@Target(ElementType.TYPE)
@interface Schedule {
    String cron();
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface Schedules {
    Schedule[] value();
}

// ==================== ANNOTATED CLASSES ====================

@Service(name = "UserService", version = "2.0")
class UserService {
    @Loggable(level = "DEBUG")
    public void findUser(int id) {}
    
    @Loggable
    @Validate
    public void createUser(String name) {}
    
    public void deleteUser(int id) {}
}

class User {
    @NotEmpty
    private String name;
    
    @Email
    private String email;
    
    @Min(value = 0, message = "Age must be positive")
    private int age;
    
    public User(String name, String email, int age) {
        this.name = name;
        this.email = email;
        this.age = age;
    }
}

// ==================== VALIDATOR ====================

class Validator {
    public static List<String> validate(Object obj) {
        List<String> errors = new ArrayList<>();
        
        for (Field field : obj.getClass().getDeclaredFields()) {
            field.setAccessible(true);
            try {
                Object value = field.get(obj);
                
                if (field.isAnnotationPresent(NotEmpty.class)) {
                    if (value == null || value.toString().isEmpty()) {
                        errors.add(field.getAnnotation(NotEmpty.class).message());
                    }
                }
                
                if (field.isAnnotationPresent(Email.class)) {
                    if (value != null && !value.toString().contains("@")) {
                        errors.add(field.getAnnotation(Email.class).message());
                    }
                }
                
                if (field.isAnnotationPresent(Min.class)) {
                    Min min = field.getAnnotation(Min.class);
                    if (value instanceof Number && ((Number) value).intValue() < min.value()) {
                        errors.add(min.message());
                    }
                }
            } catch (IllegalAccessException e) {}
        }
        return errors;
    }
}

// ==================== DI CONTAINER ====================

class Container {
    private Map<Class<?>, Object> instances = new HashMap<>();
    
    public <T> void register(Class<T> type, T instance) {
        instances.put(type, instance);
    }
    
    @SuppressWarnings("unchecked")
    public <T> T create(Class<T> clazz) throws Exception {
        T instance = clazz.getDeclaredConstructor().newInstance();
        for (Field field : clazz.getDeclaredFields()) {
            if (field.isAnnotationPresent(Inject.class)) {
                field.setAccessible(true);
                field.set(instance, instances.get(field.getType()));
            }
        }
        return instance;
    }
}

interface Logger { void log(String msg); }
interface Database { void query(String sql); }

class ConsoleLogger implements Logger {
    public void log(String msg) { System.out.println("[LOG] " + msg); }
}

class MySQLDatabase implements Database {
    public void query(String sql) { System.out.println("[DB] " + sql); }
}

class Application {
    @Inject Logger logger;
    @Inject Database database;
    
    public void run() {
        logger.log("Application started");
        database.query("SELECT * FROM users");
    }
}

// ==================== JSON SERIALIZER ====================

class JsonSerializer {
    public static String serialize(Object obj) {
        StringBuilder sb = new StringBuilder("{");
        List<String> pairs = new ArrayList<>();
        
        for (Field field : obj.getClass().getDeclaredFields()) {
            if (field.isAnnotationPresent(JsonIgnore.class)) continue;
            
            field.setAccessible(true);
            try {
                String name = field.isAnnotationPresent(JsonField.class) && 
                    !field.getAnnotation(JsonField.class).name().isEmpty()
                    ? field.getAnnotation(JsonField.class).name()
                    : field.getName();
                    
                Object value = field.get(obj);
                String valStr = value instanceof String ? "\"" + value + "\"" : String.valueOf(value);
                pairs.add("\"" + name + "\":" + valStr);
            } catch (IllegalAccessException e) {}
        }
        sb.append(String.join(",", pairs)).append("}");
        return sb.toString();
    }
}

class Product {
    @JsonField(name = "product_id")
    private int id;
    
    @JsonField
    private String name;
    
    private double price;
    
    @JsonIgnore
    private String secretKey;
    
    public Product(int id, String name, double price, String secretKey) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.secretKey = secretKey;
    }
}

// ==================== REPEATABLE ANNOTATION ====================

@Schedule(cron = "0 0 * * *")
@Schedule(cron = "0 12 * * *")
class ScheduledTask {}
