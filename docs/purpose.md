# Purpose of the HRIS assignment

Build a Java command-line application that lets an HR team register employees,
manage division staffing, and record attendance and overtime. All data lives
in memory and disappears when the application exits.

The assignment asks you to decide where each responsibility belongs:

- **Entities:** Share attendance behavior through `Employee`. Use `AttendanceStatus`
  for the two possible states. Give only `Staff` the `IOvertimeEligible` capability.
- **Repositories:** Store and retrieve objects. Assign permanent employee and
  division IDs independently.
- **Service:** Map position IDs to employee subclasses. Enforce staffing limits and report rules using the repositories
  passed to the constructor. For example, removing a manager must free a place
  in that division while keeping the old employee ID retired.
- **CLI:** Collect input, call the service, and show results or readable errors.
  The provided menu handles this part.

The starter contains intentional bugs. Keep the contracts
in [the assignment](../README.md) intact as you fix them. Compare
your program with the [example session](input-output.md) and use the
[unit test exercises](unit-tests.md) to check individual rules.
