package cafeaccessdemo;

public class CafeBranchManager extends Cafe {
    public void demoProtectedFromSubclass() {
        System.out.println("--- Quan ly chi nhanh (lop con cung package) ---");

        // Truy cap duoc: public
        System.out.println(cafeName);

        // Truy cap duoc: protected qua ke thua
        System.out.println(numberOfTables);
        showProtectedTables();

        showPublicInfo();

        // Truy cap duoc: default vi cung package
        System.out.println(address);
        showDefaultAddress();

        // Khong truy cap duoc: private
        // System.out.println(dailyRevenue);
        // showPrivateRevenue();
    }
}
