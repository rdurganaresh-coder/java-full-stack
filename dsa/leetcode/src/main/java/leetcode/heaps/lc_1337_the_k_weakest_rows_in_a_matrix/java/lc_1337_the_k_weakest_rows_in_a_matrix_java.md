<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1337 — The K Weakest Rows in a Matrix

### *Heaps & Priority Queues · Array, Binary Search, Sorting, Heap (Priority Queue), Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1337** | 🟢 Easy | Array, Binary Search, Sorting, Heap (Priority Queue), Matrix | [`Solution1337_TheKWeakestRowsInAMatrix.java`](./Solution1337_TheKWeakestRowsInAMatrix.java) | [Open Problem](https://leetcode.com/problems/the-k-weakest-rows-in-a-matrix/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` binary matrix `mat` of `1`'s (representing soldiers) and `0`'s (representing civilians). The soldiers are positioned **in front** of the civilians. That is, all the `1`'s will appear to the **left** of all the `0`'s in each row.

A row `i` is **weaker** than a row `j` if one of the following is true:

  * The number of soldiers in row `i` is less than the number of soldiers in row `j`.
  * Both rows have the same number of soldiers and `i < j`.



Return _the indices of the_`k` _**weakest** rows in the matrix ordered from weakest to strongest_.

**Example 1:**
    
    
    **Input:** mat = 
    [[1,1,0,0,0],
     [1,1,1,1,0],
     [1,0,0,0,0],
     [1,1,0,0,0],
     [1,1,1,1,1]], 
    k = 3
    **Output:** [2,0,3]
    **Explanation:** 
    The number of soldiers in each row is: 
    - Row 0: 2 
    - Row 1: 4 
    - Row 2: 1 
    - Row 3: 2 
    - Row 4: 5 
    The rows ordered from weakest to strongest are [2,0,3,1,4].
    

**Example 2:**
    
    
    **Input:** mat = 
    [[1,0,0,0],
     [1,1,1,1],
     [1,0,0,0],
     [1,0,0,0]], 
    k = 2
    **Output:** [0,2]
    **Explanation:** 
    The number of soldiers in each row is: 
    - Row 0: 1 
    - Row 1: 4 
    - Row 2: 1 
    - Row 3: 1 
    The rows ordered from weakest to strongest are [0,2,3,1].
    

**Constraints:**

  * `m == mat.length`
  * `n == mat[i].length`
  * `2 <= n, m <= 100`
  * `1 <= k <= m`
  * `matrix[i][j]` is either 0 or 1.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1337_TheKWeakestRowsInAMatrix.java`](./Solution1337_TheKWeakestRowsInAMatrix.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Comprehensive Guide to Solving "The K Weakest Rows in a Matrix"**

**Introduction & Problem Statement**

In today\'s journey through the realm of matrices, we aim to identify the k weakest rows based on the number of soldiers. Each row in the matrix represents a combination of soldiers (1\'s) and civilians (0\'s). The soldiers always appear to the left of civilians, making it a unique and intriguing challenge. Our mission is to order the rows from weakest (least number of soldiers) to strongest and return the indices of the first k rows.

**Key Concepts and Constraints**

**What Makes This Problem Unique?**

1. **Matrix Representation**:
   The given matrix is binary, consisting only of 0\'s and 1\'s. Each row represents soldiers followed by civilians.

2. **Row Weakness Definition**:
   A row is considered weaker than another based on two conditions:
   - The number of soldiers in the row.
   - The index of the row (in case of a tie in the number of soldiers).

3. **Constraints**:
   - Matrix dimensions: $$ 2 \\leq n, m \\leq 100 $$
   - $$ 1 \\leq k \\leq m $$

**Strategies to Tackle the Problem**

Three main strategies can be employed to solve this problem:

1. **Sorting**: Count the soldiers in each row and then sort rows based on the count and index.
2. **Min-Heap**: Use a heap to keep track of the k weakest rows as we traverse through the matrix.
3. **Binary Search**: Since each row is sorted (all 1\'s followed by all 0\'s), we can use binary search to efficiently count the soldiers in each row.

---

**Live Coding 3 Approaches**

**Delving Deeper into the Strategies**

**1. Sorting Approach**

**Logic**:
- Traverse through the matrix and calculate the strength of each row (number of soldiers).
- Pair each strength with its row index.
- Sort the pairs based on strength and index.
- Return the indices of the first k pairs.

**Pros**:
- Simple and straightforward.
- Directly uses Python\'s built-in sorting for efficiency.

**Cons**:
- Iterates through the entire matrix even if $$ k $$ is very small.

**Code #1 Sorting**

**2. Min-Heap Approach**

**Logic**:
- Utilize a min-heap to maintain the `k` weakest rows while iterating through the matrix.
- For each row, calculate its strength (the sum of its elements, representing the number of soldiers) and push this value into the heap.
- Whenever the heap size grows beyond $$ k $$, remove the strongest row from the heap.
- At the end of the traversal, the heap will contain the `k` weakest rows, which can then be extracted and returned.

**Pros**:
- This approach is particularly efficient when dealing with large matrices, especially when $$ k $$ is small relative to the number of rows.
- Makes optimal use of Python\'s `heapq` library for efficient heap operations, ensuring that both `heap.push()` and `heap.pop()` operations are fast.

**Cons**:
- The heap-based approach adds a bit more complexity to the code compared to a straightforward sorting method, but it generally offers better performance for this problem.

**Code #2 Min-Heap**

**3. Binary Search and Heap Approach**

**Logic**:
- Each row in the matrix is sorted such that all 1\'s appear to the left of all 0\'s. This allows us to use binary search to quickly find the number of soldiers (1\'s) in each row.
- We use a heap data structure to efficiently find the weakest rows. For each row, we calculate its strength (number of soldiers) using binary search and then push this information into a min-heap.
- Finally, we extract the `k` smallest elements from the heap, which correspond to the `k` weakest rows.

**Pros**:
- The binary search allows for efficient computation of the strength of each row, which is particularly useful when the number of soldiers varies significantly across rows.
- The heap data structure ensures that we can efficiently find the `k` weakest rows without sorting the entire array, thus saving computational resources.

**Cons**:
- Although the binary search optimizes the row strength calculation, the overall time complexity can still be influenced by the time it takes to build and manipulate the heap. However, this is generally more efficient than sorting the entire array.

**Code #3 Binary Search + Heap Approach**

**Time and Space Complexity**

**1. Sorting Approach**

- **Time Complexity**: $$O(m \\log m)$$
  - Here, `m` is the number of rows. Sorting an array of length `m` will take $$O(m \\log m)$$ time.
- **Space Complexity**: $$O(m)$$
  - We need additional space for storing the strengths and indices, which will be of length `m`.

**2. Min-Heap Approach**

- **Time Complexity**: $$O(m \\log k)$$
  - Pushing an element into a heap of size `k` takes $$O(\\log k)$$ time. We do this `m` times, so the total time is $$O(m \\log k)$$.
- **Space Complexity**: $$O(k)$$
  - The heap will store `k` elements at most, so the space complexity is $$O(k)$$.

**3. Binary Search and Heap Approach**

- **Time Complexity**: $$O(m \\log n + m \\log m)$$
  - Binary search on each row to find the number of soldiers will take $$O(\\log n)$$ time for each row, resulting in $$O(m \\log n)$$ for all rows. Building and manipulating the heap will take $$O(m \\log m)$$ time.
- **Space Complexity**: $$O(m)$$
  - We need additional space for the heap to store the strengths and indices, which will be of length `m`.

**Performance**

| Language    | Time (ms) | Memory (MB) | Version            |
|-------------|-----------|-------------|--------------------|
| Rust        | 0         | 2.2         | Sort           |
| Java        | 2         | 44.4        | Sort           |
| C++         | 8         | 11.1        | Sort           |
| Go          | 11        | 4.9         | Sort           |
| PHP         | 32        | 20.8        | Sort           |
| JavaScript  | 57        | 43.5        | Sort           |
| Python3     | 93        | 16.8        | Sort               |
| Python3     | 93        | 16.6        | Heap               |
| Python3     | 98        | 16.8        | Binary Search      |
| C#          | 133       | 46.7        | Sort           |

**Conclusion**

Each of the strategies presented has its own merits. Depending on the specific requirements and constraints of the application, one approach might be preferred over the others. Whether you\'re a beginner or an expert, understanding these strategies will surely enhance your problem-solving skills. Happy coding!

_Explanation source: [original post](https://leetcode.com/problems/the-k-weakest-rows-in-a-matrix/solutions/4057683/)_

```java
import java.util.*;

public class Solution1337_TheKWeakestRowsInAMatrix {
    public int[] kWeakestRows(int[][] mat, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1337_TheKWeakestRowsInAMatrixTest.java`](../../../../../../test/java/leetcode/heaps/lc_1337_the_k_weakest_rows_in_a_matrix/java/Solution1337_TheKWeakestRowsInAMatrixTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
