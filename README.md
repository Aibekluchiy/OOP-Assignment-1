# Assignment 1 — Classes and Objects (Java)

**Course:** Object-Oriented Programming  
**Instructor:** Alexey Fedenko  
**Barcode:** 261348  
**JDK:** 21  
**Dependencies:** None (Java standard library only)

## Files
- `Student.java` — student name and bag size.
- `Locker.java` — one locker, its owner, and its available space.
- `LockerRoom.java` — array-based locker management, allocation, lookup, status, report, and Task 4 scenario.
- `Main.java` — console input, command dispatch, and output.

## Run in IntelliJ IDEA
1. Create/open a Java project using JDK 21.
2. Put all four `.java` files in `src` (default package).
3. Run `Main`.

Or compile from the project directory:
```bash
javac Student.java Locker.java LockerRoom.java Main.java
java Main
```


The program starts with six lockers: 10, 20, 20, 30, 50, and 80 liters.

## Task 4
The `task4` command runs the independent scenario for barcode `261348`.

## Validation
All fields are private. Invalid sizes, duplicate occupancy, missing students, malformed commands, and non-integer sizes are reported with an `Error:` message. The program continues after invalid commands.
