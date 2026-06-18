package nestedclassdemo;

/**
 * Ví dụ: Local Class (Lớp địa phương)
 * - Được khai báo bên trong một method
 * - Chỉ có thể sử dụng trong method đó
 * - Có thể truy cập các biến local final hoặc effectively final
 */
public class LocalClassExample {
    
    public void createAnimalInfo() {
        String zooName = "Bình Phước Safari";
        
        // Khai báo Local Class bên trong method
        class Animal {
            String name;
            String type;
            int age;
            
            public Animal(String name, String type, int age) {
                this.name = name;
                this.type = type;
                this.age = age;
            }
            
            public void show() {
                System.out.println("Vườn thú: " + zooName);
                System.out.println("Tên: " + name + " | Loại: " + type + " | Tuổi: " + age);
            }
        }
        
        // Sử dụng Local Class trong method
        Animal elephant = new Animal("Voi", "Thú ăn cỏ", 15);
        elephant.show();
        
        System.out.println();
        
        Animal monkey = new Animal("Khỉ", "Linh trưởng", 5);
        monkey.show();
    }
    
    public static void main(String[] args) {
        System.out.println("=== Local Class Demo ===");
        
        LocalClassExample demo = new LocalClassExample();
        demo.createAnimalInfo();
    }
}
