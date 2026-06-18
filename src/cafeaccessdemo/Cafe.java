package cafeaccessdemo;

public class Cafe {
    public String cafeName = "CodeGym Coffee";
    private double dailyRevenue = 2500000;
    protected int numberOfTables = 12;
    String address = "12 Nguyen Van Linh"; // default

    public void showPublicInfo() {
        System.out.println("[public] Ten quan: " + cafeName);
    }

    private void showPrivateRevenue() {
        System.out.println("[private] Doanh thu ngay: " + dailyRevenue);
    }

    protected void showProtectedTables() {
        System.out.println("[protected] So ban: " + numberOfTables);
    }

    void showDefaultAddress() {
        System.out.println("[default] Dia chi: " + address);
    }

    public void demoInsideSameClass() {
        System.out.println("--- Truy cap ben trong cung lop Cafe ---");
        showPublicInfo();
        showPrivateRevenue();
        showProtectedTables();
        showDefaultAddress();
    }
}
