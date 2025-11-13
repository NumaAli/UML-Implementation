package figure3;

import java.util.List;
import java.util.Arrays;

public class OutsourcingCompany extends Company {
    @Override
    protected List<Employee> getEmployees() {
        return Arrays.asList(new Programmer(), new Tester());
    }
}

