# Core and Advance Java Study Repo

This project is now organized as a small Java learning workspace. Each folder contains short, runnable examples so you can study one concept at a time and then move to a realistic low-level design example.

## Folder Structure

- `src/Basic`
  Simple syntax, lists, maps, loops, and basic data handling.
- `src/CollectionFramework`
  `List`, `ArrayList`, `LinkedList`, `Set`, `Map`, `Queue`, and immutable list examples.
- `src/ComparableComparator`
  Custom sorting with `Comparator`.
- `src/Annotations`
  Built-in annotations such as `@Override` and `@Deprecated`.
- `src/DateTime`
  `LocalDate`, `LocalTime`, and `LocalDateTime` examples.
- `src/Enums`
  Fixed state modeling with Java enums.
- `src/ExceptionHanling`
  Basic exception flow, custom exception design, and a small library example.
- `src/FileHandling`
  File operations using `Path` and `Files`.
- `src/Functional_Programming`
  Functional interface, lambda, predicate, function, and consumer usage.
- `src/Generics`
  Generic classes and type-safe reusable code.
- `src/Multithreading`
  Basic thread creation and coordination with `join`.
- `src/OOP`
  Objects, constructors, encapsulation, inheritance, abstraction, interfaces, and records.
- `src/OOP/temp`
  Extra interface and polymorphism practice.
- `src/TightCoupling`
  Example of hard-coded dependency design.
- `src/LooseCoupling`
  Example of constructor injection and swappable behavior.
- `src/Optionals`
  Safe null handling with `Optional`.
- `src/Streams`
  Declarative collection processing with Stream API.
- `src/WrapperClass`
  Wrapper classes, parsing, autoboxing, and unboxing.
- `src/SystemDesign/ParkingLot`
  A clean low-level design example using classes, enums, collections, and object collaboration.
- `src/SystemDesign`
  A curated set of 15 fresher-level system design problems with runnable Java demos.

## Suggested Study Order

1. `Basic`
2. `CollectionFramework`
3. `WrapperClass`
4. `Enums`
5. `DateTime`
6. `Generics`
7. `Optionals`
8. `ExceptionHanling`
9. `OOP`
10. `ComparableComparator`
11. `TightCoupling` and `LooseCoupling`
12. `Functional_Programming`
13. `Streams`
14. `Multithreading`
15. `FileHandling`
16. `Annotations`
17. `SystemDesign`

## How To Compile

```bash
javac -d out/production/Advanced-Java $(find src -name "*.java")
```

## How To Run

Run any class with a `main` method. Example:

```bash
java -cp out/production/Advanced-Java SystemDesign.ParkingLot.ParkingLotDemo
```

Other useful entry points:

- `Basic.test1`
- `CollectionFramework.list`
- `CollectionFramework.SetDemo`
- `CollectionFramework.MapDemo`
- `CollectionFramework.QueueDemo`
- `ExceptionHanling.LibraryDemo`
- `Generics.GenericBoxDemo`
- `Streams.StreamDemo`
- `OOP.test`
- `LooseCoupling.AppMain`
- `TightCoupling.AppMain`
- `SystemDesign.SystemDesignRoadmap`
- `SystemDesign.ParkingLot.ParkingLotDemo`
- `SystemDesign.LibraryManagement.LibraryManagementDemo`
- `SystemDesign.VendingMachine.VendingMachineDemo`
- `SystemDesign.ATM.ATMDemo`
- `SystemDesign.ElevatorSystem.ElevatorSystemDemo`
- `SystemDesign.BookMyShow.BookMyShowDemo`
- `SystemDesign.Splitwise.SplitwiseDemo`
- `SystemDesign.CabBooking.CabBookingDemo`
- `SystemDesign.FoodDelivery.FoodDeliveryDemo`
- `SystemDesign.MeetingScheduler.MeetingSchedulerDemo`
- `SystemDesign.LRUCache.LRUCacheDemo`
- `SystemDesign.RateLimiter.RateLimiterDemo`
- `SystemDesign.URLShortener.URLShortenerDemo`
- `SystemDesign.SnakeAndLadder.SnakeAndLadderDemo`
- `SystemDesign.TicTacToe.TicTacToeDemo`

## System Design Problems

The `src/SystemDesign` folder now contains these 15 commonly discussed fresher-level low-level design problems:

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

Suggested study order inside system design:

1. Start with `SystemDesign.SystemDesignRoadmap`
2. Study `ParkingLot`, `LibraryManagement`, `VendingMachine`, and `ATM`
3. Move to `ElevatorSystem`, `BookMyShow`, `Splitwise`, and `CabBooking`
4. Then study `FoodDelivery`, `MeetingScheduler`, `LRUCache`, `RateLimiter`, and `URLShortener`
5. Finish with `SnakeAndLadder` and `TicTacToe` for game-based modeling practice

## Why This Structure Works

- One concept per file or small group of files.
- Small runnable demos instead of only theory.
- A realistic system design example at the end so the Java basics connect to design thinking.
