package id.ac.ui.cs.asistensi;

import id.ac.ui.cs.asistensi.behavior.IOvertimeEligible;
import id.ac.ui.cs.asistensi.entity.*;
import org.junit.Test;
import static org.junit.Assert.*;

public class AppTest {
    @Test public void divisionIdCanOnlyBeAssignedOnce() {
        Division division = new Division("Engineering");
        assertEquals(0, division.getId());
        division.assignId(1);
        assertThrows(IllegalStateException.class, () -> division.assignId(2));
        assertEquals(1, division.getId());
    }

    @Test public void onlyStaffHaveOvertimeCapability() {
        Division division = new Division("Engineering");
        Employee staff = new Staff("A", division);
        Employee manager = new Manager("B", division);
        Employee head = new Head("C", division);
        assertTrue(staff instanceof IOvertimeEligible);
        assertFalse(manager instanceof IOvertimeEligible);
        assertFalse(head instanceof IOvertimeEligible);
    }
}
