package cafeaccessclient;

import cafeaccessdemo.Cafe;

public class RemoteBranchManager extends Cafe {
    public void demo() {
        System.out.println("--- Quan ly chi nhanh o package khac (lop con) ---");

        // Truy cap duoc: public
        System.out.println(cafeName);

        // Truy cap duoc: protected qua ke thua
        System.out.println(numberOfTables);
        showProtectedTables();

        // Khong truy cap duoc: default (khac package)
        // System.out.println(address);
        // showDefaultAddress();

        // Khong truy cap duoc: private
        // System.out.println(dailyRevenue);
        // showPrivateRevenue();
    }

    public static void main(String[] args) {
        OtherPackageCustomer customer = new OtherPackageCustomer();
        customer.demo();

        System.out.println();

        RemoteBranchManager manager = new RemoteBranchManager();
        manager.demo();
    }
}
