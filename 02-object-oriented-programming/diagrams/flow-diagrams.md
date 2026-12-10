# OOP Diagrams and Execution Traces

## Constructor and initialization order

    class loading
        |
        v
    superclass static initialization
        |
        v
    subclass static initialization
        |
        v
    allocate object; instance fields get default values
        |
        v
    superclass instance initializers -> superclass constructor
        |
        v
    subclass instance initializers -> subclass constructor
        |
        v
    fully constructed object

## Dynamic dispatch

    Shape shape = new Circle()
       |              |
       |              +--> runtime class is Circle
       +-----------------> compile-time type is Shape

    shape.area()
        |
        v
    compiler validates Shape.area()
        |
        v
    runtime selects Circle.area()

## Composition boundary

    OrderService
       |
       +----> PaymentGateway interface
                    ^
                    |
             CardGateway / BankGateway

The service depends on a role, not a particular provider implementation.

## Relationship semantics

    Team ---- association ----> Player
    Car ---- composition ----> Engine
    Department ---- aggregation ----> Employee

These labels describe design semantics. They are not Java keywords.
