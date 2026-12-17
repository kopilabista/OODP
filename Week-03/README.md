# Week 3 Workshop – Encapsulation, Inheritance, Polymorphism and Type Casting

## Workshop Questions

### 1. XXXCompetitor Class
Create a class `XXXCompetitor` with private fields:
- `competitorID` (int)
- `name` (Name class)
- `level` (String)
- `country` (String)

Create getter and setter methods for all fields. Implement `getOverallScore()`. Create objects and test updating the allowed fields.

### 2. Setter Validation
Add validation to the setters:
- `level` must only accept Beginner, Intermediate, or Advanced.
- `competitorID` must be non-negative.

Test the validation.

### 3. Immutable Name Class
Create an immutable `Name` class with final `firstName` and `lastName` fields. Use a constructor to initialize them. Do not provide setter methods. Test that the values cannot be changed.

### 4. Competitor Subclasses
Create `BeginnerCompetitor`, `IntermediateCompetitor`, and `AdvancedCompetitor` subclasses. Override `getOverallScore()` in each subclass.

### 5. Runtime Polymorphism and Method Overloading
Create an `XXXCompetitor` reference that refers to an `AdvancedCompetitor` object. Overload `getOverallScore()` to calculate an average and a weighted average. Call both methods.

### 6. Final Competitor ID
Make `competitorID` final. Demonstrate the compilation error that occurs if you try to change it after object creation.

### 7. Final Method
Create a `CompetitionRules` class with a final `displayRules()` method. Try overriding it and explain why this fails.

### 8. Upcasting
Upcast an `XXXCompetitor` reference to an `AdvancedCompetitor` object. Explain which methods and fields can be accessed through the parent reference.

### 