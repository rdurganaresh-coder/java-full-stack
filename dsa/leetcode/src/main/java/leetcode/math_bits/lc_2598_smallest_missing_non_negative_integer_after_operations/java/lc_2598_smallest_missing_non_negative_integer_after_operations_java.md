<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2598 — Smallest Missing Non-negative Integer After Operations

### *Bit Manipulation & Math · Array, Hash Table, Math, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2598** | 🟡 Medium | Array, Hash Table, Math, Greedy | [`Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach1.java`](./Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach1.java) · [`Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach2.java`](./Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach2.java) · [`Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach3.java`](./Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach3.java) | [Open Problem](https://leetcode.com/problems/smallest-missing-non-negative-integer-after-operations/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` and an integer `value`.

In one operation, you can add or subtract `value` from any element of `nums`.

  * For example, if `nums = [1,2,3]` and `value = 2`, you can choose to subtract `value` from `nums[0]` to make `nums = [-1,2,3]`.



The MEX (minimum excluded) of an array is the smallest missing **non-negative** integer in it.

  * For example, the MEX of `[-1,2,3]` is `0` while the MEX of `[1,0,3]` is `2`.



Return _the maximum MEX of_`nums` _after applying the mentioned operation**any number of times**_.

**Example 1:**
    
    
    **Input:** nums = [1,-10,7,13,6,8], value = 5
    **Output:** 4
    **Explanation:** One can achieve this result by applying the following operations:
    - Add value to nums[1] twice to make nums = [1,**_0_** ,7,13,6,8]
    - Subtract value from nums[2] once to make nums = [1,0,**_2_** ,13,6,8]
    - Subtract value from nums[3] twice to make nums = [1,0,2,**_3_** ,6,8]
    The MEX of nums is 4. It can be shown that 4 is the maximum MEX we can achieve.
    

**Example 2:**
    
    
    **Input:** nums = [1,-10,7,13,6,8], value = 7
    **Output:** 2
    **Explanation:** One can achieve this result by applying the following operation:
    - subtract value from nums[2] once to make nums = [1,-10,_**0**_ ,13,6,8]
    The MEX of nums is 2. It can be shown that 2 is the maximum MEX we can achieve.
    

**Constraints:**

  * `1 <= nums.length, value <= 10^5`
  * `-10^9 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach1.java`](./Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach1.java)

```java
import java.util.*;

public class Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach1 {

    public int findSmallestInteger(int[] nums, int value) {
        int[] mp = new int[value];
        for (int x : nums) {
            int v = ((x % value) + value) % value;
            mp[v]++;
        }
        int mex = 0;
        while (mp[mex % value] > 0) {
            mp[mex % value]--;
            mex++;
        }
        return mex;
    }
}
```

### 💡 Approach 2: Short & Clear Explanation |✅With Images [C++/Python/Java] — [`Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach2.java`](./Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach2.java)

#### 📝 Explanation

**🚀 Using Greedy**

- For any number `v`, think of storing the remainders of elements of `nums` when divided by `v`.
- **For example :**

- **MEX is maximized** when we can form **all numbers** from 0 up to some point without gaps or any numbers missing in between.
- **For eg :** Mex for `[0, 1, 3] = 2`, while for `[0, 1, 2] = 3`.
- What we can do now is that, inorder to **maximize the mex**, the remainders when dividing numbers by `v` should ideally cover a **repeating cycle** from `0 to v - 1`,
- Like for `v = 3`, `remainders = [0, 1, 2, 0, 1, 2, 0...]` would give us the **largest mex** possible.
- You can try this out yourself, take the first `n` numbers and divide them by any number `x < n`, they will form a cycle from `0 to x - 1`.
- So what we can simply do here is that, after storing the remainders of `numbers % v`, we can find the **longest sequence** of `[0, 1, ... v - 1, 0, 1...]` possible and return that.
- This is done using the while loop at the end, which basically goes from `0 to v - 1` and the first time we hit an empty bucket, we stop as that's our mex.
- **Note For [C++/Java] :** While **calculating the remainder** we use,

- This is as the constraints state that for any number `x` in the array `nums`, `-1e9 <= x <= 1e9`, so incase `x` is **negative**, using `rem[x % value]` would try to access an element at a **negative index** in `rem`. So we ensure `x` being **positive** by that line.
---

**💻 Implementation**

---

_Explanation source: [original post](https://leetcode.com/problems/smallest-missing-non-negative-integer-after-operations/solutions/7278451/)_

```java
import java.util.*;

public class Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach2 {
    public int findSmallestInteger(int[] nums, int value) {
        int n = nums.length, res = 0;
        int[] rem = new int[value];
        for (int x : nums) {
            int r = ((x % value) + value) % value;
            rem[r]++;
        }
        while (rem[res % value]-- > 0) res++;
        return res;
    }
}
```

### 💡 Approach 3: 🧮 O(N) | 100% BEATS | C++ | JAVA | PYTHON | JAVASCRIPT | — [`Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach3.java`](./Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach3.java)

#### 📝 Explanation

**💡 Intuition**

The key idea is that adding or subtracting value any number of times doesn’t change a number’s remainder modulo value.
So, each number in nums can represent all integers that share the same remainder when divided by value.
We just need to track how many numbers exist for each remainder — then find the smallest integer we can’t form using those counts. 🚀

**🧩 Approach**

1. 🔢 Create an array remainderCount of size value to store the frequency of each remainder.

2. ➕ For each num in nums, compute its normalized remainder as
((num % value) + value) % value (this ensures the remainder is non-negative).

3. 📊 Increment the frequency of that remainder.

4. 🧠 Starting from result = 0, repeatedly check if there’s still a number available for the remainder result % value.

    - If yes, decrement that remainder’s count and increment result.

    - If no, result is the smallest non-negative integer that can’t be formed.

5. ✅ Return result.
**Complexity**

- **Time complexity : O(n) —** We process each element once and then increment result linearly until we find the answer.

- **Space complexity : O(value) —** We use an array of size value to track remainder counts.

_Explanation source: [original post](https://leetcode.com/problems/smallest-missing-non-negative-integer-after-operations/solutions/7278429/)_

```java
import java.util.*;

public class Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach3 {
    public int findSmallestInteger(int[] nums, int value) {
        int[] remainderCount = new int[value];

        for (int num : nums) {
            int rem = ((num % value) + value) % value;
            remainderCount[rem]++;
        }

        int result = 0;
        while (remainderCount[result % value] > 0) {
            remainderCount[result % value]--;
            result++;
        }

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2598_smallest_missing_non_negative_integer_after_operations/java/Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach1Test.java)
- [`Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2598_smallest_missing_non_negative_integer_after_operations/java/Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach2Test.java)
- [`Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2598_smallest_missing_non_negative_integer_after_operations/java/Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
