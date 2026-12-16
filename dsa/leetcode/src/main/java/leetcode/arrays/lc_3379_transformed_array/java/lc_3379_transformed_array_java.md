<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3379 — Transformed Array

### *Arrays, Hashing & Greedy · Array, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3379** | 🟢 Easy | Array, Simulation | [`Solution3379_TransformedArray_Approach1.java`](./Solution3379_TransformedArray_Approach1.java) · [`Solution3379_TransformedArray_Approach2.java`](./Solution3379_TransformedArray_Approach2.java) · [`Solution3379_TransformedArray_Approach3.java`](./Solution3379_TransformedArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/transformed-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` that represents a circular array. Your task is to create a new array `result` of the **same** size, following these rules:

For each index `i` (where `0 <= i < nums.length`), perform the following **independent** actions: 

  * If `nums[i] > 0`: Start at index `i` and move `nums[i]` steps to the **right** in the circular array. Set `result[i]` to the value at the index where you land.
  * If `nums[i] < 0`: Start at index `i` and move `abs(nums[i])` steps to the **left** in the circular array. Set `result[i]` to the value at the index where you land.
  * If `nums[i] == 0`: Set `result[i]` to `nums[i]`.



Return the new array `result`.

**Note:** Since `nums` is circular, moving past the last element wraps around to the beginning, and moving before the first element wraps back to the end.

**Example 1:**

**Input:** nums = [3,-2,1,1]

**Output:** [1,1,1,3]

**Explanation:**

  * For `nums[0]` that is equal to 3, If we move 3 steps to right, we reach `nums[3]`. So `result[0]` should be 1.
  * For `nums[1]` that is equal to -2, If we move 2 steps to left, we reach `nums[3]`. So `result[1]` should be 1.
  * For `nums[2]` that is equal to 1, If we move 1 step to right, we reach `nums[3]`. So `result[2]` should be 1.
  * For `nums[3]` that is equal to 1, If we move 1 step to right, we reach `nums[0]`. So `result[3]` should be 3.



**Example 2:**

**Input:** nums = [-1,4,-1]

**Output:** [-1,-1,4]

**Explanation:**

  * For `nums[0]` that is equal to -1, If we move 1 step to left, we reach `nums[2]`. So `result[0]` should be -1.
  * For `nums[1]` that is equal to 4, If we move 4 steps to right, we reach `nums[2]`. So `result[1]` should be -1.
  * For `nums[2]` that is equal to -1, If we move 1 step to left, we reach `nums[1]`. So `result[2]` should be 4.



**Constraints:**

  * `1 <= nums.length <= 100`
  * `-100 <= nums[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3379_TransformedArray_Approach1.java`](./Solution3379_TransformedArray_Approach1.java)

```java
import java.util.*;

public class Solution3379_TransformedArray_Approach1 {

    public int[] constructTransformedArray(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        for (int i = 0; i < n; i++) {
            res[i] = nums[(((i + nums[i]) % n) + n) % n];
        }
        return res;
    }
}
```

### 💡 Approach 2: Step by Step 🦉 — [`Solution3379_TransformedArray_Approach2.java`](./Solution3379_TransformedArray_Approach2.java)

#### 📝 Explanation

**The problem sounds confusing at first.**

**What the problem is asking**

Given $nums$ of length $n$ generate array $result$, also of length $n$, where:
For each position $i$, we find position $j$, where $j$ is basically the end destination if we move $nums[i]$ units away from position $i$ in a circular array indexed from $0$ to $n-1$, and we set $result[i]=nums[j]$.

**The Array is Circular**

From index $i$, if you move $nums[i]$ steps, the “raw” landing spot is $i + nums[i]$.

The only problem is that $i + nums[i]$ might fall outside $0$...$(n-1)$.

**The modulo**

To bring it back onto the circle, we *“wrap”* it: every time you move $n$(or $-n$) steps, you’re back where you started. So we only care about the remainder after dividing by $n$ - but that is just a modulo operation!

So the from position $i$ landing index $j$ is:

In Java/C++ you just add the normalization so it never stays negative:

**If you haven't encountered modulo**

Here is a little excercises that is strongly related to modulo.

*If it’s currently **3 PM** and someone asks what time it will be $49$ hours from now, you’d say:*
After $24$ hours, it will be **3 PM** again. After $48$ hours ($2 * 24$), it will still be **3 PM**. One more hour after that makes it **4 PM** (in the same time zone).

Now let’s look at a slightly more complicated example:
*If it’s currently **3 PM**, what time will it be after $58$ hours?*
Using the same idea, after $48$ hours $(2 * 24)$ it will still be **3 PM**. So we only need to add the remaining $58 − 48 = 10$ hours.

Adding $10$ hours to **3 PM** doesn’t give “**13 PM**” - we wrap around a 12-hour clock. Instead it gives **1 AM**.

_Explanation source: [original post](https://leetcode.com/problems/transformed-array/solutions/7553311/)_

```java
import java.util.*;

public class Solution3379_TransformedArray_Approach2 {
    public int[] constructTransformedArray(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        for(int i = 0; i < n; i ++){
            result[i] = nums[((i + nums[i]) % n + n) % n];
        }
        return result;
    }
}
```

### 💡 Approach 3: O(n) One Pass Solution || Circular Array Logic || Beginner Friendly || 10 Languages — [`Solution3379_TransformedArray_Approach3.java`](./Solution3379_TransformedArray_Approach3.java)

#### 📝 Explanation

[toc]

**Intuition**

The problem asks us to transform an array based on circular movement. My first thought is that finding the correct element for any index `i` is purely a math problem. We need to jump `nums[i]` steps from `i`. Since the array is circular, this is a classic application of modular arithmetic. The main challenge is simply handling negative numbers correctly so that we wrap around to the end of the array instead of accessing a negative index.

**Approach**

1.  **Initialize Result Array:** Create a new array `ans` of the same size `n` as the input.
2.  **Iterate:** Loop through every index `i` from `0` to `n-1`.
3.  **Calculate Circular Index:**
    * The target position is mathematically `i + nums[i]`.
    * In many languages (like Java, C++, C#), the `%` operator preserves the sign of the dividend (e.g., `-2 % 5 = -2`).
    * To ensure we always get a valid positive index, we use the standard formula: `((target % n) + n) % n`.
    * This formula handles both positive shifts (wrapping from end to start) and negative shifts (wrapping from start to end) correctly.
4.  **Assign:** Set `ans[i]` to the value of `nums` at this calculated index.

**Complexity**

- Time complexity: $$O(n)$$
  We iterate through the array exactly once, performing constant-time mathematical operations for each element.

- Space complexity: $$O(n)$$
  We use an additional array of size `n` to store the result.

_Explanation source: [original post](https://leetcode.com/problems/transformed-array/solutions/7553493/)_

```java
import java.util.*;

public class Solution3379_TransformedArray_Approach3 {
    public int[] constructTransformedArray(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        for (int i = 0; i < n; i++) {
            ans[i] = nums[((i + nums[i]) % n + n) % n];
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3379_TransformedArray_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3379_transformed_array/java/Solution3379_TransformedArray_Approach1Test.java)
- [`Solution3379_TransformedArray_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3379_transformed_array/java/Solution3379_TransformedArray_Approach2Test.java)
- [`Solution3379_TransformedArray_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3379_transformed_array/java/Solution3379_TransformedArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
