package figure2;

public class Robot implements Driver {
    @Override
    public void navigate(String destination) {
        System.out.println("Robot driving to " + destination + " using sensors.");
    }
}

