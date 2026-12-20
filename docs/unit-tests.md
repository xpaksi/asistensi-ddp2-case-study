# Unit test exercises

The JUnit 4 exercises are in [EmployeeRepositoryTest](../app/src/test/java/id/ac/ui/cs/asistensi/repository/memory/EmployeeRepositoryTest.java),
[DivisionRepositoryTest](../app/src/test/java/id/ac/ui/cs/asistensi/repository/memory/DivisionRepositoryTest.java)
and [HrisServiceTest](../app/src/test/java/id/ac/ui/cs/asistensi/service/HrisServiceTest.java).
Read the comment above a method, write its test body, remove that method's
`@Ignore`, and run `./gradlew test`. Keep unfinished methods ignored so
they do not count as passing tests.

Start each test with fresh repositories. For service tests, inject them into
`HrisService`. When a request should fail, check both the exception and
whether the previous data stayed intact.

## IDs and positions

Create two divisions and one employee. Verify that the divisions receive IDs
1 and 2 and the employee receives ID 1 independently.

```java
@Test public void divisionAndEmployeeIdsStartAtOneIndependently() {}
```

Register employees with position IDs 1, 2, and 3. Verify that the service
creates `Staff`, `Manager`, and `Head` respectively and that `getPositionName()`
returns the corresponding display name.

```java
@Test public void addEmployeeMapsPositionIdsToEmployeeSubclasses() {}
```

## Registration and removal

Add three staff members to one division. Verify that all three are registered
as `Staff` and have different IDs.

```java
@Test public void addEmployeeAllowsMultipleStaffInOneDivision() {}
```

Add two managers to one division. Reject a third and verify that the division
still has exactly two managers.

```java
@Test public void addEmployeeRejectsThirdManagerInSameDivision() {}
```

Fill both manager places in one division, then add a manager to a second
division. Verify that the new manager belongs to the second division.

```java
@Test public void managerLimitAppliesPerDivision() {}
```

Register a head and attempt to add another to the same division. Verify that
only the original `Head` remains.

```java
@Test public void addEmployeeRejectsSecondHeadInSameDivision() {}
```

Try a missing division with a valid position, then a missing position with
a valid division. Neither request should create an employee.

```java
@Test public void addEmployeeRejectsUnknownDivisionOrPosition() {}
```

Add two managers, remove the one with the higher ID, and add a replacement.
Verify that the replacement receives a higher ID than the removed manager.

```java
@Test public void removeEmployeeFreesManagerSlotWithoutReusingId() {}
```

Try to remove an unknown ID. Verify that the service reports an error and
keeps every registered employee.

```java
@Test public void removeEmployeeRejectsUnknownId() {}
```

Register employees in two divisions and remove one. Check that the list
contains exactly the remaining employees with their IDs, names, divisions,
and positions.

```java
@Test public void listEmployeesReturnsOnlyCurrentEmployeesWithDetails() {}
```

## Attendance

Submit `ATTEND` with a null reason for a staff member, a manager, and a head.
Verify that all three reports are stored.

```java
@Test public void allEmployeeTypesCanAttendWithoutAReason() {}
```

Try `NOT_ATTEND` with null, empty, and whitespace-only reasons. Verify that
each request is rejected.

```java
@Test public void reportAttendanceRejectsMissingOrBlankAbsenceReason() {}
```

Record `NOT_ATTEND` with a reason and then `ATTEND` without one. Verify
that Day 1 retains its reason and Day 2 displays `-`.

```java
@Test public void printAttendanceShowsEachDayWithItsOwnStatusAndReason() {}
```

## Overtime

Submit 120 minutes for a staff member and verify the stored value. Submit
30 minutes next and verify that the latest value is 30, rather than 150.

```java
@Test public void latestStaffOvertimeReplacesPreviousMinutes() {}
```

Submit zero and negative minutes for a staff member. Verify that both
requests fail and leave the previous report unchanged.

```java
@Test public void reportOvertimeRejectsNonPositiveMinutes() {}
```

Submit 120 minutes for a manager and a head. Verify that the service rejects
both requests even though the duration is valid.

```java
@Test public void reportOvertimeRejectsManagersAndHeads() {}
```
