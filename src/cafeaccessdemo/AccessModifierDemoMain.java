package cafeaccessdemo;

public class AccessModifierDemoMain {
    public static void main(String[] args) {
        Cafe cafe = new Cafe();
        cafe.demoInsideSameClass();

        System.out.println();

        SamePackageStaff staff = new SamePackageStaff();
        staff.demo();

        System.out.println();

        CafeBranchManager manager = new CafeBranchManager();
        manager.demoProtectedFromSubclass();

        System.out.println();
        System.out.println("Xem them package cafeaccessclient de thay truy cap khac package.");
    }
}
