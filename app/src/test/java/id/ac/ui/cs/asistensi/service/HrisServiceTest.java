package id.ac.ui.cs.asistensi.service;

import id.ac.ui.cs.asistensi.repository.memory.DivisionRepository;
import id.ac.ui.cs.asistensi.repository.memory.EmployeeRepository;
import org.junit.Ignore;
import org.junit.Test;

public class HrisServiceTest {
    private final EmployeeRepository employees = new EmployeeRepository();
    private final DivisionRepository divisions = new DivisionRepository();
    private final IHrisService service = new HrisService(employees, divisions);

    // Add a division and its first employee. Both should receive ID 1.
    @Ignore @Test
    public void divisionAndEmployeeIdsStartAtOneIndependently() {}

    // Try blank names for both entities and verify that neither request stores a record.
    @Ignore @Test
    public void registrationRejectsBlankNames() {}

    // Use IDs 1, 2 and 3 and check each employee's subclass and position enum.
    @Ignore @Test
    public void addEmployeeMapsPositionIdsToEmployeeSubclasses() {}

    // Try an unknown division with a valid position and verify that no employee is added.
    @Ignore @Test
    public void addEmployeeRejectsUnknownDivision() {}

    // Use a registered division and an invalid position ID. Expect a validation error.
    @Ignore @Test
    public void addEmployeeRejectsUnknownPosition() {}

    // Add three staff members to one division and verify that all three remain registered.
    @Ignore @Test
    public void addEmployeeAllowsMultipleStaffInOneDivision() {}

    // Fill both manager places and verify that a third request leaves the count at two.
    @Ignore @Test
    public void addEmployeeRejectsThirdManagerInSameDivision() {}

    // Fill one division's manager places and add a manager to another division.
    @Ignore @Test
    public void managerLimitAppliesPerDivision() {}

    // Register one head and verify that a second request leaves the original head in place.
    @Ignore @Test
    public void addEmployeeRejectsSecondHeadInSameDivision() {}

    // Remove one of two managers and register a replacement with a new ID.
    @Ignore @Test
    public void removeEmployeeFreesManagerSlotWithoutReusingId() {}

    // Remove an unknown ID and expect an IllegalArgumentException with a readable message.
    @Ignore @Test
    public void removeEmployeeRejectsUnknownId() {}

    // Remove one employee and verify the IDs, names, divisions and positions of those left.
    @Ignore @Test
    public void listEmployeesReturnsOnlyCurrentEmployeesWithDetails() {}

    // Submit ATTEND without a reason for staff, a manager and a head. Check each history.
    @Ignore @Test
    public void allEmployeeTypesCanAttendWithoutAReason() {}

    // Try null, empty and whitespace-only absence reasons. No attempt should add a day.
    @Ignore @Test
    public void reportAttendanceRejectsMissingOrBlankAbsenceReason() {}

    // Record an absence followed by attendance. Verify both statuses and reasons in order.
    @Ignore @Test
    public void listAttendancePreservesDailyReportsInOrder() {}

    // Report attendance for one employee and verify that another employee's history is empty.
    @Ignore @Test
    public void listAttendanceKeepsEmployeeHistoriesSeparate() {}

    // Request attendance for an unknown ID and expect an IllegalArgumentException.
    @Ignore @Test
    public void listAttendanceRejectsUnknownEmployee() {}

    // Submit 120 minutes for a registered staff member and verify that the report succeeds.
    @Ignore @Test
    public void reportOvertimeAcceptsPositiveMinutesForStaff() {}

    // Submit zero and negative minutes for staff. Expect validation errors for both.
    @Ignore @Test
    public void reportOvertimeRejectsNonPositiveMinutes() {}

    // Submit positive minutes for a manager and a head. Expect IllegalArgumentException for each.
    @Ignore @Test
    public void reportOvertimeRejectsManagersAndHeads() {}
}
