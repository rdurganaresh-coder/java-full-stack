<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2554 — Maximum Number of Integers to Choose From a Range I

### *Binary Search · Array, Hash Table, Binary Search, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2554** | 🟡 Medium | Array, Hash Table, Binary Search, Greedy, Sorting | [`Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach1.java`](./Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach1.java) · [`Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach2.java`](./Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach2.java) · [`Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach3.java`](./Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-number-of-integers-to-choose-from-a-range-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `banned` and two integers `n` and `maxSum`. You are choosing some number of integers following the below rules:

  * The chosen integers have to be in the range `[1, n]`.
  * Each integer can be chosen **at most once**.
  * The chosen integers should not be in the array `banned`.
  * The sum of the chosen integers should not exceed `maxSum`.



Return _the**maximum** number of integers you can choose following the mentioned rules_.

**Example 1:**
    
    
    **Input:** banned = [1,6,5], n = 5, maxSum = 6
    **Output:** 2
    **Explanation:** You can choose the integers 2 and 4.
    2 and 4 are from the range [1, 5], both did not appear in banned, and their sum is 6, which did not exceed maxSum.
    

**Example 2:**
    
    
    **Input:** banned = [1,2,3,4,5,6,7], n = 8, maxSum = 1
    **Output:** 0
    **Explanation:** You cannot choose any integer while following the mentioned conditions.
    

**Example 3:**
    
    
    **Input:** banned = [11], n = 7, maxSum = 50
    **Output:** 7
    **Explanation:** You can choose the integers 1, 2, 3, 4, 5, 6, and 7.
    They are from the range [1, 7], all did not appear in banned, and their sum is 28, which did not exceed maxSum.
    

**Constraints:**

  * `1 <= banned.length <= 10^4`
  * `1 <= banned[i], n <= 10^4`
  * `1 <= maxSum <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach1.java`](./Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem requires us to count the maximum number of integers we can choose from 1 to n, excluding the banned numbers, such that their sum doesn\'t exceed maxSum.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Create an array arr to mark banned numbers.
2. Iterate through the banned array and mark those numbers in arr.
3. Iterate from 1 to n:
\t- Skip banned numbers.
\t- Add each non-banned number to the sum.
\t- If the sum exceeds maxSum, break the loop.
\t- Increment the count for each valid number.
4. Return the final count.

**Complexity**

- Time complexity: O(banned.length + n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(10001)  [ ~O(1) ]
We use a fixed-size array of 10001 elements, which is considered constant space.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-integers-to-choose-from-a-range-i/solutions/6117769/)_

```java
import java.util.*;

public class Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach1 {

    public int maxCount(int[] banned, int n, int maxSum) {
        // Sort banned array to enable binary search
        Arrays.sort(banned);

        int count = 0;

        // Try each number from 1 to n
        for (int num = 1; num <= n; num++) {
            // Skip if number is in banned array
            if (customBinarySearch(banned, num)) continue;

            maxSum -= num;

            // Break if sum exceeds our limit
            if (maxSum < 0) break;

            count++;
        }
        return count;
    }

    // Helper method to check if value exists in sorted array
    private boolean customBinarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) return true;

            if (arr[mid] > target) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return false;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach2.java`](./Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach2.java)

```java
import java.util.*;

public class Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach2 {

    public int maxCount(int[] banned, int n, int maxSum) {
        Arrays.sort(banned);

        int bannedIdx = 0, count = 0;

        // Check each number from 1 to n while sum is valid
        for (int num = 1; num <= n && maxSum >= 0; num++) {
            // Skip if current number is in banned array
            if (bannedIdx < banned.length && banned[bannedIdx] == num) {
                // Handle duplicate banned numbers
                while (bannedIdx < banned.length && banned[bannedIdx] == num) {
                    bannedIdx++;
                }
            } else {
                // Include current number if possible
                maxSum -= num;
                if (maxSum >= 0) {
                    count++;
                }
            }
        }
        return count;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach3.java`](./Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach3.java)

```java
import java.util.*;

public class Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach3 {

    public int maxCount(int[] banned, int n, int maxSum) {
        // Store banned numbers in HashSet
        Set<Integer> bannedSet = new HashSet<>();
        for (int num : banned) {
            bannedSet.add(num);
        }

        // Track count of valid numbers we can choose
        int count = 0;

        // Try each number from 1 to n
        for (int num = 1; num <= n; num++) {
            // Skip banned numbers
            if (bannedSet.contains(num)) continue;

            // Return if adding current number exceeds maxSum
            if (maxSum - num < 0) return count;

            // Include current number
            maxSum -= num;
            count++;
        }
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2554_maximum_number_of_integers_to_choose_from_a_range_i/java/Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach1Test.java)
- [`Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2554_maximum_number_of_integers_to_choose_from_a_range_i/java/Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach2Test.java)
- [`Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2554_maximum_number_of_integers_to_choose_from_a_range_i/java/Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
