package figure3;

public class Fig3Main {
    public static void main(String[] args) {
        Company c1 = new GameDevCompany();
        Company c2 = new OutsourcingCompany();

        c1.createSoftware();
        c2.createSoftware();
    }
}
