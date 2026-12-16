<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2342 — Max Sum of a Pair With Equal Sum of Digits

### *Heaps & Priority Queues · Array, Hash Table, Sorting, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2342** | 🟡 Medium | Array, Hash Table, Sorting, Heap (Priority Queue) | [`Solution2342_MaxSumOfAPairWithEqualSumOfDigits_Approach1.java`](./Solution2342_MaxSumOfAPairWithEqualSumOfDigits_Approach1.java) · [`Solution2342_MaxSumOfAPairWithEqualSumOfDigits_Approach2.java`](./Solution2342_MaxSumOfAPairWithEqualSumOfDigits_Approach2.java) · [`Solution2342_MaxSumOfAPairWithEqualSumOfDigits_Approach3.java`](./Solution2342_MaxSumOfAPairWithEqualSumOfDigits_Approach3.java) | [Open Problem](https://leetcode.com/problems/max-sum-of-a-pair-with-equal-sum-of-digits/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array `nums` consisting of **positive** integers. You can choose two indices `i` and `j`, such that `i != j`, and the sum of digits of the number `nums[i]` is equal to that of `nums[j]`.

Return the **maximum** value of __`nums[i] + nums[j]`__ that you can obtain over all possible indices `i` and `j` that satisfy the conditions. If no such pair of indices exists, return -1.

**Example 1:**
    
    
    **Input:** nums = [18,43,36,13,7]
    **Output:** 54
    **Explanation:** The pairs (i, j) that satisfy the conditions are:
    - (0, 2), both numbers have a sum of digits equal to 9, and their sum is 18 + 36 = 54.
    - (1, 4), both numbers have a sum of digits equal to 7, and their sum is 43 + 7 = 50.
    So the maximum sum that we can obtain is 54.
    

**Example 2:**
    
    
    **Input:** nums = [10,12,19,14]
    **Output:** -1
    **Explanation:** There are no two numbers that satisfy the conditions, so we return -1.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2342_MaxSumOfAPairWithEqualSumOfDigits_Approach1.java`](./Solution2342_MaxSumOfAPairWithEqualSumOfDigits_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Youtube**

---

**🚀 **Beats 100% | 🔥 Efficient Grouping Approach 💡 | Easiest Solution Ever | Algorithm Explained**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

---

**💡 Problem Breakdown**

Given an array `nums` of positive integers, we need to find the maximum sum of two numbers such that the **sum of their digits is equal**. If no such pair exists, return `-1`.

---

**Example**

**Input**

**Output**

**Explanation**

| Step | Number | Sum of Digits | Max Value for This Sum Before | New Max Sum |
|------|--------|---------------|--------------------------------|-------------|
| 1️⃣  | 18     | 9             | 0                              | 18          |
| 2️⃣  | 43     | 7             | 0                              | 43          |
| 3️⃣  | 36     | 9             | 18                             | 54          |
| 4️⃣  | 13     | 4             | 0                              | 13          |
| 5️⃣  | 7      | 7             | 43                             | (no update) |

✅ **Final Result:** `54`

---

**📝 Game Plan**

1️⃣ **Sum of Digits Calculation:**
   - For each number, calculate its sum of digits using division and modulo operations.

2️⃣ **Track Maximum Values:**
   - Use an array of size 82 to store the largest number for each possible digit sum.
   - If a second number with the same digit sum is found, calculate their sum and update the maximum result if needed.

3️⃣ **Efficient Updates:**
   - Keep the maximum number for each sum of digits to avoid redundant calculations.

---

**🚀 Code Implementations**

**🟢 Java Solution**

**🟣 C++ Solution**

**🟡 Python 3 Solution**

**🟠 C Solution**

**🔵 JavaScript Solution**

---

**📊 Complexity Analysis**

- **Time Complexity:** $$O(n log m)$$ → We process each number once, and calculating the sum of digits for a number takes $$O(log m)$$, where $$m$$ is the largest number and $$n$$ is the size of the input array.
- **Space Complexity:** **O(1)** → The array used to store maximum values has a constant size of 82.

---

**💡 Why This Works Like Magic?**

✔️ **Efficient and Optimal:** No need to check every possible pair of numbers.
✔️ **Constant Space:** The space usage is minimal and doesn’t grow with input size.
✔️ **Handles Edge Cases Gracefully:** Works correctly for small arrays, duplicates, and single-element cases.

---

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

_Explanation source: [original post](https://leetcode.com/problems/max-sum-of-a-pair-with-equal-sum-of-digits/solutions/6410739/)_

```java
import java.util.*;

public class Solution2342_MaxSumOfAPairWithEqualSumOfDigits_Approach1 {

    // Helper function to compute the sum of digits of a number
    private int calculateDigitSum(int num) {
        int digitSum = 0;
        while (num > 0) {
            digitSum += num % 10;
            num /= 10;
        }
        return digitSum;
    }

    public int maximumSum(int[] nums) {
        Pair<Integer, Integer>[] digitSumPairs = new Pair[nums.length];

        // Store numbers with their digit sums as pairs
        for (int i = 0; i < nums.length; i++) {
            int digitSum = calculateDigitSum(nums[i]);
            digitSumPairs[i] = new Pair<>(digitSum, nums[i]);
        }

        // Sort based on digit sums, and if equal, by number value
        Arrays.sort(
            digitSumPairs,
            Comparator.comparing(Pair<Integer, Integer>::getKey).thenComparing(
                Pair<Integer, Integer>::getValue
            )
        );

        int maxPairSum = -1;

        // Iterate through the sorted array to find the maximum sum of pairs
        for (int index = 1; index < digitSumPairs.length; index++) {
            int currentDigitSum = digitSumPairs[index].getKey();
            int previousDigitSum = digitSumPairs[index - 1].getKey();

            // If two consecutive numbers have the same digit sum
            if (currentDigitSum == previousDigitSum) {
                int currentSum =
                    digitSumPairs[index].getValue() +
                    digitSumPairs[index - 1].getValue();
                maxPairSum = Math.max(maxPairSum, currentSum);
            }
        }

        return maxPairSum;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2342_MaxSumOfAPairWithEqualSumOfDigits_Approach2.java`](./Solution2342_MaxSumOfAPairWithEqualSumOfDigits_Approach2.java)

```java
import java.util.*;

public class Solution2342_MaxSumOfAPairWithEqualSumOfDigits_Approach2 {

    // Helper function to compute the sum of digits of a number
    private int calculateDigitSum(int num) {
        int digitSum = 0;
        while (num > 0) {
            digitSum += num % 10;
            num /= 10;
        }
        return digitSum;
    }

    public int maximumSum(int[] nums) {
        // Array to store a min heap for each possible digit sum (0 to 81)
        PriorityQueue<Integer>[] digitSumGroups = new PriorityQueue[82];
        for (int i = 0; i < 82; i++) {
            digitSumGroups[i] = new PriorityQueue<Integer>();
        }

        int maxPairSum = -1;

        // Group numbers by their digit sums, maintaining heap size of 2
        for (int number : nums) {
            int digitSum = calculateDigitSum(number);
            digitSumGroups[digitSum].add(number);

            // Keep only the top 2 largest numbers in the heap
            if (digitSumGroups[digitSum].size() > 2) {
                digitSumGroups[digitSum].poll(); // Remove the smallest element
            }
        }

        // Traverse the vector to find the maximum pair sum for each group
        for (PriorityQueue<Integer> minHeap : digitSumGroups) {
            if (minHeap.size() == 2) {
                int first = minHeap.poll();
                int second = minHeap.poll();
                maxPairSum = Math.max(maxPairSum, first + second);
            }
        }

        return maxPairSum;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2342_MaxSumOfAPairWithEqualSumOfDigits_Approach3.java`](./Solution2342_MaxSumOfAPairWithEqualSumOfDigits_Approach3.java)

```java
import java.util.*;

public class Solution2342_MaxSumOfAPairWithEqualSumOfDigits_Approach3 {

    public int maximumSum(int[] nums) {
        int result = -1;
        // Array to map digit sums to the largest element with that sum
        // (82 to cover all possible sums from 0 to 81)
        int[] digitMapping = new int[82];

        for (int element : nums) {
            int digitSum = 0;
            // Calculating digit sum
            for (int currValue = element; currValue != 0; currValue /= 10) {
                int currDigit = currValue % 10;
                digitSum += currDigit;
            }

            // Check if there is already an element with the same digit sum
            if (digitMapping[digitSum] > 0) {
                // Update the result if the sum of the current and mapped element is greater
                result = Math.max(result, digitMapping[digitSum] + element);
            }

            // Update the mapping to store the larger of the current or previous element for this digit sum
            digitMapping[digitSum] = Math.max(digitMapping[digitSum], element);
        }

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2342_MaxSumOfAPairWithEqualSumOfDigits_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_2342_max_sum_of_a_pair_with_equal_sum_of_digits/java/Solution2342_MaxSumOfAPairWithEqualSumOfDigits_Approach1Test.java)
- [`Solution2342_MaxSumOfAPairWithEqualSumOfDigits_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_2342_max_sum_of_a_pair_with_equal_sum_of_digits/java/Solution2342_MaxSumOfAPairWithEqualSumOfDigits_Approach2Test.java)
- [`Solution2342_MaxSumOfAPairWithEqualSumOfDigits_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_2342_max_sum_of_a_pair_with_equal_sum_of_digits/java/Solution2342_MaxSumOfAPairWithEqualSumOfDigits_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
