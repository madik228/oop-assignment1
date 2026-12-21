```mermaid
classDiagram
    class Student {
        -name : String
        -bagSize : int
        +Student(name : String, bagSize : int)
        +setBagSize(size : int) void
        +getName() String
        +getBagSize() int
    }
    class Locker {
        -number : int
        -size : int
        -owner : Student
        +Locker(number : int, size : int)
        +isFree() boolean
        +fits(student : Student) boolean
        +put(student : Student) void
        +take() Student
        +getEmptySpace() int
        +getNumber() int
        +getSize() int
        +getOwner() Student
        +getStatusLine() String
        +getReportLine() String
    }
    class LockerRoom {
        -lockers : Locker[]
        -count : int
        +LockerRoom(capacity : int)
        +addLocker(size : int) Locker
        +put(student : Student) Locker
        +take(name : String) Locker
        +where(name : String) Locker
        -findByName(name : String) Locker
        +getCount() int
        +getCapacity() int
        +getOccupiedCount() int
        +getFreeVolume() int
        +getOccupiedVolume() int
        +getBagVolume() int
        +getEmptyVolume() int
        +getStatus() String
        +getReport() String
    }
    class Main {
        +main(args : String[]) void
        +createRoom(countLine : String, sizesLine : String) LockerRoom
        +execute(room : LockerRoom, line : String) String
        -parseNumber(text : String, what : String) int
    }
    class Tests {
        +main(args : String[]) void
    }
    LockerRoom "1" o-- "0..*" Locker : holds
    Locker "1" --> "0..1" Student : owner
    Main ..> LockerRoom : uses
    Main ..> Student : creates
    Tests ..> Main : tests
```
