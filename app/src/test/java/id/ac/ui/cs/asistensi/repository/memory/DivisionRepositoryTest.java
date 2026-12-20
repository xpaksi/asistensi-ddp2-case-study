package id.ac.ui.cs.asistensi.repository.memory;

import org.junit.Ignore;
import org.junit.Test;

public class DivisionRepositoryTest {
    private final DivisionRepository divisions = new DivisionRepository();

    // Verify that a new repository returns an empty list.
    @Ignore @Test
    public void findAllStartsEmpty() {}

    // Add two divisions and verify that their IDs are 1 and 2.
    @Ignore @Test
    public void addAssignsSequentialDivisionIds() {}

    // Register two divisions and use the second ID to retrieve its original name.
    @Ignore @Test
    public void findByIdReturnsMatchingDivision() {}

    // Look up an unregistered division ID and expect null.
    @Ignore @Test
    public void findByIdReturnsNullForUnknownDivision() {}

    // Add several divisions and verify that each appears exactly once.
    @Ignore @Test
    public void findAllReturnsEveryRegisteredDivisionOnce() {}
}
