package id.ac.ui.cs.asistensi.repository.memory;

import org.junit.Ignore;
import org.junit.Test;

public class EmployeeRepositoryTest {
    private final EmployeeRepository employees = new EmployeeRepository();

    // Add two new employees and verify that their IDs are 1 and 2.
    @Ignore @Test
    public void addAssignsSequentialEmployeeIds() {}

    // Add two employees and verify that looking up the second ID returns the second employee.
    @Ignore @Test
    public void findByIdReturnsMatchingEmployee() {}

    // Look up an ID that has never been assigned and expect null.
    @Ignore @Test
    public void findByIdReturnsNullForUnknownEmployee() {}

    // Remove one employee and verify that findAll still contains every other employee.
    @Ignore @Test
    public void removeDeletesOnlyTheSelectedEmployee() {}

    // Remove the employee with the highest ID and verify that the next ID is higher.
    @Ignore @Test
    public void addDoesNotReuseDeletedEmployeeIds() {}

    // Remove an unknown ID and verify that the registered employees remain unchanged.
    @Ignore @Test
    public void removeUnknownIdLeavesEmployeesUnchanged() {}
}
