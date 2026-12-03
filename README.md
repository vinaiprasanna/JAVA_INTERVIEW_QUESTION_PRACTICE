# Wipro Coding & Java OOP Practice Solutions

Java solutions for Wipro placement coding questions and core Java / OOP lab problems. Each question is kept in its own standalone `.java` file so you can compile and run any file directly without package issues.

## Folder Structure

### `part1-wipro-coding/`
1. `Q01_SockMerchant.java` — Count matching pairs of socks
2. `Q02_CountingValleys.java` — Count valleys walked during a hike
3. `Q03_LeftRotation.java` — Left rotate an array by `d` positions
4. `Q04_SpiralMatrix.java` — Print a 2D matrix in spiral order
5. `Q05_PythagoreanTriplets.java` — Generate Pythagorean triplets up to a limit (`m, n` method)
6. `Q06_MatrixSpiralPrint.java` — Print a given 2D matrix in spiral form
7. `Q07_ClassMonitorRanks.java` — Count rank cuts by HOD in register
8. `Q08_CoronaVirusBinary.java` — Right-shift numbers by `n` spikes
9. `Q09_CountKSetBits.java` — Count numbers `< n` with `k` set bits
10. `Q10_ParticleMomentumLinkedList.java` — Sum particle momentum (`m * v`) using a linked list

### `part2-java-oop-basics/`
1. `Q01_SmartLockerPermissions.java` — Bitwise permission flags
2. `Q02_SafeMoneyCalculator.java` — Exact money math in `long` paise
3. `Q03_OverflowDetector.java` — `SafeMath` overflow and truncation checks
4. `Q04_NumberSwapAndBitTricks.java` — XOR swap, bit tricks, `>>` vs `>>>`
5. `Q05_TypePromotionLab.java` — Widening, truncation, and float precision loss
6. `Q06_TemperatureAndGradeProcessor.java` — Weighted average, ternary grades, short-circuit pass check
7. `Q07_StudentRecordSystem.java` — Constructor chaining (`this(...)`) and copy constructor
8. `Q08_ImmutableBooking.java` — Immutable class with defensive array copies
9. `Q09_InitializationOrderTracer.java` — Static/instance block order and constructor override trap
10. `Q10_ConfigurableReportBuilder.java` — Telescoping constructors vs static factory vs Builder
11. `Q11_OverloadedCalculator.java` — Method overloading resolution and varargs
12. `Q12_PrinterUtility.java` — Widening, boxing, `null`, and varargs overload resolution
13. `Q13_BankingTransactions.java` — Overloaded `transfer` methods and API design notes
14. `Q14_OverloadingMeetsInheritance.java` — Compile-time overloading vs runtime overriding
15. `Q15_ParkingLotFeeSystem.java` — Parking fees with `long` time math and bit flags
16. `Q16_LibraryFineCalculator.java` — Overloaded `borrow` and integer-arithmetic `calculateFine`

## How to Run Any File

```bash
cd part2-java-oop-basics
javac Q01_SmartLockerPermissions.java
java Q01_SmartLockerPermissions
```

For `part1-wipro-coding/` files, pass input via stdin matching the problem's input format (for `Q04`/`Q06`, enter `rows cols` followed by matrix elements).

## Pushing to GitHub

```bash
git remote add origin <your-repo-url>
git push -u origin main
```
