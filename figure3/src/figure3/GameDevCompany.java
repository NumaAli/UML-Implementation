package figure3;

import java.util.List;
import java.util.Arrays;

public class GameDevCompany extends Company {
    @Override
    protected List<Employee> getEmployees() {
        return Arrays.asList(new Designer(), new Programmer(), new Tester());
    }
}

