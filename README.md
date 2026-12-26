# Object Oriented Programming in Java

[![CI](https://github.com/halilozel1903/ObjcetOrientedProgramming/actions/workflows/ci.yml/badge.svg)](https://github.com/halilozel1903/ObjcetOrientedProgramming/actions/workflows/ci.yml)

Small Java examples of the main object oriented programming (OOP) concepts. Each folder has its own classes and a `Main` class that prints the result. Class names and comments are in Turkish.

<img src="docs/screenshots/output.png" width="562" alt="Terminal with the output of ./gradlew -q example -Pname=Polymorphism">

## Examples

| Folder | What it shows |
| --- | --- |
| [Constructor](src/Constructor) | Default and overloaded constructors |
| [MethodlaraNesneYollamak](src/MethodlaraNesneYollamak) | Passing primitives and objects to methods |
| [StaticVeFinal](src/StaticVeFinal) | `static` counters and `final` constants |
| [Composition](src/Composition) | A car that owns an engine |
| [Inheritance](src/Inheritance) | Extending a class and overriding its methods |
| [InheritanceExample1](src/InheritanceExample1) | Two similar classes without inheritance |
| [InheritanceExample2](src/InheritanceExample2) | The same classes with inheritance and setters |
| [InheritanceExample3](src/InheritanceExample3) | The same classes with `super(...)` constructors |
| [Polymorphism](src/Polymorphism) | One method that works with every shape, and `instanceof` patterns |
| [Extensibility](src/Extensibility) | Adding a new shape without changing existing code |
| [BurgerKraliUygulamasi](src/BurgerKraliUygulamasi) | A burger shop that brings the concepts together |

## Run

You need JDK 21. The Gradle wrapper downloads Gradle 9.9.4.

```bash
./gradlew example -Pname=Composition
```

Replace `Composition` with any folder name from the table. You can also open the project in IntelliJ IDEA and run a `Main` class.

## Test

```bash
./gradlew test
```

The tests run every example and check the burger prices, the shape areas and the square class.
