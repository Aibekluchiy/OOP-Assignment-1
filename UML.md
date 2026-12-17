```mermaid
classDiagram
    class Student {
        -String name
        -int bagSize
        +Student(String name, int bagSize)
        +void setBagSize(int size)
        +String getName()
        +int getBagSize()
    }
    class Locker {
        -int number
        -int size
        -Student owner
        +Locker(int number, int size)
        +boolean isFree()
        +void put(Student student)
        +Student take()
        +int getEmptySpace()
        +int getNumber()
        +int getSize()
        +Student getOwner()
    }
    class LockerRoom {
        -Locker[] lockers
        -int count
        +LockerRoom(int capacity)
        +void addLocker(int size)
        +String put(Student student)
        +String take(String name)
        +String where(String name)
        -void validateName(String name)
        -Locker findLocker(String name)
        +String status()
        +String report()
        +String runOwnDay(String barcode)
    }
    class Main {
        +main(String[] args) void
    }
    LockerRoom "1" *-- "0..*" Locker : contains
    Locker --> "0..1" Student : owner
    Main ..> LockerRoom : uses
    Main ..> Student : creates
```
