# Vehicle Management System

## Project overview

This Java console program demonstrates an abstract vehicle hierarchy and shared driver associations. It starts, describes, and stops three cars (Lexus, Mercedes-Benz, and BMW), a motorcycle, and a truck, then displays each vehicle's assigned driver.

Inheritance puts common brand and year information in `Vehicle`. Abstraction requires each subclass to implement engine operations. Each vehicle owns a private `DriverAssignment` component through composition. That component references a `Driver` that can be shared by multiple vehicles, demonstrating aggregation.

## Class hierarchy

`Vehicle` is abstract. Its constructor initializes the brand and year, and its concrete `displayInfo()` prints them.
`Car` adds the number of doors and fuel type.
`Motorcycle` adds a sidecar flag.
`Truck` adds capacity in tonnes and the number of axles.
`Driver` stores a name and license number. The same instance can be assigned to several vehicles.

Each subclass calls `super(brand, year)` and overrides `startEngine()`, `stopEngine()`, and `displayInfo()`. The last override calls `super.displayInfo()` before printing its own fields.

brand is protected, so subclasses can access it. The year, assignment, and subclass fields are private. The package-private `getDriver()` helper is available to classes in the same package. Assigning a null driver is rejected, and retrieving an unassigned driver throws an exception.

## Compile and run

```sh
mkdir -p build
javac -d build src/*.java
java -cp build Main
```

## Testing

standalone test checks each subclass's output, inherited information, shared driver references, null handling, and the main program's mixed vehicle array.

```sh
javac -d build src/*.java tests/*.java
java -cp build VehicleSystemTest
```

A successful run prints `All vehicle system tests passed.`

## Program output

The image below is a terminal-style rendering of the captured program output. The original text is available in [program-output.txt](docs/program-output.txt).

![Program output showing all five vehicles and their drivers](docs/screenshots/program-output.png)

## Reflection

Inheritance simplifies the design because the vehicle classes share brand and year initialization and reuse the common display method. Overriding lets each vehicle provide its own engine messages and show its specific properties. The array can therefore hold all three types and invoke the appropriate methods through the `Vehicle` reference. A design challenge is deciding how much access subclasses need. Protected members are accessible to other classes in the same package as well as to subclasses, so their use deserves care. Package-private access keeps the driver helper within the package, although it also means classes in other packages cannot call it directly.

## Repository layout

```text
src/                  Java source files
tests/                Standalone tests
docs/screenshots/     Captured program output image
docs/uml-diagram.png  Class diagram
```

The local Git history uses `main` and the feature branches `feature/vehicle`, `feature/driver`, `feature/main`, and `feature/docs`.
