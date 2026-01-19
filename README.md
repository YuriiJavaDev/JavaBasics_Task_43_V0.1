# Amusement Park Ticketing System (JavaBasics_Task_43_V0.1)

## 📖 Description
This project implements a multi-tier age categorization logic for an amusement park. It utilizes **Nested Ternary Operators** to evaluate four distinct age groups within a single expression.

The goal is to master complex conditional assignments and understand the trade-offs between code conciseness and readability.

## 📋 Requirements Compliance
Task 43:
**Determine ticket category using nested ternary operators.**

**Requirements:**
- Declare an `int` variable `visitorAge`.
- Use nested ternary operators to assign `ticketCategory`:
    - `"Child"` if age < 7.
    - `"Teen"` if age between 7 and 17 (inclusive).
    - `"Adult"` if age between 18 and 64 (inclusive).
    - `"Senior"` if age >= 65.
- Output `ticketCategory` to the screen.

## 🚀 Architectural Stack
- **Nested Conditionals**: Implementation of compact multi-branch logic using ternary syntax.
- **Range Categorization**: Logical mapping of numeric age values to descriptive strings.
- **Clean Code Localization**: Codebase and documentation are fully localized in English.

## 🏗️ Implementation Details
- **Logic Flow**: The expression evaluates conditions sequentially (Child -> Teen -> Adult -> Senior).
- **Readability Optimization**: Used structured indentation to prevent the "line of death" anti-pattern in nested ternaries.
- **⚠️ Clean Code Warning**: While this task demonstrates the power of ternary operators, in real-world production projects, such nested constructions should be used with extreme caution. If a condition exceeds 2-3 levels, a standard `if-else` or `switch` is preferred to maintain code readability.

## 🛠 Features
* **Demographic Sorting**: Automatically assigns a person to a target group based on age boundaries.
* **Precise Boundary Handling**: Uses inclusive and exclusive relational operators to ensure no age "falls through the cracks".
* **Compact Evaluation**: Replaces a complex `if-else if` block with a single assignment.

## 📋 Expected result
```text
Age: 25 | Category: Adult
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── Task_43_App.java # Main Entry Point & Logic

Code
```java
package com.yurii.pavlenko;

/**
 * Task_43_App: Amusement Park Ticketing System.
 * Demonstrates nested ternary operators to categorize visitors
 * into Child, Teen, Adult, or Senior groups based on age.
 */
public class Task_43_App {
    public static void main(String[] args) {
        // Visitor's age for category determination
        int visitorAge = 25;

        // Nested ternary operators for multi-level categorization
        // Clean Code Tip: Line breaks help make nested ternaries readable.
        String ticketCategory = (visitorAge < 7) ? "Child" :
                (visitorAge <= 17) ? "Teen" :
                        (visitorAge <= 64) ? "Adult" : "Senior";

        // Output the identified ticket category
        System.out.println("Age: " + visitorAge + " | Category: " + ticketCategory);
    }
}

```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
