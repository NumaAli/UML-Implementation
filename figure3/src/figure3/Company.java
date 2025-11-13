package figure3;

import java.util.List;

public abstract class Company {
    public void createSoftware() {
        System.out.println("Company: starting software creation - independent of concrete employees");
        for (Employee e : getEmployees()) {
            e.doWork();
        }
        System.out.println("Company: software created.\n");
    }

    protected abstract List<Employee> getEmployees();
}

