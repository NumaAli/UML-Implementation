package figure2;

public class Fig2Main {
    public static void main(String[] args) {
        Transport t1 = new Transport(new CombustionEngine(), new Human());
        t1.deliver("Springfield", "books");

        Transport t2 = new Transport(new ElectricEngine(), new Robot());
        t2.deliver("Shelbyville", "electronics");
    }
}

