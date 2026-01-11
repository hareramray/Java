/**
 * REFLECTION API - Runtime Class Inspection and Dynamic Invocation
 * @author Hareram Ray
 */
import java.lang.reflect.*;
import java.util.*;

public class ReflectionAPI {

    public static void main(String[] args) throws Exception {
        
        // ==================== GETTING CLASS OBJECT ====================
        System.out.println("=== GETTING CLASS OBJECT ===");
        
        // Method 1: .class
        Class<String> strClass1 = String.class;
        
        // Method 2: getClass()
        String str = "Hello";
        Class<?> strClass2 = str.getClass();
        
        // Method 3: Class.forName()
        Class<?> strClass3 = Class.forName("java.lang.String");
        
        System.out.println("Same class: " + (strClass1 == strClass2 && strClass2 == strClass3));
        
        // ==================== CLASS INFORMATION ====================
        System.out.println("\n=== CLASS INFORMATION ===");
        
        Class<?> clazz = SampleClass.class;
        
        System.out.println("Name: " + clazz.getName());
        System.out.println("Simple Name: " + clazz.getSimpleName());
        System.out.println("Package: " + clazz.getPackage());
        System.out.println("Superclass: " + clazz.getSuperclass().getSimpleName());
        System.out.println("Interfaces: " + Arrays.toString(clazz.getInterfaces()));
        System.out.println("Is Interface: " + clazz.isInterface());
        System.out.println("Is Array: " + clazz.isArray());
        System.out.println("Modifiers: " + Modifier.toString(clazz.getModifiers()));
        
        // ==================== INSPECTING FIELDS ====================
        System.out.println("\n=== INSPECTING FIELDS ===");
        
        Field[] fields = clazz.getDeclaredFields();
        for (Field field : fields) {
            System.out.printf("  %s %s %s%n",
                Modifier.toString(field.getModifiers()),
                field.getType().getSimpleName(),
                field.getName());
        }
        
        // ==================== INSPECTING METHODS ====================
        System.out.println("\n=== INSPECTING METHODS ===");
        
        Method[] methods = clazz.getDeclaredMethods();
        for (Method method : methods) {
            System.out.printf("  %s %s %s(%s)%n",
                Modifier.toString(method.getModifiers()),
                method.getReturnType().getSimpleName(),
                method.getName(),
                Arrays.stream(method.getParameterTypes())
                    .map(Class::getSimpleName)
                    .reduce((a, b) -> a + ", " + b)
                    .orElse(""));
        }
        
        // ==================== INSPECTING CONSTRUCTORS ====================
        System.out.println("\n=== INSPECTING CONSTRUCTORS ===");
        
        Constructor<?>[] constructors = clazz.getDeclaredConstructors();
        for (Constructor<?> constructor : constructors) {
            System.out.printf("  %s(%s)%n",
                constructor.getName(),
                Arrays.stream(constructor.getParameterTypes())
                    .map(Class::getSimpleName)
                    .reduce((a, b) -> a + ", " + b)
                    .orElse(""));
        }
        
        // ==================== CREATING INSTANCES ====================
        System.out.println("\n=== CREATING INSTANCES ===");
        
        // Using default constructor
        Object obj1 = clazz.getDeclaredConstructor().newInstance();
        System.out.println("Default constructor: " + obj1);
        
        // Using parameterized constructor
        Constructor<?> paramCtor = clazz.getDeclaredConstructor(String.class, int.class);
        Object obj2 = paramCtor.newInstance("Alice", 25);
        System.out.println("Param constructor: " + obj2);
        
        // ==================== ACCESSING FIELDS ====================
        System.out.println("\n=== ACCESSING FIELDS ===");
        
        SampleClass sample = new SampleClass("Bob", 30);
        
        // Access private field
        Field nameField = clazz.getDeclaredField("name");
        nameField.setAccessible(true);  // Bypass private
        System.out.println("Private name: " + nameField.get(sample));
        
        // Modify private field
        nameField.set(sample, "Charlie");
        System.out.println("Modified name: " + sample);
        
        // Access static field
        Field countField = clazz.getDeclaredField("instanceCount");
        countField.setAccessible(true);
        System.out.println("Static field: " + countField.get(null));
        
        // ==================== INVOKING METHODS ====================
        System.out.println("\n=== INVOKING METHODS ===");
        
        // Public method
        Method greetMethod = clazz.getMethod("greet");
        greetMethod.invoke(sample);
        
        // Private method
        Method secretMethod = clazz.getDeclaredMethod("secretMethod", String.class);
        secretMethod.setAccessible(true);
        String result = (String) secretMethod.invoke(sample, "World");
        System.out.println("Private method returned: " + result);
        
        // Static method
        Method staticMethod = clazz.getMethod("getInstanceCount");
        int count = (int) staticMethod.invoke(null);
        System.out.println("Static method returned: " + count);
        
        // ==================== ANNOTATIONS ====================
        System.out.println("\n=== ANNOTATIONS ===");
        
        if (clazz.isAnnotationPresent(CustomAnnotation.class)) {
            CustomAnnotation anno = clazz.getAnnotation(CustomAnnotation.class);
            System.out.println("Class annotation: value=" + anno.value() + 
                ", priority=" + anno.priority());
        }
        
        for (Method m : clazz.getDeclaredMethods()) {
            if (m.isAnnotationPresent(CustomAnnotation.class)) {
                CustomAnnotation anno = m.getAnnotation(CustomAnnotation.class);
                System.out.println("Method " + m.getName() + " annotation: " + anno.value());
            }
        }
        
        // ==================== GENERICS ====================
        System.out.println("\n=== GENERIC TYPE INFO ===");
        
        Field listField = clazz.getDeclaredField("items");
        Type genericType = listField.getGenericType();
        if (genericType instanceof ParameterizedType pt) {
            System.out.println("Generic type: " + pt.getActualTypeArguments()[0]);
        }
        
        // ==================== PROXY ====================
        System.out.println("\n=== DYNAMIC PROXY ===");
        
        Greeting greeting = (Greeting) Proxy.newProxyInstance(
            Greeting.class.getClassLoader(),
            new Class[]{Greeting.class},
            (proxy, method, args1) -> {
                System.out.println("  Before: " + method.getName());
                String res = "Hello, " + args1[0] + "!";
                System.out.println("  After: " + method.getName());
                return res;
            }
        );
        System.out.println("Proxy result: " + greeting.sayHello("Java"));
        
        System.out.println("\n=== EXERCISES ===");
        System.out.println("1. Create a simple dependency injection container");
        System.out.println("2. Build a JSON serializer using reflection");
        System.out.println("3. Create a method timing proxy");
    }
}

// ==================== SAMPLE CLASSES ====================

@CustomAnnotation(value = "Sample", priority = 1)
class SampleClass {
    private String name;
    private int age;
    private static int instanceCount = 0;
    private List<String> items = new ArrayList<>();
    
    public SampleClass() {
        instanceCount++;
    }
    
    public SampleClass(String name, int age) {
        this.name = name;
        this.age = age;
        instanceCount++;
    }
    
    public void greet() {
        System.out.println("Hello, I'm " + name);
    }
    
    @CustomAnnotation("secret")
    private String secretMethod(String input) {
        return "Secret: " + input;
    }
    
    public static int getInstanceCount() {
        return instanceCount;
    }
    
    @Override
    public String toString() {
        return "SampleClass{name='" + name + "', age=" + age + "}";
    }
}

// Custom annotation
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
@java.lang.annotation.Target({java.lang.annotation.ElementType.TYPE, 
    java.lang.annotation.ElementType.METHOD})
@interface CustomAnnotation {
    String value() default "";
    int priority() default 0;
}

// Interface for proxy demo
interface Greeting {
    String sayHello(String name);
}
