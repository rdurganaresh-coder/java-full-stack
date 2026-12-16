<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1499 — Max Value of Equation

### *Heaps & Priority Queues · Array, Queue, Sliding Window, Heap (Priority Queue), Monotonic Queue*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1499** | 🔴 Hard | Array, Queue, Sliding Window, Heap (Priority Queue), Monotonic Queue | [`Solution1499_MaxValueOfEquation.java`](./Solution1499_MaxValueOfEquation.java) | [Open Problem](https://leetcode.com/problems/max-value-of-equation/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `points` containing the coordinates of points on a 2D plane, sorted by the x-values, where `points[i] = [x_i, y_i]` such that `x_i < x_j` for all `1 <= i < j <= points.length`. You are also given an integer `k`.

Return _the maximum value of the equation_`y_i + y_j + |x_i - x_j|` where `|x_i - x_j| <= k` and `1 <= i < j <= points.length`.

It is guaranteed that there exists at least one pair of points that satisfy the constraint `|x_i - x_j| <= k`.

**Example 1:**
    
    
    **Input:** points = [[1,3],[2,0],[5,10],[6,-10]], k = 1
    **Output:** 4
    **Explanation:** The first two points satisfy the condition |x_i - x_j| <= 1 and if we calculate the equation we get 3 + 0 + |1 - 2| = 4. Third and fourth points also satisfy the condition and give a value of 10 + -10 + |5 - 6| = 1.
    No other pairs satisfy the condition, so we return the max of 4 and 1.
    

**Example 2:**
    
    
    **Input:** points = [[0,0],[3,0],[9,2]], k = 3
    **Output:** 3
    **Explanation:** Only the first two points have an absolute difference of 3 or less in the x-values, and give the value of 0 + 0 + |0 - 3| = 3.
    

**Constraints:**

  * `2 <= points.length <= 10^5`
  * `points[i].length == 2`
  * `-10^8 <= x_i, y_i <= 10^8`
  * `0 <= k <= 2 * 10^8`
  * `x_i < x_j` for all `1 <= i < j <= points.length`
  * `x_i` form a strictly increasing sequence.

---

## ☕ Java Solutions

### 💡 Approach 1: Best Solution | 4 - Approach | Well Explained | Java | — [`Solution1499_MaxValueOfEquation.java`](./Solution1499_MaxValueOfEquation.java)

#### 📝 Explanation

**Intuition**

First of all it is given that array is sorted according to `x`. which means, `xi < xj`, which mathematically results in: `yi + yj + |xi - xj| = (yi - xi) + (yj + xj)`.

The problem requires finding a pair of points `(i, j)` such that `yi + yj + |xi - xj|` is maximized under the constraint `|xi - xj| <= k `. My first thought was to iterate through all pairs and calculate the equation, but this approach would result in an $$O(n^2)$$ time complexity, which is inefficient for large inputs. To optimize, we can take advantage of the sorted order of `xi` and use a sliding window approach.

**Approach 1 : BruteForce : *Will cause TLE for Large Inputs.**

1. Iterate through each point `i` in the array.
2. For each `i`, iterate through all subsequent points `j` such that `j > i`.
3. Check if the pair of points satisfies the constraint `|xi - xj| <= k`.
4. If the constraint is satisfied, calculate the value of `yi + yj + |xi - xj|`.
5. Keep track of the maximum value encountered.

This approach directly checks all possible pairs of points, making it a brute-force solution.

**Complexity**

- Time complexity:
  $$O(n^2)$$
  Since we use a nested loop to evaluate all pairs of points, the time complexity is quadratic.

- Space complexity:
  $$O(1)$$
  The approach uses a constant amount of additional space.

**Approach 2 : *Priority Queue**

To optimize the brute-force approach, we can utilize a **Priority Queue (Max-Heap)** to store points based on a custom comparison criterion. The goal is to maintain a set of valid points where the difference between their `x` - coordinates is at most `k`. Instead of checking all pairs explicitly, we only consider the current point with the top element of the heap, ensuring an efficient solution.
1. Use a **Priority Queue** (Max-Heap) to store pairs of the form `(y_i - x_i, x_i)`.
2. Iterate through each point in the given array.
3. For each point `j`, remove points from the priority queue where `|x_j - x_i| > k` (i.e., those that no longer satisfy the constraint).
4. If the priority queue is not empty after removing invalid points, calculate the equation `y_j + y_i + |x_j - x_i| = y_j + x_j + (y_i - x_i)` using the top element of the heap.
5. Update the result if a higher value is found.
6. Add the current point `(y_j - x_j, x_j)` to the priority queue.
7. Return the maximum result found.

**Complexity**

- **Time Complexity:**
  $$O(n \log n)$$
  Each point is added to and removed from the priority queue at most once, and heap operations (insertion and deletion) take $$O(\log n)$$ time.

- **Space Complexity:**
  $$O(n)$$
  The priority queue stores up to `n` points in the worst case.

---

**Approach 3 : *using Deque**

1. **Deque** (Double-ended Queue) is used to maintain a sliding window of points that are valid based on the constraint `|x_i - x_j| <=> k`.
2. As we iterate over the points:
   - We remove points from the front of the deque if they no longer satisfy the condition `|x_i - x_j| \leq k`.
   - If the deque is not empty, calculate the equation `y_j + y_i + |x_j - x_i|`, and update the result if a larger value is found.
   - Remove points from the back of the deque if they have a smaller value of `y - x` because they won't help maximize the equation for future points.
   - Add the current point to the deque.
3. Return the maximum result found.

---

**Complexity**

- **Time Complexity:**
  $$O(n)$$
  Each point is added and removed from the deque at most once, so the time complexity is linear.

- **Space Complexity:**
  $$O(n)$$
  The deque stores up to `n` points in the worst case.

---

**Approach 4: *A Better Optimized BruteForce Solution**

1. **Two Pointers:**
   Using two pointers, `left` and `right`, which start at the beginning and iterate over the `points` array.
   - **Left Pointer** iterates through each point.
   - **Right Pointer** is adjusted dynamically to always be at least one point ahead of `left`.

2. **Inner Loop Check:**
   For each `left`, the inner loop iterates through the points starting from `right`.
   - If the difference in the x-coordinates between `points[left]` and `points[right]` exceeds `k`, it breaks the inner loop (as no further valid points exist for that `left`).

3. **Max Value Calculation:**
   For valid points, the equation `y_j + y_i + |x_j - x_i|` is calculated, and `ans` is updated if the result is greater than the previous maximum.

>    # Highlight
4. **Update `right`:**
   After calculating the equation, the `right` pointer is adjusted to avoid recalculating for points that won't result in a larger equation value.

**Complexity**

- **Time Complexity:**
  $$O(n^2)$$
  In the worst case, the algorithm checks every pair of points. Since there are two nested loops over the `points` array, the time complexity is quadratic.

- **Space Complexity:**
  $$O(1)$$
  The algorithm uses only a few integer variables (`ans`, `left`, `right`), and no extra space is required for data structures.

---

_Explanation source: [original post](https://leetcode.com/problems/max-value-of-equation/solutions/6261066/)_

```java
import java.util.*;

public class Solution1499_MaxValueOfEquation {
    public int findMaxValueOfEquation(int[][] points, int k) {
        int n = points.length;
        int ans = Integer.MIN_VALUE;

        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n && Math.abs(points[i][0] - points[j][0]) <= k; j++) {
                int sum = points[i][1] + points[j][1] + Math.abs(points[i][0] - points[j][0]);
                ans = Math.max(ans, sum);
            }
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1499_MaxValueOfEquationTest.java`](../../../../../../test/java/leetcode/heaps/lc_1499_max_value_of_equation/java/Solution1499_MaxValueOfEquationTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
