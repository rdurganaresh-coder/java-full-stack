<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1643 — Kth Smallest Instructions

### *Dynamic Programming · Array, Math, Dynamic Programming, Combinatorics*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1643** | 🔴 Hard | Array, Math, Dynamic Programming, Combinatorics | [`Solution1643_KthSmallestInstructions_Approach1.java`](./Solution1643_KthSmallestInstructions_Approach1.java) · [`Solution1643_KthSmallestInstructions_Approach2.java`](./Solution1643_KthSmallestInstructions_Approach2.java) | [Open Problem](https://leetcode.com/problems/kth-smallest-instructions/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Bob is standing at cell `(0, 0)`, and he wants to reach `destination`: `(row, column)`. He can only travel **right** and **down**. You are going to help Bob by providing **instructions** for him to reach `destination`.

The **instructions** are represented as a string, where each character is either:

  * `'H'`, meaning move horizontally (go **right**), or
  * `'V'`, meaning move vertically (go **down**).



Multiple **instructions** will lead Bob to `destination`. For example, if `destination` is `(2, 3)`, both `"HHHVV"` and `"HVHVH"` are valid **instructions**.

However, Bob is very picky. Bob has a lucky number `k`, and he wants the `k^th` **lexicographically smallest instructions** that will lead him to `destination`. `k` is **1-indexed**.

Given an integer array `destination` and an integer `k`, return _the_`k^th` _**lexicographically smallest instructions** that will take Bob to _`destination`.

**Example 1:**

![](./images/lc_1643_kth_smallest_instructions_img1.png)
    
    
    **Input:** destination = [2,3], k = 1
    **Output:** "HHHVV"
    **Explanation:** All the instructions that reach (2, 3) in lexicographic order are as follows:
    ["HHHVV", "HHVHV", "HHVVH", "HVHHV", "HVHVH", "HVVHH", "VHHHV", "VHHVH", "VHVHH", "VVHHH"].
    

**Example 2:**

**![](./images/lc_1643_kth_smallest_instructions_img2.png)**
    
    
    **Input:** destination = [2,3], k = 2
    **Output:** "HHVHV"
    

**Example 3:**

**![](./images/lc_1643_kth_smallest_instructions_img3.png)**
    
    
    **Input:** destination = [2,3], k = 3
    **Output:** "HHVVH"
    

**Constraints:**

  * `destination.length == 2`
  * `1 <= row, column <= 15`
  * `1 <= k <= nCr(row + column, row)`, where `nCr(a, b)` denotes `a` choose `b`​​​​​.

---

## ☕ Java Solutions

### 💡 Approach 1: 100% Beats | Easy & Simple JAVA Solution — [`Solution1643_KthSmallestInstructions_Approach1.java`](./Solution1643_KthSmallestInstructions_Approach1.java)

#### 📝 Explanation

**Complexity**

- Time complexity:$$O((v+h)^2)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/kth-smallest-instructions/solutions/7539454/)_

```java
import java.util.*;

public class Solution1643_KthSmallestInstructions_Approach1 {
    public String kthSmallestPath(int[] destination, int k) {
        int v = destination[0];  // number of vertical moves needed
        int h = destination[1];  // number of horizontal moves needed
        int totalLen = v + h;    // total length of the path
        
        StringBuilder result = new StringBuilder();
        
        for (int i = 0; i < totalLen; i++) {
            // Calculate remaining positions to fill
            int remainingLen = totalLen - i - 1;
            
            if (h > 0) {  // if we can still go horizontal
                // Calculate number of combinations if we put 'H' here
                // This represents number of paths lexicographically smaller than putting 'V'
                long combinations = combination(remainingLen, v);
                
                if (combinations >= k) {
                    result.append('H');
                    h--;
                } else {
                    result.append('V');
                    v--;
                    k -= combinations;
                }
            } else {
                result.append('V');
                v--;
            }
        }
        
        return result.toString();
    }
    
    private long combination(int n, int r) {
        if (r > n) return 0;
        if (r == 0 || r == n) return 1;
        
        r = Math.min(r, n - r); // optimize by using the smaller value
        long result = 1;

        //nCr=n!/(r!*(n-r)!)=((n-1+1)*(n-2+1)*...(n-r+1))/r!
        
        for (int i = 1; i <= r; i++) {
            result *= (n - i + 1);
            result /= i;
        }     
        return result;
    }
}
```

### 💡 Approach 2: C++/Java] K-th Smallest Lexicographical Path | Combinatorics + Greedy | O(m+n) | Beats 100% — [`Solution1643_KthSmallestInstructions_Approach2.java`](./Solution1643_KthSmallestInstructions_Approach2.java)

#### 📝 Explanation

**Intuition**

We are asked to find the k-th lexicographically smallest path from the top-left corner to the bottom-right corner of a grid, where the path consists of horizontal (`H`) and vertical (`V`) moves.
Since the path string length is fixed (`rows + cols`) and consists only of `H` and `V`, this problem reduces to finding the k-th lexicographically smallest permutation of a multiset of characters.

**Approach**

- There are `rows` moves down (`V`) and `cols` moves right (`H`), so the total number of moves is `rows + cols`.
- If we put an `H` in the first position, then the number of possible paths starting with `H` is equal to the binomial coefficient `C(rows + cols - 1, cols - 1)` (choose remaining positions for `H`).
- If `k` is smaller than or equal to this count, the first character must be `H`. Otherwise, the first character is `V`, and we subtract this count from `k` and continue.
- We repeat this process until all moves are placed.

**Complexity**

- Time complexity:
  At each of the `rows + cols` steps, we compute one binomial coefficient in `O(min(r, n-r))`, but since the grid size is at most 30 (per constraints), this is effectively `O(n)` overall.
  General bound: **O(n²)** in worst case.

- Space complexity:
  We only store the output string and counters.
  **O(1)** auxiliary space.

_Explanation source: [original post](https://leetcode.com/problems/kth-smallest-instructions/solutions/7213818/)_

```java
import java.util.*;

public class Solution1643_KthSmallestInstructions_Approach2 {
    private long C(int n, int r) {
        if (r < 0 || r > n) return 0;
        long res = 1;
        r = Math.min(r, n - r);
        for (int i = 1; i <= r; i++) {
            res = res * (n - r + i) / i;
        }
        return res;
    }

    public String kthSmallestPath(int[] destination, int k) {
        int rows = destination[0];
        int cols = destination[1];
        int n = rows + cols;

        int cntH = cols, cntV = rows;
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {
            if (cntH > 0) {
                long num = C(n - i - 1, cntH - 1);
                if (k <= num) {
                    sb.append('H');
                    cntH--;
                } else {
                    sb.append('V');
                    k -= num;
                    cntV--;
                }
            } else {
                sb.append('V');
                cntV--;
            }
        }
        return sb.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1643_KthSmallestInstructions_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1643_kth_smallest_instructions/java/Solution1643_KthSmallestInstructions_Approach1Test.java)
- [`Solution1643_KthSmallestInstructions_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1643_kth_smallest_instructions/java/Solution1643_KthSmallestInstructions_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
