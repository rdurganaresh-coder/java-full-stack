<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1005 — Maximize Sum Of Array After K Negations

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1005** | 🟢 Easy | Array, Greedy, Sorting | [`Solution1005_MaximizeSumOfArrayAfterKNegations.java`](./Solution1005_MaximizeSumOfArrayAfterKNegations.java) | [Open Problem](https://leetcode.com/problems/maximize-sum-of-array-after-k-negations/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums` and an integer `k`, modify the array in the following way:

  * choose an index `i` and replace `nums[i]` with `-nums[i]`.



You should apply this process exactly `k` times. You may choose the same index `i` multiple times.

Return _the largest possible sum of the array after modifying it in this way_.

**Example 1:**
    
    
    **Input:** nums = [4,2,3], k = 1
    **Output:** 5
    **Explanation:** Choose index 1 and nums becomes [4,-2,3].
    

**Example 2:**
    
    
    **Input:** nums = [3,-1,0,2], k = 3
    **Output:** 6
    **Explanation:** Choose indices (1, 2, 2) and nums becomes [3,1,0,2].
    

**Example 3:**
    
    
    **Input:** nums = [2,-3,-1,5,-4], k = 2
    **Output:** 13
    **Explanation:** Choose indices (1, 4) and nums becomes [2,3,-1,5,4].
    

**Constraints:**

  * `1 <= nums.length <= 10^4`
  * `-100 <= nums[i] <= 100`
  * `1 <= k <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: 🍵 Chill Explanation || Simple & Easy || Java | C++ | Python — [`Solution1005_MaximizeSumOfArrayAfterKNegations.java`](./Solution1005_MaximizeSumOfArrayAfterKNegations.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Soch lo tumhare paas ek array hai numbers ka, aur ek magic trick (k operations).
Ek operation matlab: kisi ek number ka sign ulta kar sakte ho (+ ko – ya – ko +).

Ab goal hai:
👉 Array ka sum ko maximum banana after k negations.

Ab kaise karein? Chalo kr k dekhte h 😎

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Sort karna hai numbers ko — but normal nahi, balki absolute value ke descending order mein.
Matlab sabse bada number magnitude wise pehle aayega.

   Kyun?
→ Taaki last mein sabse chhota absolute number bache (agar k odd reh gaya to wahi flip karenge).

2. Ab ek loop chalao:

    Agar number negative hai aur k > 0 hai → use positive bana do, aur k--.

   Warna number jaisa hai vaisa hi le lo.

3. Loop ke baad, agar k odd bacha → matlab ek aur flip karna hoga, toh sabse chhota absolute number ko ulta kar do.

4. Sum return kar do → max sum mil jaayega. ✅

👉 Bas itna hi tha. Chill style mein simple logic:

    1. Pehle bade absolute values ko bachao.

    2. Negative ko positive banao.

    3. Agar odd k bacha, last mein sabse chhote ko flip kardo.

**Complexity**

- Time complexity: O(n log n) (sort ki wajah se)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1) (in-place operations)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximize-sum-of-array-after-k-negations/solutions/7126393/)_

```java
import java.util.*;

public class Solution1005_MaximizeSumOfArrayAfterKNegations {
    public int largestSumAfterKNegations(int[] nums, int k) {
        Integer[] arr = Arrays.stream(nums).boxed().toArray(Integer[]::new);
        Arrays.sort(arr, (a, b) -> Math.abs(b) - Math.abs(a));
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0 && k > 0) {
                arr[i] = -arr[i];
                k--;
            }
            sum += arr[i];
        }
        if (k % 2 == 1) {
            sum -= 2 * Math.abs(arr[arr.length - 1]);
        }
        return sum;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1005_MaximizeSumOfArrayAfterKNegationsTest.java`](../../../../../../test/java/leetcode/arrays/lc_1005_maximize_sum_of_array_after_k_negations/java/Solution1005_MaximizeSumOfArrayAfterKNegationsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
