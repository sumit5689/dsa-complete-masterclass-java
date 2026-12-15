# 01 — Big O Notation

## Learning objectives
- Understand how algorithm work grows with input size.
- Distinguish time complexity from auxiliary space complexity.
- Recognize constant, logarithmic, linear and quadratic growth.
- Explain best, average and worst cases.

## परिचय (Hindi)
Big O Notation ek mathematical tarika hai jisse hum batate hain ki input size n badhne par algorithm ka work kaise grow karta hai.

- **Time Complexity:** input size badhne par operations ka growth.
- **Space Complexity:** algorithm ko lagne wali extra memory ka growth.
- **O(1):** constant work.
- **O(log n):** har step mein search space chhota hota hai, commonly half.
- **O(n):** har input item par ek baar kaam.
- **O(n²):** nested loops jaise patterns mein quadratic work.

## Implemented Java examples

| Method | Complexity | Reason |
|---|---|---|
| getFirstElement | O(1) time | One indexed access |
| sum | O(n) time, O(1) auxiliary space | One pass, constant extra variables |
| linearSearch | O(n) worst-case time | May inspect every element |
| countOrderedPairs | O(n²) time, O(1) auxiliary space | Two nested loops |
| copyArray | O(n) time and O(n) auxiliary space | Allocates and copies n elements |

## Run
```bash
mvn clean test
mvn compile exec:java
```

## Practice
1. What is the time complexity of accessing array[4]?
2. Why is a loop from 0 to n - 1 O(n)?
3. What is the complexity of two independent loops, each running n times?
4. Why does copying an array require O(n) auxiliary space?
5. What is the difference between input space and auxiliary space?

## Interview note
Big O describes an asymptotic upper bound. State the relevant case (best, average, or worst) and clarify whether space analysis includes the input.
