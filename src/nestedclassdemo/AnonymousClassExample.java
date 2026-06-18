package nestedclassdemo;

/**
 * Ví dụ: Anonymous Class (Lớp vô danh)
 * - Một trường hợp đặc biệt của local class
 * - Không có tên, được khai báo và khởi tạo cùng lúc
 * - Thường dùng với interface hoặc abstract class
 */
public class AnonymousClassExample {
    
    // Interface định nghĩa hành động của động vật
    interface AnimalAction {
        void performAction();
    }
    
    public static void main(String[] args) {
        System.out.println("=== Anonymous Class Demo ===");
        
        // Tạo anonymous class từ interface
        AnimalAction dog = new AnimalAction() {
            @Override
            public void performAction() {
                System.out.println("🐕 Chó: Gâu gâu và chạy theo cánh bướm");
            }
        };
        dog.performAction();
        
        System.out.println();
        
        AnimalAction bird = new AnimalAction() {
            @Override
            public void performAction() {
                System.out.println("🐦 Chim: Hót và bay lên trời");
            }
        };
        bird.performAction();
        
        System.out.println();
        
        AnimalAction fish = new AnimalAction() {
            @Override
            public void performAction() {
                System.out.println("🐠 Cá: Bơi lội trong nước");
            }
        };
        fish.performAction();
    }
}
