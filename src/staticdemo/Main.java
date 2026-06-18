package staticdemo;

public class Main {

    public static void main(String[] args) {
        Showroom showroom = new Showroom(1, "Ha Noi");
        showroom.displayInfo();

        System.out.println(Showroom.branchName);
        Showroom.welcome(); 
    }

}
