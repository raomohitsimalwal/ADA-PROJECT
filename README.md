<div align="center">

# 📘 ADA PROJECT
### Analysis and Design of Algorithms

[![C](https://img.shields.io/badge/C-00599C?style=for-the-badge&logo=c&logoColor=white)]()
[![C++](https://img.shields.io/badge/C++-00599C?style=for-the-badge&logo=cplusplus&logoColor=white)]()
[![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)]()
[![Status](https://img.shields.io/badge/Status-Active-brightgreen?style=for-the-badge)]()
[![License: MIT](https://img.shields.io/badge/License-MIT-green?style=for-the-badge)](LICENSE)

> A structured collection of **Algorithm implementations** covering Divide & Conquer, Greedy, Sorting, Searching, and Dynamic Programming — built as part of the **ADA coursework** at SOET.

---

| 👤 Student | Mohit Yadav |
|:-----------|:------------|
| 🎓 Roll No. | 2401730063 |
| 🏫 School | SOET |
| 📚 Programme | BTech CSE (AI & ML) — Section C |
| 👩‍🏫 Faculty | Mrs. Vandana |
| 📅 Date | 03 / 02 / 2026 |

</div>

---

## 📂 Repository Structure

```
ADA-PROJECT/
│
├── Mathematical/
│   └── Fibonacci.c
│
├── Sorting/
│   ├── InsertionSort.c
│   ├── QuickSort.c
│   └── BubbleSort.c
│
├── Searching/
│   └── BinarySearch.c
│
├── Greedy/
│   ├── Dijkstra.c
│   └── FractionalKnapsack.c
│
└── DynamicProgramming/
    └── MatrixChainMultiplication.c
```

---

## 🔢 Q1 — Fibonacci Series

> **Category:** Divide & Conquer / Dynamic Programming

The Fibonacci sequence where each number is the sum of the two preceding ones: `F(n) = F(n-1) + F(n-2)`, with base cases `F(0) = 0`, `F(1) = 1`.

| Complexity | Value |
|------------|-------|
| ⏱ Time (Iterative) | O(n) |
| ⏱ Time (Recursive) | O(2ⁿ) |
| 📦 Space (Iterative) | O(1) |
| 📦 Space (Recursive) | O(n) stack |

---

## 🔄 Q3 — Insertion Sort

> **Category:** Comparison-based Sorting

Builds the sorted array one element at a time by inserting each new element into its correct position among already-sorted elements.

| Complexity | Best | Average | Worst |
|------------|------|---------|-------|
| ⏱ Time | O(n) | O(n²) | O(n²) |
| 📦 Space | O(1) | O(1) | O(1) |

- ✅ Stable sort — preserves relative order of equal elements
- ✅ Adaptive — efficient on nearly sorted data
- ✅ In-place — O(1) extra memory

---

## ⚡ Q5 — Quick Sort

> **Category:** Divide & Conquer Sorting

Partitions the array around a pivot, places smaller elements left and larger right, then recursively sorts each partition.

| Complexity | Best | Average | Worst |
|------------|------|---------|-------|
| ⏱ Time | O(n log n) | O(n log n) | O(n²) |
| 📦 Space | O(log n) | O(log n) | O(n) |

- ✅ In-place partitioning using two-pointer technique
- ⚠️ Worst case avoided with randomized pivot selection

---

## 🫧 Q7 — Bubble Sort

> **Category:** Comparison-based Sorting

Repeatedly swaps adjacent out-of-order elements, causing larger values to "bubble up" to the end of the array with each pass.

| Complexity | Best | Average | Worst |
|------------|------|---------|-------|
| ⏱ Time | O(n) | O(n²) | O(n²) |
| 📦 Space | O(1) | O(1) | O(1) |

- ✅ Stable sort
- ✅ Early termination optimization (no swaps in a pass = already sorted)

---

## 🔍 Q9 — Binary Search

> **Category:** Searching Algorithm

Efficiently locates an element in a **sorted array** by repeatedly halving the search interval based on comparison with the middle element.

| Complexity | Value |
|------------|-------|
| ⏱ Time | O(log n) |
| 📦 Space (Iterative) | O(1) |
| 📦 Space (Recursive) | O(log n) |

- ⚠️ Pre-condition: array **must be sorted**
- ✅ Halves the search space with every single comparison

---

## 🗺️ Q11 — Dijkstra's Algorithm

> **Category:** Greedy / Graph Shortest-Path

Finds shortest paths from a single source vertex to all others in a weighted graph using a **greedy min-heap** approach.

| Complexity | Value |
|------------|-------|
| ⏱ Time | O((V + E) log V) |
| 📦 Space | O(V) |

- ⚠️ Works only with **non-negative edge weights**
- ✅ Applications: GPS navigation, network routing protocols

---

## 🔗 Q13 — Matrix Chain Multiplication

> **Category:** Dynamic Programming

Determines the optimal parenthesization of a matrix chain to **minimize scalar multiplications** using a bottom-up DP table where `m[i][j]` = minimum cost to multiply matrices `i` through `j`.

| Complexity | Value |
|------------|-------|
| ⏱ Time | O(n³) |
| 📦 Space | O(n²) |

- ✅ Does NOT perform actual multiplication — only finds optimal order
- ✅ Classic example of optimal substructure and overlapping subproblems

---

## 🎒 Q15 — 0/1 Fractional Knapsack

> **Category:** Greedy Algorithm

Maximizes total value within a weight-limited knapsack by selecting items (or fractions) in order of highest **value/weight ratio**.

| Complexity | Value |
|------------|-------|
| ⏱ Time | O(n log n) — dominated by sorting |
| 📦 Space | O(n) |

- ✅ Fractional selection allowed — greedy approach is optimal here
- ⚠️ 0/1 Knapsack (no fractions allowed) requires Dynamic Programming

---

## 🚀 Features

- ✅ 8 core algorithms across 4 major paradigms
- ✅ Time & Space complexity analysis for every algorithm
- ✅ Clean, well-commented implementations
- ✅ Covers **Greedy, Sorting, Searching, Divide & Conquer, and Dynamic Programming**
- ✅ Useful for **academic exams** and **placement preparation**

---

## 📌 How to Use

**1. Clone the repository**
```bash
git clone https://github.com/raomohitsimalwal/ADA-PROJECT.git
cd ADA-PROJECT
```

**2. Compile & run a C file**
```bash
gcc Sorting/QuickSort.c -o quicksort
./quicksort
```

**3. Compile & run a C++ file**
```bash
g++ Sorting/BubbleSort.cpp -o bubblesort
./bubblesort
```

**4. Compile & run a Java file**
```bash
javac Searching/BinarySearch.java
java BinarySearch
```

---

## 🎯 Goal

> To build a strong foundation in **Analysis and Design of Algorithms** and prepare for:
>
> - 🧑‍💻 Coding Interviews at top tech companies
> - 📝 Technical Assessments and university examinations
> - 🏆 Competitive Programming practice

---

## 👨‍💻 Author

<div align="center">

**Mohit Yadav** · Roll No. `2401730063` · BTech CSE AI & ML · SOET

[![GitHub](https://img.shields.io/badge/GitHub-raomohitsimalwal-181717?style=for-the-badge&logo=github)](https://github.com/raomohitsimalwal)

</div>

---

## 📄 License

This project is open-source under the [MIT License](LICENSE) and intended purely for **educational purposes**.

---

<div align="center">

⭐ **If you find this repository helpful, consider giving it a star!** ⭐

</div>
