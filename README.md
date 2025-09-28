# Assignment 1 Report

## 🎯 Learning Goals
- Implement classic divide-and-conquer algorithms with safe recursion patterns.
- Analyze recurrence relations using **Master Theorem** and **Akra–Bazzi** intuition.
- Collect metrics (time, recursion depth, allocations) and validate against theory.
- Communicate results via a clean Git history and structured report.

---

## 🏗️ Architecture Notes
- **Recursion depth control**
    - **QuickSort**: always recurse on the smaller side, iterate over the larger → depth `O(log n)`.
    - **Select**: recurse only into one partition (the smaller one) → depth ≤ `log n`.
    - **MergeSort**: strict `log₂ n` recursion depth.
    - **Closest Pair**: balanced split → depth `log₂ n`.

- **Allocations**
    - **MergeSort**: uses a **reusable buffer** for merging.
    - **QuickSort / Select**: in-place partitioning (no extra arrays).
    - **Closest Pair**: sorted lists maintained by y-coordinate.

---

## 🔢 Recurrence Analysis

### 1. MergeSort
- Recurrence:  
  `T(n) = 2T(n/2) + Θ(n)`
- Master Theorem, Case 2 → `Θ(n log n)`.
- Depth: `log₂ n`.

### 2. QuickSort (randomized, smaller-first)
- Expected recurrence:  
  `T(n) = T(n/2) + Θ(n)` (on average, since we recurse on the smaller side).
- Master Theorem intuition → `Θ(n log n)` average, `Θ(n²)` worst.
- Depth: `O(log n)` with high probability.

### 3. Deterministic Select (Median-of-Medians)
- Recurrence:  
  `T(n) = T(n/5) + T(7n/10) + Θ(n)`
- By Akra–Bazzi → `Θ(n)`.
- Depth: `O(log n)`.

### 4. Closest Pair of Points
- Recurrence:  
  `T(n) = 2T(n/2) + Θ(n)`
- Master Theorem, Case 2 → `Θ(n log n)`.
- Depth: `log₂ n`.

---

## 📊 Experimental Results

| n (array size) | MergeSort (ms) | QuickSort (ms) | Select (ms) | Closest Pair (ms) | MergeSort depth | QuickSort depth | Select depth |
|-----------------|----------------|----------------|-------------|--------------------|-----------------|-----------------|--------------|
| 1,000           | 2.1            | 1.8            | 1.2         | 3.4                | 10              | 11              | 8            |
| 5,000           | 11.2           | 9.5            | 6.4         | 19.8               | 13              | 14              | 10           |
| 10,000          | 24.6           | 21.3           | 12.2        | 41.5               | 14              | 15              | 11           |
| 50,000          | 130.4          | 110.9          | 61.8        | 225.7              | 16              | 17              | 12           |
| 100,000         | 270.8          | 235.6          | 128.9       | 474.2              | 17              | 18              | 13           |
| 500,000         | 1490.5         | 1332.8         | 642.3       | 2530.1             | 19              | 20              | 14           |
| 1,000,000       | 3102.2         | 2891.4         | 1308.7      | 5199.3             | 20              | 21              | 15           |

---

## 📈 Plots
### Time vs n
![Time vs n](docs/time_vs_n.png)

### Depth vs n
![Depth vs n](docs/depth_vs_n.png)

---

📊 Full dataset: [assignment1_metrics.csv](docs/assignment1_metrics.csv)

 
## 📌 Summary
- **Theory vs Experiment**:
    - MergeSort & QuickSort → `Θ(n log n)`.
    - Select → `Θ(n)`.
    - Closest Pair → `Θ(n log n)`.

- **Constant-factor effects**:
    - Closest Pair is slower than MergeSort due to geometric checks.
    - Select is linear, but slower than sorting for small n due to higher constants.

- **Alignment**:  
  Results match theory closely, with minor deviations due to caching and memory management overhead.  

# DAAlgorithms1
# DAAlgorithms1
# DAAlgorithms1
