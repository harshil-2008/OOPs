# Object-Oriented Programming (OOP) in Java

A structured repository containing Object-Oriented Programming (OOP) lab practicals, exercises, and standalone Java programs.

---

## 📂 Repository Structure

### 🧪 Practicals (`practicals/`)

| Practical | Topics Covered | Key Programs |
| :--- | :--- | :--- |
| **Practical 01** | Classes, Objects, Methods, Basic Control Flow | `MiniBank.java`, `RPSLS.java`, `TollBooth.java`, `VendingMachine.java` |
| **Practical 02** | Constructors, Object State Management, Real-world Modeling | `CinemaShow.java`, `MiniBank.java`, `ParkingLot.java`, `Thermostat.java` |
| **Practical 03** | Arrays, Object Collections, Custom Arithmetic Representation | `DistinctPoints.java`, `DuplicateCardCheck.java`, `Fractions.java`, `MiniBank.java` |
| **Practical 04** | String Operations, Regular Expressions, Validation & Formatting | `ChatFilter.java`, `MiniBank.java`, `PasswordChecker.java`, `TemplateFiller.java` |
| **Practical 05** | Inheritance, Polymorphism, Method Overriding, Hierarchies | `MediaLateFee.java`, `MiniBank.java`, `Payroll.java`, `ShapeAreas.java` |
| **Practical 06** | Abstract Classes, Interfaces, Multiple Interface Implementation | `DiscountEngine.java`, `MiniBank.java`, `NotificationSenders.java`, `RemoteControl.java` |
| **Practical 07** | Custom Annotations, Reflection, Metadata-driven Processing | `ColumnMapperDemo.java`, `FormValidatorDemo.java`, `MiniBank.java`, `MiniTestRunner.java` |

#### Part A Practicals (`practicals/Java_Practicals_PartA/`)

| Practical | Topics Covered | Key Programs |
| :--- | :--- | :--- |
| **Practical 03** | Classes, Objects, Arrays, Custom Arithmetic | `Card.java`, `CardDriver.java`, `Driver.java`, `Fraction.java`, `FractionDriver.java`, `Point.java` |
| **Practical 04** | Strings, Validation, Log Filtering, Templates | `ChatFilter.java`, `PasswordChecker.java`, `PasswordDriver.java`, `TemplateFiller.java` |
| **Practical 05** | Inheritance, Polymorphism, Method Overriding | `MediaLateFee.java`, `PayrollDemo.java`, `ShapeDemo.java` |
| **Practical 06** | Interfaces, Strategy/Abstraction Patterns | `DiscountEngine.java`, `NotificationDemo.java`, `RemoteControl.java` |
| **Practical 07** | Custom Annotations & Reflection Utilities | `ColumnMapper.java`, `FormValidator.java`, `MiniTestRunner.java` |
| **Practical 08** | Exception Handling, Custom Exceptions, `AutoCloseable` | `AutoCloseDemo.java`, `GuardedCalculator.java`, `StockIssue.java` |
| **Practical 09** | Multithreading, Race Conditions, Synchronization | `CounterRace.java`, `ParallelSum.java`, `SeatBooking.java` |
| **Practical 10** | Deadlock, Producer-Consumer, `ExecutorService` Thread Pools | `DeadlockDemo.java`, `ProducerConsumer.java`, `ThreadPoolRunner.java` |
| **Practical 11** | File I/O, NIO.2 (`Path`/`Files`), Serialization | `FolderReport.java`, `LogAnalyzer.java`, `SaveLoadDemo.java` |
| **Practical 12** | Collections Framework (`List`, `Set`, `Map`, Sorting) | `Leaderboard.java`, `UniqueVisitors.java`, `WordFrequency.java` |
| **Practical 13** | Generics, Bounded Type Parameters, Generic Stack | `BoundedStats.java`, `GenericContainers.java`, `GenericStackDemo.java` |
| **Practical 14** | Layered Architecture, Packages & JAR Packaging | `TinyLayeredApp.java`, `PackageJarGuide.txt` |

#### Part B Project (`practicals/MiniBank_PartB/`)

A consolidated, layered console banking application (`MiniBank`) organized across `model`, `model.annotation`, `service`, and `util` packages (requires JDK 17+).

---

### 💻 Standalone Programs (Root)

Additional standalone examples demonstrating specific OOP paradigms and problem simulations:

- **`BankCustomerDemo.java`**: Banking system customer handling with branches and accounts.
- **`cinemaShow.java`**: Cinema seat reservation and ticket booking simulation.
- **`ParkingLot.java`**: Slot allocation, vehicle tracking, and fee calculation.
- **`RPSLS.java`**: Rock-Paper-Scissors-Lizard-Spock game logic using enums and methods.
- **`SmartLibrary.java`**: Library resource management (Books, Magazines, DVDs) with polymorphism.
- **`Thermostat.java`**: State-based temperature regulation and mode switching.
- **`TollBooth.java`**: Vehicle toll collection and transaction tallying.
- **`VendingMachine.java`**: State-driven item dispensing and change computation.
- **`class.java` / `hello.java`**: Fundamental Java syntax and basic OOP constructs.

---

## 🚀 How to Compile and Run

Make sure you have the Java Development Kit (JDK 17 or higher recommended for Part A & Part B; JDK 8+ for basic programs) installed.

### 1. Running a Practical Program
```bash
# Navigate to the specific practical folder
cd practicals/practical01

# Compile
javac TollBooth.java

# Run
java TollBooth
```

### 2. Running a Part A Practical Program
```bash
# Navigate to the Part A practical folder
cd practicals/Java_Practicals_PartA/Practical03

# Compile all classes in the folder together
javac *.java

# Run the driver class
java Driver
```

### 3. Running MiniBank (Part B)
```bash
# From practicals/MiniBank_PartB
cd practicals/MiniBank_PartB

# Compile
javac -d out src/model/annotation/Id.java src/model/*.java src/service/*.java src/util/*.java src/MiniBank.java

# Run
java -cp out MiniBank
```

### 4. Running a Root Program
```bash
# From the repository root
javac SmartLibrary.java
java SmartLibrary
```

---

## 👤 Author
- **Harshil Prajapati**
- GitHub: [@harshil-2008](https://github.com/harshil-2008)
