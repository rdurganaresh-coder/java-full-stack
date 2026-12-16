<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1414 — Find the Minimum Number of Fibonacci Numbers Whose Sum Is K

### *Bit Manipulation & Math · Math, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1414** | 🟡 Medium | Math, Greedy | [`Solution1414_FindTheMinimumNumberOfFibonacciNumbersWhoseSumIsK_Approach1.java`](./Solution1414_FindTheMinimumNumberOfFibonacciNumbersWhoseSumIsK_Approach1.java) · [`Solution1414_FindTheMinimumNumberOfFibonacciNumbersWhoseSumIsK_Approach2.java`](./Solution1414_FindTheMinimumNumberOfFibonacciNumbersWhoseSumIsK_Approach2.java) | [Open Problem](https://leetcode.com/problems/find-the-minimum-number-of-fibonacci-numbers-whose-sum-is-k/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer `k`, _return the minimum number of Fibonacci numbers whose sum is equal to_`k`. The same Fibonacci number can be used multiple times.

The Fibonacci numbers are defined as:

  * `F_1 = 1`
  * `F_2 = 1`
  * `F_n = F_n-1 + F_n-2` for `n > 2.`

It is guaranteed that for the given constraints we can always find such Fibonacci numbers that sum up to `k`. 

**Example 1:**
    
    
    **Input:** k = 7
    **Output:** 2 
    **Explanation:** The Fibonacci numbers are: 1, 1, 2, 3, 5, 8, 13, ... 
    For k = 7 we can use 2 + 5 = 7.

**Example 2:**
    
    
    **Input:** k = 10
    **Output:** 2 
    **Explanation:** For k = 10 we can use 2 + 8 = 10.
    

**Example 3:**
    
    
    **Input:** k = 19
    **Output:** 3 
    **Explanation:** For k = 19 we can use 1 + 5 + 13 = 19.
    

**Constraints:**

  * `1 <= k <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: EASIEST SOLUTION FOR BEGINNERS — [`Solution1414_FindTheMinimumNumberOfFibonacciNumbersWhoseSumIsK_Approach1.java`](./Solution1414_FindTheMinimumNumberOfFibonacciNumbersWhoseSumIsK_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
O(log k)
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(log k)

_Explanation source: [original post](https://leetcode.com/problems/find-the-minimum-number-of-fibonacci-numbers-whose-sum-is-k/solutions/8503860/)_

```java
import java.util.*;

public class Solution1414_FindTheMinimumNumberOfFibonacciNumbersWhoseSumIsK_Approach1 {
    public int findMinFibonacciNumbers(int k) {
        if(k == 1) return 1;
        int f1 = 1, f2 = 1;
        List<Integer> list = new ArrayList<>();
        list.add(1);
        while(f2 < k) {
            int nx = f1 + f2;
            f1 = f2;
            f2 = nx;
            list.add(nx);
        }
        int res = 0;
        for(int i = list.size() - 1; i >= 0 && k > 0; i--) {
            if(list.get(i) <= k) { // we dont need while loop because when we can subtract F fibonacci number from k (k = k - F) then k is always small then the current F 
                k -= list.get(i);
                res++;
            }
        }
        return res;
    }
}
```

### 💡 Approach 2: 1414. Find the Minimum Number of Fibonacci Numbers Whose Sum Is K — [`Solution1414_FindTheMinimumNumberOfFibonacciNumbersWhoseSumIsK_Approach2.java`](./Solution1414_FindTheMinimumNumberOfFibonacciNumbersWhoseSumIsK_Approach2.java)

#### 📝 Explanation

**Intuition**

The problem requires us to find the **minimum number of Fibonacci numbers** that sum up to `k`.
Instead of using a dynamic programming approach, we can utilize a **greedy algorithm**:
1. **Larger Fibonacci numbers reduce `k` faster** while keeping the count minimal.
2. **Always subtract the largest possible Fibonacci number** to reach `k` in the fewest steps.

---

**Approach**

1. **Generate Fibonacci Numbers**
   - Create a list of Fibonacci numbers up to `k` to ensure we have all possible values available.
   - Use `List<Integer>` to store Fibonacci numbers dynamically.

2. **Find the largest Fibonacci number ≤ `k` (Greedy Approach)**
   - Use **binary search** (`Collections.binarySearch()`) to efficiently find the closest Fibonacci number.
   - If an exact match is not found, use `-position - 2` to get the largest Fibonacci number smaller than `k`.

3. **Subtract & Repeat Until `k == 0`**
   - Subtract the chosen Fibonacci number from `k`.
   - Increment the count of Fibonacci numbers used.
   - Repeat until `k` reaches zero.

---

**Complexity Analysis**

1. **Generating Fibonacci numbers** → \($$O(\log k)$$\)
   - Fibonacci numbers grow exponentially, so the number of Fibonacci numbers up to `k` is around \($$O(\log k)$$\).

2. **Binary Search for each subtraction** → \($$O(\log \log k)$$\)
   - Each search in the Fibonacci list takes \($$O(\log \log k)$$\) (since the list size is \($$O(\log k)$$\)).

3. **Subtraction steps** → \($$O(\log k)$$\)
   - Since we are using the largest possible Fibonacci number at each step, the number of subtractions is at most \($$O(\log k)$$\).

**Overall Complexity: \(O(log k + log(log k)\) ≈ \($$O(\log k)$$\)**

This makes the solution highly efficient for large values of `k`.

_Explanation source: [original post](https://leetcode.com/problems/find-the-minimum-number-of-fibonacci-numbers-whose-sum-is-k/solutions/6573238/)_

```java
import java.util.*;

public class Solution1414_FindTheMinimumNumberOfFibonacciNumbersWhoseSumIsK_Approach2 {
    public int findMinFibonacciNumbers(int k) {
        List<Integer> fibonacci = new ArrayList<>();
        fibonacci.add(1);
        fibonacci.add(1);
        int length = 2;

        for (; fibonacci.get(length - 1) <= k; length++) fibonacci.add(fibonacci.get(length - 1) + fibonacci.get(length - 2));

        int count = 0;
        while (k > 0) {
            int position = Collections.binarySearch(fibonacci, k);
            if (position < 0) // Number not found
                position = -position - 2; // Closest number that is less than k
            k -= fibonacci.get(position);
            count++;
        }
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1414_FindTheMinimumNumberOfFibonacciNumbersWhoseSumIsK_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1414_find_the_minimum_number_of_fibonacci_numbers_whose_sum_is_k/java/Solution1414_FindTheMinimumNumberOfFibonacciNumbersWhoseSumIsK_Approach1Test.java)
- [`Solution1414_FindTheMinimumNumberOfFibonacciNumbersWhoseSumIsK_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1414_find_the_minimum_number_of_fibonacci_numbers_whose_sum_is_k/java/Solution1414_FindTheMinimumNumberOfFibonacciNumbersWhoseSumIsK_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
