# Java Interview Preparation Workspace

This repository is now organized into four clear study tracks so your Java preparation, system design preparation, design patterns practice, and SOLID principle revision are separated cleanly.

## Top-Level Structure

- `Complete-Java/`
  Core Java and advanced Java fundamentals.
- `System-Design/`
  Fresher-friendly low-level design problems with runnable Java examples.
- `Design-Patterns/`
  High-value creational, structural, and behavioral patterns for interviews.
- `SOLID-Principles/`
  One focused demo for each SOLID principle.

## Folder Details

### `Complete-Java/src`

This section contains your Java core and advanced study material:

- `Annotations`
- `Basic`
- `CollectionFramework`
- `ComparableComparator`
- `DateTime`
- `Enums`
- `ExceptionHanling`
- `FileHandling`
- `Functional_Programming`
- `Generics`
- `LooseCoupling`
- `Multithreading`
- `OOP`
- `Optionals`
- `Streams`
- `TightCoupling`
- `WrapperClass`

### `System-Design/src/SystemDesign`

This section contains 15 fresher-level low-level design problems:

1. `ParkingLot`
2. `LibraryManagement`
3. `VendingMachine`
4. `ATM`
5. `ElevatorSystem`
6. `BookMyShow`
7. `Splitwise`
8. `CabBooking`
9. `FoodDelivery`
10. `MeetingScheduler`
11. `LRUCache`
12. `RateLimiter`
13. `URLShortener`
14. `SnakeAndLadder`
15. `TicTacToe`

### `Design-Patterns/src/DesignPatterns`

This section contains the most useful interview-oriented design patterns:

- `Creational/SingletonPatternDemo`
- `Creational/FactoryPatternDemo`
- `Creational/BuilderPatternDemo`
- `Structural/AdapterPatternDemo`
- `Structural/DecoratorPatternDemo`
- `Behavioral/StrategyPatternDemo`
- `Behavioral/ObserverPatternDemo`

### `SOLID-Principles/src/SOLIDPrinciples`

This section contains one focused example for each principle:

- `SRP/SRPDemo`
- `OCP/OCPDemo`
- `LSP/LSPDemo`
- `ISP/ISPDemo`
- `DIP/DIPDemo`

## Recommended Study Order

1. Finish `Complete-Java`
2. Study `SOLID-Principles`
3. Study `Design-Patterns`
4. Move to `System-Design`

That order works well because:

- Java basics make class modeling easier.
- SOLID improves the way you explain design decisions.
- Design patterns give you reusable design vocabulary.
- System design becomes easier when the first three are already familiar.

## Compile Everything

```bash
javac -d out/production/Advanced-Java $(find Complete-Java/src System-Design/src Design-Patterns/src SOLID-Principles/src -name "*.java")
```

## Run Example Entry Points

### Complete Java

```bash
java -cp out/production/Advanced-Java Basic.test1
java -cp out/production/Advanced-Java CollectionFramework.MapDemo
java -cp out/production/Advanced-Java Streams.StreamDemo
java -cp out/production/Advanced-Java OOP.test
```

### System Design

```bash
java -cp out/production/Advanced-Java SystemDesign.SystemDesignRoadmap
java -cp out/production/Advanced-Java SystemDesign.ParkingLot.ParkingLotDemo
java -cp out/production/Advanced-Java SystemDesign.LRUCache.LRUCacheDemo
java -cp out/production/Advanced-Java SystemDesign.RateLimiter.RateLimiterDemo
```

### Design Patterns

```bash
java -cp out/production/Advanced-Java DesignPatterns.DesignPatternsRoadmap
java -cp out/production/Advanced-Java DesignPatterns.Creational.FactoryPatternDemo
java -cp out/production/Advanced-Java DesignPatterns.Behavioral.StrategyPatternDemo
```

### SOLID Principles

```bash
java -cp out/production/Advanced-Java SOLIDPrinciples.SOLIDRoadmap
java -cp out/production/Advanced-Java SOLIDPrinciples.SRP.SRPDemo
java -cp out/production/Advanced-Java SOLIDPrinciples.DIP.DIPDemo
```

## Interview Use

This layout is meant to support interview preparation in a practical way:

- `Complete-Java` helps you answer Java syntax, OOP, collections, exceptions, generics, streams, and multithreading questions.
- `SOLID-Principles` helps you explain design quality and maintainability.
- `Design-Patterns` helps you explain common reusable design approaches.
- `System-Design` helps you practice class modeling, responsibilities, state handling, and extension points.

## Notes

- Every Java example follows the same top comment format with author details and topic explanation.
- Most folders use small runnable demos so you can learn by execution, not just by reading theory.
- The system design section is intentionally in-memory and interview-oriented, which keeps the examples readable for learning.
