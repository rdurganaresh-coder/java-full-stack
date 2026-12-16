<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #907 — Sum of Subarray Minimums

### *Dynamic Programming · Array, Dynamic Programming, Stack, Monotonic Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#907** | 🟡 Medium | Array, Dynamic Programming, Stack, Monotonic Stack | [`Solution0907_SumOfSubarrayMinimums_Approach1.java`](./Solution0907_SumOfSubarrayMinimums_Approach1.java) · [`Solution0907_SumOfSubarrayMinimums_Approach2.java`](./Solution0907_SumOfSubarrayMinimums_Approach2.java) | [Open Problem](https://leetcode.com/problems/sum-of-subarray-minimums/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers arr, find the sum of `min(b)`, where `b` ranges over every (contiguous) subarray of `arr`. Since the answer may be large, return the answer **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** arr = [3,1,2,4]
    **Output:** 17
    **Explanation:** 
    Subarrays are [3], [1], [2], [4], [3,1], [1,2], [2,4], [3,1,2], [1,2,4], [3,1,2,4]. 
    Minimums are 3, 1, 2, 4, 1, 1, 2, 1, 1, 1.
    Sum is 17.
    

**Example 2:**
    
    
    **Input:** arr = [11,81,94,43,3]
    **Output:** 444
    

**Constraints:**

  * `1 <= arr.length <= 3 * 10^4`
  * `1 <= arr[i] <= 3 * 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Stack Solution — [`Solution0907_SumOfSubarrayMinimums_Approach1.java`](./Solution0907_SumOfSubarrayMinimums_Approach1.java)

#### 📝 Explanation

**Problem Statement**

Given an array `arr` of integers, you are tasked with finding the sum of the minimum values of all subarrays of `arr`. Since the result can be large, return it modulo `10^9 + 7`.

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Code Overview**

Now, let’s delve into the core logic.

---

**Step-by-Step Explanation**

**1. Monotonic Stack**

A monotonic stack is used to keep track of indices where the current value is smaller than the top of the stack. This helps efficiently find the closest smaller element to the left of a given index.

**2. Dynamic Programming Array `res`**

The array `res` stores the sum of minimums for subarrays ending at each index `i`. Using this, we avoid recalculating sums for overlapping subarrays.

**3. Key Observations**

- **Subarray Contributions**: For each element `arr[i]`, it acts as the minimum for all subarrays that start after the last smaller element and end at `i`.
- **Formula**: If `j` is the index of the last smaller element before `i`, then

  \[ res[i] = res[j] + (i - j) \times arr[i] \]

**4. Modular Arithmetic**

The sum of the array is taken modulo \(10^9 + 7\) to avoid overflow and adhere to constraints.

---

**Visualization**

**Example Input**

Input: `arr = [3, 1, 2, 4]`

**Step-by-Step Walkthrough**

1. **Initialization**: `stack = []`, `res = [0, 0, 0, 0]`

2. **Processing each element**:

   **Iteration 1 (`i = 0`)**:
   - `arr[i] = 3`
   - Stack is empty; `j = -1`
   - `res[0] = res[-1] + (0 - (-1)) \times 3 = 3`
   - Update: `stack = [0]`, `res = [3, 0, 0, 0]`

   **Iteration 2 (`i = 1`)**:
   - `arr[i] = 1`
   - Pop from stack: `arr[0] > arr[1]`
   - Stack is empty; `j = -1`
   - `res[1] = res[-1] + (1 - (-1)) \times 1 = 2`
   - Update: `stack = [1]`, `res = [3, 2, 0, 0]`

   **Iteration 3 (`i = 2`)**:
   - `arr[i] = 2`
   - Stack top: `arr[1] < arr[2]`; no pop
   - `j = 1`
   - `res[2] = res[1] + (2 - 1) \times 2 = 4`
   - Update: `stack = [1, 2]`, `res = [3, 2, 4, 0]`

   **Iteration 4 (`i = 3`)**:
   - `arr[i] = 4`
   - Stack top: `arr[2] < arr[3]`; no pop
   - `j = 2`
   - `res[3] = res[2] + (3 - 2) \times 4 = 8`
   - Update: `stack = [1, 2, 3]`, `res = [3, 2, 4, 8]`

3. **Final Result**:
   - Sum of `res = 3 + 2 + 4 + 8 = 17`
   - Return: `17 % (10^9 + 7) = 17`

---

**Visual Diagram**

| Index `i` | `arr[i]` | Last Smaller Index `j` | Contribution `(i - j) \times arr[i]` | Cumulative `res` |
|-----------|----------|-------------------------|---------------------------------------|------------------|
| 0         | 3        | -1                      | 3                                     | 3                |
| 1         | 1        | -1                      | 2                                     | 2                |
| 2         | 2        | 1                       | 2                                     | 4                |
| 3         | 4        | 2                       | 4                                     | 8                |

---

**Complexity Analysis**

1. **Time Complexity**:
   - Each element is pushed and popped from the stack at most once. Hence, \(O(n)\).

2. **Space Complexity**:
   - The stack stores indices, requiring \(O(n)\) space.

---

**Key Takeaways**

- The combination of a monotonic stack and dynamic programming simplifies what would otherwise be a computationally expensive problem.
- Visualizing contributions of each element to subarrays helps in understanding the formula intuitively.

This technique is not only efficient but also generalizes to similar problems involving subarray calculations.

⭐️ Other Tree Problem
**560 - Subarray Sum Equal to K**

_Explanation source: [original post](https://leetcode.com/problems/sum-of-subarray-minimums/solutions/6170446/)_

```java
import java.util.*;

public class Solution0907_SumOfSubarrayMinimums_Approach1 {
    public int sumSubarrayMins(int[] arr) {
        Stack<int[]> stack = new Stack<>();
        int[] res = new int[arr.length];
        
        for (int i = 0; i < arr.length; i++) {
            // use ">=" to deal with duplicate elements
            while (!stack.isEmpty() && stack.peek()[0] >= arr[i]) {
                stack.pop();
            }

            int j = stack.isEmpty() ? -1 : stack.peek()[1];
            res[i] = stack.isEmpty() ? arr[i] * (i + 1) : res[j] + arr[i] * (i - j);
            stack.push(new int[]{arr[i], i});
        }

        long MOD = (long) 1000000007;
        long ans = 0;

        for (int i = 0; i < arr.length; i++) {
            ans = (ans + (long) res[i]) % MOD;
        }
        return (int) ans;        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0907_SumOfSubarrayMinimums_Approach2.java`](./Solution0907_SumOfSubarrayMinimums_Approach2.java)

```java
import java.util.*;

/*-------------------------------
  Time Complexity: O(n)
  Space Complexity: O(n)
-------------------------------*/
public class Solution0907_SumOfSubarrayMinimums_Approach2 {
    public int sumSubarrayMins(int[] arr) {
        int MOD = 1000000007;
        int res = 0;
        int[] extendedArr = new int[arr.length + 2];

        for (int i = 0; i < arr.length; i++) {
            extendedArr[i + 1] = arr[i];
        }
        extendedArr[0] = Integer.MIN_VALUE;
        extendedArr[extendedArr.length - 1] = Integer.MIN_VALUE;

        Stack<int[]> stack = new Stack<>(); // (index, num)

        for (int i = 0; i < extendedArr.length; i++) {
            while (!stack.isEmpty() && extendedArr[i] < stack.peek()[1]) {
                int[] popped = stack.pop();
                int j = popped[0];
                int m = popped[1];
                int left = j - (stack.isEmpty() ? -1 : stack.peek()[0]);
                int right = i - j;
                res = (int) ((res + (long) m * left * right) % MOD);
            }
            stack.push(new int[] { i, extendedArr[i] });
        }

        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0907_SumOfSubarrayMinimums_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0907_sum_of_subarray_minimums/java/Solution0907_SumOfSubarrayMinimums_Approach1Test.java)
- [`Solution0907_SumOfSubarrayMinimums_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0907_sum_of_subarray_minimums/java/Solution0907_SumOfSubarrayMinimums_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
