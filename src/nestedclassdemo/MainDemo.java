package nestedclassdemo;

/**
 * Chương trình chính để chạy tất cả các ví dụ về Nested Class
 */
public class MainDemo {

    public static void main(String[] args) {
        /*
         * System.out.println(
         * "╔════════════════════════════════════════════════════════════╗");
         * System.out.
         * println("║        NESTED CLASS TRONG JAVA - CÁC VÍ DỤ VỀ ĐỘNG VẬT      ║");
         * System.out.println(
         * "╚════════════════════════════════════════════════════════════╝");
         * 
         * // Ví dụ 1: Static Nested Class
         * System.out.println("\n1️⃣  STATIC NESTED CLASS");
         * System.out.println("─────────────────────────────────────────");
         * StaticNestedClassExample.main(new String[]{});
         * 
         * // Ví dụ 2: Inner Class
         * System.out.println("\n\n2️⃣  INNER CLASS (NON-STATIC)");
         * System.out.println("─────────────────────────────────────────");
         * InnerClassExample.main(new String[]{});
         * 
         * // Ví dụ 3: Local Class
         * System.out.println("\n\n3️⃣  LOCAL CLASS");
         * System.out.println("─────────────────────────────────────────");
         * LocalClassExample.main(new String[]{});
         * 
         * // Ví dụ 4: Anonymous Class
         * System.out.println("\n\n4️⃣  ANONYMOUS CLASS");
         * System.out.println("─────────────────────────────────────────");
         * AnonymousClassExample.main(new String[]{});
         * 
         * System.out.println(
         * "\n\n╔════════════════════════════════════════════════════════════╗");
         * System.out.
         * println("║                    ĐÃ HOÀN THÀNH TẤT CẢ VÍ DỤ              ║");
         * System.out.println(
         * "╚════════════════════════════════════════════════════════════╝");
         */

        StaticNestedClassExample.Zoo zoo = new StaticNestedClassExample.Zoo("Sài Gòn Zoo");
        zoo.displayZoo();
    }
}
