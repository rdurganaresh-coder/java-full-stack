<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #3191 — Minimum Operations to Make Binary Array Elements Equal to One I

### *Stacks & Queues · Array, Bit Manipulation, Queue, Sliding Window, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3191** | 🟡 Medium | Array, Bit Manipulation, Queue, Sliding Window, Prefix Sum | [`Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach1.java`](./Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach1.java) · [`Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach2.java`](./Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach2.java) · [`Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach3.java`](./Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-operations-to-make-binary-array-elements-equal-to-one-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a binary array `nums`.

You can do the following operation on the array **any** number of times (possibly zero):

  * Choose **any** 3 **consecutive** elements from the array and **flip** **all** of them.



**Flipping** an element means changing its value from 0 to 1, and from 1 to 0.

Return the **minimum** number of operations required to make all elements in `nums` equal to 1. If it is impossible, return -1.

**Example 1:**

**Input:** nums = [0,1,1,1,0,0]

**Output:** 3

**Explanation:**  
We can do the following operations:

  * Choose the elements at indices 0, 1 and 2. The resulting array is `nums = [_**1**_ ,_**0**_ ,_**0**_ ,1,0,0]`.
  * Choose the elements at indices 1, 2 and 3. The resulting array is `nums = [1,_**1**_ ,_**1**_ ,**_0_** ,0,0]`.
  * Choose the elements at indices 3, 4 and 5. The resulting array is `nums = [1,1,1,**_1_** ,_**1**_ ,_**1**_]`.



**Example 2:**

**Input:** nums = [0,1,1,1]

**Output:** -1

**Explanation:**  
It is impossible to make all elements equal to 1.

**Constraints:**

  * `3 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach1.java`](./Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**SUPPORT BY UPVOTING THE POST ⬆️**

**Intuition**

This approach uses a `simple greedy algorithm` that works by flipping any 0 we encounter as we iterate through the array from left to right. The key insight is that once we've processed index `i`, we never need to revisit it - either it's already 1, or we've just flipped it to 1.

**Approach**

1. Iterate through the array from index 0 to `n-3` (inclusive).
2. Whenever we encounter a 0, flip that element and the next two elements (using XOR operation).
3. Count each flip operation.
4. After processing, check if the last two elements are both 1:
    - If yes, return the count of operations.
    - If not, return -1 (it's impossible to make all elements 1).

This works because any valid solution must leave the last two elements as 1s. If they're not both 1 after our greedy process, no solution exists.
**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-binary-array-elements-equal-to-one-i/solutions/6553332/)_

```java
import java.util.*;

public class Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach1 {

    public int minOperations(int[] nums) {
        Deque<Integer> flipQueue = new ArrayDeque<>();
        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            while (!flipQueue.isEmpty() && i > flipQueue.peekFirst() + 2) {
                flipQueue.pollFirst();
            }

            if ((nums[i] + flipQueue.size()) % 2 == 0) {
                if (i + 2 >= nums.length) {
                    return -1;
                }
                count++;
                flipQueue.offerLast(i);
            }
        }

        return count;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach2.java`](./Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach2.java)

```java
import java.util.*;

public class Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach2 {

    public int minOperations(int[] nums) {
        int count = 0;
        for (int i = 2; i < nums.length; i++) {
            if (nums[i - 2] == 0) {
                count++;
                nums[i - 2] = nums[i - 2] ^ 1;
                nums[i - 1] = nums[i - 1] ^ 1;
                nums[i] = nums[i] ^ 1;
            }
        }
        int sum = 0;
        for (int num : nums) sum += num;
        if (sum == nums.length) return count;
        return -1;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach3.java`](./Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach3.java)

```java
import java.util.*;

public class Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach3 {

    public int minOperations(int[] nums) {
        int n = nums.length;
        int count = 0;
        for (int i = 0; i <= n - 3; i++) {
            if (nums[i] == 0) {
                nums[i] = 1;
                nums[i + 1] = nums[i + 1] == 0 ? 1 : 0;
                nums[i + 2] = nums[i + 2] == 0 ? 1 : 0;
                count++;
            }
        }

        if (nums[n - 2] == 0 || nums[n - 1] == 0) return -1;
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_3191_minimum_operations_to_make_binary_array_elements_equal_to_one/java/Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach1Test.java)
- [`Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_3191_minimum_operations_to_make_binary_array_elements_equal_to_one/java/Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach2Test.java)
- [`Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_3191_minimum_operations_to_make_binary_array_elements_equal_to_one/java/Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
