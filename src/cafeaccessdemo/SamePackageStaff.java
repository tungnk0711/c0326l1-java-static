package cafeaccessdemo;

public class SamePackageStaff {
    public void demo() {
        Cafe cafe = new Cafe();

        System.out.println("--- Nhan vien trong cung package ---");

        // Truy cap duoc: public
        System.out.println(cafe.cafeName);
        cafe.showPublicInfo();

        // Truy cap duoc: protected (cung package)
        System.out.println(cafe.numberOfTables);
        cafe.showProtectedTables();

        // Truy cap duoc: default (cung package)
        System.out.println(cafe.address);
        cafe.showDefaultAddress();

        // Khong truy cap duoc: private
        // System.out.println(cafe.dailyRevenue);
        // cafe.showPrivateRevenue();
    }
}
