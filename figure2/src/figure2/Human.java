package figure2;

public class Human implements Driver {
    @Override
    public void navigate(String destination) {
        System.out.println("Human driver: following map to " + destination + ".");
    }
}

