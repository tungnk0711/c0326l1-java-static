package nestedclassdemo;

/**
 * Ví dụ: Static Nested Class (Lớp lồng tĩnh)
 * - Static Nested Class không cần instance của outer class
 * - Có thể truy cập các thành phần static của outer class
 */
public class StaticNestedClassExample {
    
    static class Zoo {
        String name;
        
        public Zoo(String name) {
            this.name = name;
        }
        
        public void displayZoo() {
            System.out.println("Zoo: " + name);
        }
    }
    
    static class Animal {
        String animalName;
        String type;
        
        public Animal(String animalName, String type) {
            this.animalName = animalName;
            this.type = type;
        }
        
        public void display() {
            System.out.println("Animal: " + animalName + " - Type: " + type);
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Static Nested Class Demo ===");
        
        // Tạo instance của Static Nested Class mà không cần instance của outer class
        Zoo zoo = new Zoo("Sài Gòn Zoo");
        zoo.displayZoo();
        
        Animal animal = new Animal("Sư tử", "Thú ăn thịt");
        animal.display();
    }
}
