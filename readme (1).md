# Pancake Sorting Project

## Pancake Sort vs Merge Sort Using Java

### Project Overview

This project focuses on implementing and comparing two sorting algorithms: **Pancake Sort** and **Merge Sort** using Java.

The project aims to understand different algorithm design strategies, analyze time and space complexity, and compare the practical performance of both algorithms.

### Algorithms

#### 1. Pancake Sort

Pancake Sort is a sorting algorithm based on prefix flips. It repeatedly finds the largest element in the unsorted portion and moves it to its correct position using flip operations.

#### 2. Merge Sort

Merge Sort is a Divide and Conquer algorithm. It divides the array into smaller subarrays, sorts them recursively, and merges them into one sorted array.

### Algorithm Design Strategies

| Algorithm | Strategy |
| :--- | :--- |
| Pancake Sort | Greedy |
| Merge Sort | Divide and Conquer |

### Complexity Analysis

| Complexity | Pancake Sort | Merge Sort |
| :--- | :---: | :---: |
| **Best Case** | $O(n^2)$ | $O(n \log n)$ |
| **Average Case** | $O(n^2)$ | $O(n \log n)$ |
| **Worst Case** | $O(n^2)$ | $O(n \log n)$ |
| **Space Complexity** | $O(1)$ | $O(n)$ |

### Project Objectives

- Implement Pancake Sort using Java.
- Implement Merge Sort using Java.
- Understand Greedy and Divide and Conquer strategies.
- Analyze time and space complexity.
- Compare theoretical and practical performance.
- Test both algorithms using different input sizes.

### Technologies

- Java
- Visual Studio Code
- Git and GitHub

### Project Structure

```text
PancakeSorting/
│
├── src/
│   ├── Main.java
│   ├── PancakeSort.java
│   └── MergeSort.java
│
├── README.md
└── out/
```

### How to Run

**Compile:**

```bash
javac -d out src/*.java
```

**Run:**

```bash
java -cp out Main
```

### Performance Evaluation

Both algorithms will be tested using the same input data. The comparison will include:

- Execution time.
- Number of operations.
- Sorting correctness.
- Time complexity.
- Space complexity.

### Conclusion

This project demonstrates two different approaches to sorting and evaluates their efficiency through theoretical analysis and practical experiments.

### Team

Algorithms Course Project — Java Implementation.