package cafeaccessclient;

import cafeaccessdemo.Cafe;

public class OtherPackageCustomer {
    public void demo() {
        Cafe cafe = new Cafe();

        System.out.println("--- Khach hang o package khac ---");

        // Truy cap duoc: public
        System.out.println(cafe.cafeName);
        cafe.showPublicInfo();

        // Khong truy cap duoc: protected (khong phai lop con)
        // System.out.println(cafe.numberOfTables);
        // cafe.showProtectedTables();

        // Khong truy cap duoc: default (khac package)
        // System.out.println(cafe.address);
        // cafe.showDefaultAddress();

        // Khong truy cap duoc: private
        // System.out.println(cafe.dailyRevenue);
        // cafe.showPrivateRevenue();
    }
}
