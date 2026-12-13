# CSA Fall Final: The Space Penguin Snack Bar

The Space Penguin Snack Bar is taking orders for the first time. Your job is to
build its menu items, track two orders, and calculate the day's numbers.

This is an original programming assessment covering primitive types,
expressions, assignment, casting, variable range, objects, constructors,
methods, parameters, and return values.

## Getting started

1. Open this project in IntelliJ IDEA and select a Java SDK if prompted.
2. Complete the numbered TODOs in `src\CosmicSnack.java`, in order.
3. Complete the numbered TODOs in `src\SnackOrder.java`, in order.
4. Complete the numbered TODOs in `src\SnackBarRunner.java`, in order.
5. Run `SnackBarRunner` and compare your output with the sample below.

The starter code compiles, but it is intentionally unfinished. Methods that
need a return value throw an exception until you implement them. Replace those
exceptions with your own code. The runner also throws an exception until you
remove it in its final TODO.

Use the method names, parameter types, and return types provided. Do not change
their signatures. Write your own expressions and method calls; do not simply
print the answers shown in the sample. You may assume all input values used in
this assessment are valid. No user input, loops, or conditionals are required.

## Sample output

The completed program should print these lines, in this order:

```text
Welcome to the Space Penguin Snack Bar!
Menu item 1: Moon Mochi - 6 credits
Menu item 2: Star Soup - 5 credits
Moon Mochi quantity: 7
Moon Mochi total: 42
Star Soup quantity: 3
Star Soup total: 15
Moon Mochi total after 10% discount: 37.8
Combined snack count: 10
Combined cost: 57
Average with integer division: 5
Average with decimal division: 5.7
Decimal average cast to int: 5
Ticket remainder: 1
Delivery zone: M
Ready for launch: true
Maximum int: 2147483647
Maximum int plus one: -2147483648
```

In the final TODO in `SnackBarRunner`, explain in a code comment why the last
number is negative. Consider what happens when an `int` goes beyond its range.

## Scoring

| Component | Points |
| --- | ---: |
| `CosmicSnack`: fields, constructor, and methods | 30 |
| `SnackOrder`: fields, constructor, and methods | 30 |
| `SnackBarRunner`: objects, calculations, and output | 35 |
| Range explanation in `SnackBarRunner` | 5 |
| **Total** | **100** |

Submit all three completed `.java` files using the commit and push and commit and push anyways. Your teacher may also test the
classes using values other than the ones in the sample.
