<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #976 — Largest Perimeter Triangle

### *Bit Manipulation & Math · Array, Math, Greedy, Sorting, Quicksort, Polygons*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#976** | 🟢 Easy | Array, Math, Greedy, Sorting, Quicksort, Polygons | [`Solution0976_LargestPerimeterTriangle_Approach1.java`](./Solution0976_LargestPerimeterTriangle_Approach1.java) · [`Solution0976_LargestPerimeterTriangle_Approach2.java`](./Solution0976_LargestPerimeterTriangle_Approach2.java) · [`Solution0976_LargestPerimeterTriangle_Approach3.java`](./Solution0976_LargestPerimeterTriangle_Approach3.java) | [Open Problem](https://leetcode.com/problems/largest-perimeter-triangle/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums`, return _the largest perimeter of a triangle with a non-zero area, formed from three of these lengths_. If it is impossible to form any triangle of a non-zero area, return `0`.

**Example 1:**
    
    
    **Input:** nums = [2,1,2]
    **Output:** 5
    **Explanation:** You can form a triangle with three side lengths: 1, 2, and 2.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,1,10]
    **Output:** 0
    **Explanation:** 
    You cannot use the side lengths 1, 1, and 2 to form a triangle.
    You cannot use the side lengths 1, 1, and 10 to form a triangle.
    You cannot use the side lengths 1, 2, and 10 to form a triangle.
    As we cannot use any three side lengths to form a triangle of non-zero area, we return 0.
    

**Constraints:**

  * `3 <= nums.length <= 10^4`
  * `1 <= nums[i] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0976_LargestPerimeterTriangle_Approach1.java`](./Solution0976_LargestPerimeterTriangle_Approach1.java)

```java
import java.util.*;

public class Solution0976_LargestPerimeterTriangle_Approach1 {
    public int largestPerimeter(int[] A) {
        Arrays.sort(A);
        for (int i = A.length - 3; i >= 0; --i)
            if (A[i] + A[i+1] > A[i+2])
                return A[i] + A[i+1] + A[i+2];
        return 0;
    }
}
```

### 💡 Approach 2: Largest Perimeter Triangle || Greedy || Sliding Window || Beats 100% — [`Solution0976_LargestPerimeterTriangle_Approach2.java`](./Solution0976_LargestPerimeterTriangle_Approach2.java)

#### 📝 Explanation

---
**Example**

<div align = center>

</div>

---

**Algorithm**

The simplest way to find the largest perimeter triangle is to use a greedy approach combined with the triangle inequality theorem.

To form a valid triangle with three sides $a$, $b$, and $c$ (where $a \geq b \geq c$), the triangle inequality states:
$$
\begin{aligned}
a + b > c, \quad b + c > a, \quad a + c > b
\end{aligned}
$$

Since $a \geq b \geq c$, the most restrictive condition is:
$$
\begin{aligned}
b + c > a
\end{aligned}
$$

If this condition is satisfied, the other two are automatically satisfied.

- We need to find the largest possible perimeter, so we should try the longest sides first.
- The key insight is that if we sort the array in descending order, the first valid triangle we find will have the maximum perimeter.

Here is a diagram showing how we check consecutive triplets:

$$
\begin{aligned}
\text{Sorted Array}: [a_1,~a_2,~a_3,~a_4,~a_5...]\\
↑~↑~\\
Check: a₂ + a₃ \stackrel{?}> a₁
\end{aligned}
$$

---
Instead of checking all possible combinations, we use a greedy approach that processes elements from largest to smallest. This ensures we find the maximum perimeter efficiently.

For each position $i$ in our sorted array (from largest to smallest), we check if the current triplet
$$
\begin{aligned}
(nums[i], nums[i+1], nums[i+2])
\end{aligned}
$$

forms a valid triangle.

Since the array is sorted in descending order, when we process position $i$:
- $nums[i]$ is the largest side
- $nums[i+1]$ and $nums[i+2]$ are the two smaller sides

We only need to check: $nums[i+1] + nums[i+2] > nums[i]$

---

Putting everything together, we get the following algorithm:

- Sort the array in descending order: This allows us to process the largest elements first, ensuring we find the maximum perimeter.

- Iterate through consecutive triplets: Start from index $0$ and check each triplet of consecutive elements:

- Apply triangle inequality: For each triplet at positions $(i, i+1, i+2)$, check if they can form a valid triangle:

---

The largest side:
$$
\begin{aligned}
largest = nums[i]
\end{aligned}
$$

• The two smaller sides:
$$
\begin{aligned}
side_1 = nums[i+1], \quad side_2 = nums[i+2]
\end{aligned}
$$

• Triangle inequality check:
$$
\begin{aligned}
side_1 + side_2 > largest
\end{aligned}
$$

• Return perimeter if valid:
$$
\begin{aligned}
perimeter = largest + side_1 + side_2
\end{aligned}
$$

---

If we find a valid triangle, we immediately return its perimeter since it's guaranteed to be the maximum. If no valid triangle exists after checking all triplets, we return $0$.

---

Time Complexity: $O(n \log n)$
Space Complexity: $O(1)$

---

<details>
<summary><strong>SHOW LINEAR TIME COMPLEXITY</strong></summary>

**Counting Sort (Restricted Range)**

- This algorithm performs a single pass to find the minimum and maximum values $O(n)$

- Then builds a frequency array of size $O(k)$
$$
\begin{aligned}
k = maxVal - minVal + 1
\end{aligned}
$$
fills it in another $O(n)$ pass
- and then reconstructs the sorted array by iterating over the range from max to min, processing each element exactly once $O(n + k)$.

---
Hence the Time Complexity: $O(n + k)$

> However, in worst case, it can still be up to $10^6$ operations!
so its not very efficient compared to std sort (only up to $140 000$ operations).

It can still be optimized using <a href="https://leetcode.com/problems/largest-perimeter-triangle/solutions/7229559/sort-radix-sort-then-greedy-check-beats-100">RADIX SORT</a>, radix sort can be slightly faster than std sort at worst case.

---

**Special Case**

Javascript Objects automically sorts the keys. it should trim alot of unecessary/unused keys. This would be the real $O(N)$ with only $\approx3\times10^4$ operations max.

</details>

---

> Radix sort performs consistently slower than quicksort before the breakeven point.
> Radix sort is generally the fastest sorting algoritm for $32$-bit integer, but only if the constraints are large.
---

_Explanation source: [original post](https://leetcode.com/problems/largest-perimeter-triangle/solutions/7229565/)_

```java
import java.util.*;

public class Solution0976_LargestPerimeterTriangle_Approach2 {
    public int largestPerimeter(int[] nums) {
        int minVal = nums[0];
        int maxVal = nums[0];
        for (int x : nums) {
            if (x < minVal) minVal = x;
            if (x > maxVal) maxVal = x;
        }

        int[] freq = new int[maxVal - minVal + 1];
        for (int x : nums) freq[x - minVal]++;

        int idx = 0;
        for (int v = maxVal; v >= minVal; v--) {
            while (freq[v - minVal] > 0) {
                nums[idx++] = v;
                freq[v - minVal]--;
            }
        }

        for (int i = 0; i <= nums.length - 3; i++) {
            if (nums[i + 1] + nums[i + 2] > nums[i]) 
                return nums[i] + nums[i + 1] + nums[i + 2];
        }
        return 0;
    }
}
```

### 💡 Approach 3: Largest Perimeter Triangle || Greedy,Sorting || JAVA,C++,PYTHON — [`Solution0976_LargestPerimeterTriangle_Approach3.java`](./Solution0976_LargestPerimeterTriangle_Approach3.java)

#### 📝 Explanation

**Intuition**

To form a valid triangle from three sides `(a, b, c)` (where `c` is the largest), the triangle inequality must hold:
`a + b > c`.

To maximize the perimeter, we should pick the **largest possible numbers** that satisfy this condition.
Thus, sorting helps us check from largest to smallest triplets.

---

**Approach**

1. Sort the array in ascending order.
2. Start from the end (largest numbers).
3. For each triplet `(nums[i-2], nums[i-1], nums[i])`:
   - If `nums[i-2] + nums[i-1] > nums[i]`, return their sum.
   - Otherwise, move leftward.
4. If no valid triangle found, return `0`.

---

**Complexity**

- **Time Complexity:** `O(n log n)` (sorting dominates).
- **Space Complexity:** `O(1)` (in-place sorting, constant extra space).

---

_Explanation source: [original post](https://leetcode.com/problems/largest-perimeter-triangle/solutions/7229903/)_

```java
import java.util.*;

public class Solution0976_LargestPerimeterTriangle_Approach3 {
    public int largestPerimeter(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        
        for (int i = n - 1; i >= 2; i--) {
            int a = nums[i - 2];
            int b = nums[i - 1];
            int c = nums[i];
            if (a + b > c) {
                return a + b + c;
            }
        }
        return 0;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0976_LargestPerimeterTriangle_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0976_largest_perimeter_triangle/java/Solution0976_LargestPerimeterTriangle_Approach1Test.java)
- [`Solution0976_LargestPerimeterTriangle_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0976_largest_perimeter_triangle/java/Solution0976_LargestPerimeterTriangle_Approach2Test.java)
- [`Solution0976_LargestPerimeterTriangle_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0976_largest_perimeter_triangle/java/Solution0976_LargestPerimeterTriangle_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
