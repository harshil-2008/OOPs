MINIBANK — PART B PROJECT STARTER
Based on the Part B progression in OOP_LAB_2026-27.pdf.

Requirements: JDK 17+.
Compile from the MiniBank folder:
  javac -d out src/model/annotation/Id.java src/model/*.java src/service/*.java src/util/*.java src/MiniBank.java
Run:
  java -cp out MiniBank

The project includes a working console flow for opening savings accounts, deposits,
withdrawals, transfers, listing accounts and saving/loading account state.

This is a consolidated, runnable learning implementation, not a literal separate
commit for every practical milestone. It does not include the JUnit 5 test suite,
all annotation exercises, full custom checked-exception hierarchy, thread-pool
batch processor, or final runnable-JAR manifest from the PDF. Those are listed
as extension tasks below and should be completed for the capstone:
- add @Positive and @MaxLength plus reflection-based validation;
- add checked BankException subclasses;
- add TransactionProcessor and safe concurrent batch operations;
- add a generic Repository<T> that reads @Id by reflection;
- add JUnit 5 tests and a runnable JAR manifest.
