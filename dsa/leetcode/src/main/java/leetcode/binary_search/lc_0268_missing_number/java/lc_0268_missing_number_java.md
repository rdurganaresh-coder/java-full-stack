<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #268 — Missing Number

### *Binary Search · Array, Hash Table, Math, Binary Search, Bit Manipulation, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#268** | 🟢 Easy | Array, Hash Table, Math, Binary Search, Bit Manipulation, Sorting | [`Solution0268_MissingNumber_Approach1.java`](./Solution0268_MissingNumber_Approach1.java) · [`Solution0268_MissingNumber_Approach2.java`](./Solution0268_MissingNumber_Approach2.java) | [Open Problem](https://leetcode.com/problems/missing-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array `nums` containing `n` distinct numbers in the range `[0, n]`, return _the only number in the range that is missing from the array._

**Example 1:**

**Input:** nums = [3,0,1]

**Output:** 2

**Explanation:**

`n = 3` since there are 3 numbers, so all numbers are in the range `[0,3]`. 2 is the missing number in the range since it does not appear in `nums`.

**Example 2:**

**Input:** nums = [0,1]

**Output:** 2

**Explanation:**

`n = 2` since there are 2 numbers, so all numbers are in the range `[0,2]`. 2 is the missing number in the range since it does not appear in `nums`.

**Example 3:**

**Input:** nums = [9,6,4,2,3,5,7,0,1]

**Output:** 8

**Explanation:**

`n = 9` since there are 9 numbers, so all numbers are in the range `[0,9]`. 8 is the missing number in the range since it does not appear in `nums`.

**Constraints:**

  * `n == nums.length`
  * `1 <= n <= 10^4`
  * `0 <= nums[i] <= n`
  * All the numbers of `nums` are **unique**.



**Follow up:** Could you implement a solution using only `O(1)` extra space complexity and `O(n)` runtime complexity?

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Using index numbers — [`Solution0268_MissingNumber_Approach1.java`](./Solution0268_MissingNumber_Approach1.java)

#### 📝 Explanation

**Intuition**

Please be careful not to lose the numbers.

---

**Solution Video**

**[⭐️ 268. Missing Number video is available from here](https://youtu.be/jVn0ZPzfAGk)**

Thank you for your support!

---

**Approach**

We know that index numbers go from `0` to `n - 1`, so seems like we can use index numbers to find a missing number, because we know that we have a missing number between `0` to `n`.

---

⭐️ Points

Subtract the current number from its corresponding index number

`i` is index number

---

Let's see one by one.

Now we get `-1`, but we know that missing number is `2`.

**Why this happened?**

That's because we forgot to add `3`. index numbers go from `0` to `n - 1` which means from `0` to `2`. But in this case `n` is `3`, so we should add `3` to `res`.

**How can we get 3?**

It's simple. That is length of input array, so in the solution code, we initialize `res` with length of input array, so that we can get right answer after we finish iteration.

Easy!😆

Let's see solution codes and step by step algorithm!

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by step algorithm**

1. **Initialize `res` to the length of the `nums` array**:

   Here, `res` is initialized to the length of the `nums` array. This will serve as the initial value of the result.

2. **Iterate through the array `nums`**:

   This loop iterates through each index `i` of the `nums` array.

3. **Update `res`**:

   For each iteration, `res` is updated by adding the difference between the current index `i` and the value `nums[i]`. This essentially accumulates the differences between the indices and the corresponding numbers in the array.

4. **Return `res`**:

   Finally, the function returns the accumulated result `res`, which will represent the missing number.

Let's understand how this works:
- Initially, `res` is set to the length of the array.
- As we iterate through the array, for each index `i`, we subtract the number at that index from `i`.
- Since the array should ideally contain numbers from `0` to `n`, the accumulated value of `res` should represent the missing number after the loop completes.

---

Thank you for reading my post.

---

**Next Question**

**[⭐️ 69. Sqrt(x) video is available from here](https://youtu.be/NNRbTYhgBjA)**

_Explanation source: [original post](https://leetcode.com/problems/missing-number/solutions/6743865/)_

```java
import java.util.*;

public class Solution0268_MissingNumber_Approach1 {
    public int missingNumber(int[] nums) {
        int res = nums.length;
        
        for (int i = 0; i < nums.length; i++) {
            res += i - nums[i];
        }
        
        return res;       
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0268_MissingNumber_Approach2.java`](./Solution0268_MissingNumber_Approach2.java)

```java
import java.util.*;

public class Solution0268_MissingNumber_Approach2 {

    public int missingNumber(int[] nums) {
        int sum = 0;
        int total = nums.length * (nums.length + 1) / 2;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
        }
        return total - sum;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0268_MissingNumber_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0268_missing_number/java/Solution0268_MissingNumber_Approach1Test.java)
- [`Solution0268_MissingNumber_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0268_missing_number/java/Solution0268_MissingNumber_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
