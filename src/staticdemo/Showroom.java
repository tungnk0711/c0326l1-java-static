package staticdemo;

public class Showroom {

    private int id;
    private String name;
    public static String branchName = "HONDA";

    public Showroom(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void displayInfo() {
        System.out.println("Showroom ID: " + id);
        System.out.println("Showroom Name: " + name);
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public static void welcome() {
        System.out.println("Welcome to " + branchName + " Showroom!");
    }
}
