# Example HRIS session

This is expected behavior after completing the starter. Text after a prompt's
colon is user input. The main menu appears after every operation; repeated
menus are omitted here. Error wording is illustrative.

## Register a division and two employees

```text
=== HRIS Application ===
1. Add
2. Remove Employee
3. List Employees
4. Attendance Report
5. Overtime Report
6. Print Attendance
0. Exit
Choice: 1
1. Add Division
2. Add Employee
Choice: 1
Division name: Engineering
Division ID: 1
Done.

Choice: 1
1. Add Division
2. Add Employee
Choice: 2
Employee name: Ayu
Division ID: 1
Position ID (1 Staff, 2 Manager, 3 Head of Division): 1
Employee ID: 1
Done.

Choice: 1
1. Add Division
2. Add Employee
Choice: 2
Employee name: Budi
Division ID: 1
Position ID (1 Staff, 2 Manager, 3 Head of Division): 2
Employee ID: 2
Done.

Choice: 3
1 | Ayu | Engineering | Staff
2 | Budi | Engineering | Manager
```

## Submit attendance

Pressing Enter with an empty reason triggers an error. Choose `4` again to retry.

```text
Choice: 4
Employee ID: 1
1. Attend
2. Not Attend
Choice: 1
Done.

Choice: 4
Employee ID: 2
1. Attend
2. Not Attend
Choice: 2
Reason:
Error: A reason is required for an absence.

Choice: 4
Employee ID: 2
1. Attend
2. Not Attend
Choice: 2
Reason: Medical appointment
Done.
```

## Add a second day for Ayu and print her history

```text
Choice: 4
Employee ID: 1
1. Attend
2. Not Attend
Choice: 2
Reason: Sick
Done.

Choice: 6
Employee ID: 1
Day 1 | ATTEND | Reason: -
Day 2 | NOT_ATTEND | Reason: Sick
```

## Report overtime, remove an employee, and exit

```text
Choice: 5
Employee ID: 1
Overtime minutes: 120
Done.

Choice: 5
Employee ID: 2
Overtime minutes: 120
Error: Only staff can report overtime.

Choice: 2
Employee ID: 2
Done.

Choice: 2
Employee ID: 2
Error: Employee 2 does not exist.

Choice: 3
1 | Ayu | Engineering | Staff

Choice: abc
Enter a whole number.

Choice: 0
```
