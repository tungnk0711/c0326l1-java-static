package nestedclassdemo;

/**
 * Ví dụ: Inner Class (Lớp bên trong - Non-Static)
 * - Inner Class cần instance của outer class để tạo
 * - Có thể truy cập tất cả các thành phần của outer class (kể cả private)
 */
public class InnerClassExample {
    
    private String zooName = "Thảo Cầm Viên";
    
    class Animal {
        String name;
        String sound;
        
        public Animal(String name, String sound) {
            this.name = name;
            this.sound = sound;
        }
        
        public void displayInfo() {
            System.out.println("Vườn thú: " + zooName);
            System.out.println("Động vật: " + name);
            System.out.println("Tiếng kêu: " + sound);
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Inner Class Demo ===");
        
        // Tạo instance của outer class trước
        InnerClassExample zoo = new InnerClassExample();
        
        // Sau đó tạo instance của inner class
        Animal dog = zoo.new Animal("Chó", "Gâu gâu");
        dog.displayInfo();
        
        System.out.println();
        
        Animal cat = zoo.new Animal("Mèo", "Meo meo");
        cat.displayInfo();
    }
}
