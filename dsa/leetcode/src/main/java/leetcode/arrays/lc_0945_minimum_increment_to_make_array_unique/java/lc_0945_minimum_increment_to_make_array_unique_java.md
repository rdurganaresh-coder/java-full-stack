<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #945 — Minimum Increment to Make Array Unique

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#945** | 🟡 Medium | Array, Greedy, Sorting, Counting | [`Solution0945_MinimumIncrementToMakeArrayUnique_Approach1.java`](./Solution0945_MinimumIncrementToMakeArrayUnique_Approach1.java) · [`Solution0945_MinimumIncrementToMakeArrayUnique_Approach2.java`](./Solution0945_MinimumIncrementToMakeArrayUnique_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-increment-to-make-array-unique/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`. In one move, you can pick an index `i` where `0 <= i < nums.length` and increment `nums[i]` by `1`.

Return _the minimum number of moves to make every value in_`nums` _**unique**_.

The test cases are generated so that the answer fits in a 32-bit integer.

**Example 1:**
    
    
    **Input:** nums = [1,2,2]
    **Output:** 1
    **Explanation:** After 1 move, the array could be [1, 2, 3].
    

**Example 2:**
    
    
    **Input:** nums = [3,2,1,2,1,7]
    **Output:** 6
    **Explanation:** After 6 moves, the array could be [3, 4, 1, 2, 5, 7].
    It can be shown that it is impossible for the array to have all unique values with 5 or less moves.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0945_MinimumIncrementToMakeArrayUnique_Approach1.java`](./Solution0945_MinimumIncrementToMakeArrayUnique_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**If u like the solution , please upvote it \uD83D\uDE0A**

---

**Intuition**

Sort to find the minimum increment needed to make it uniunique

---

**But why sorting ?**

1. When the array is sorted, any duplicate values will be adjacent. This allows us to easily identify and resolve conflicts by ensuring that each value is greater than the previous one.
2. In a sorted array, if nums[i] is not greater than nums[i-1], we know exactly how much to increment nums[i] to make it unique with minimal effort.

---

**Approach**

1. Sort the array
2. traverse from index 1 to the last
3. for each iteration find
    -  `if array[present_index] <= array[present_index - 1]`
            - Increase `count = count + array[present_index - 1] - array[present_index] + 1`
            - make `array[present_index] = array[present_index - 1] + 1`
    - else Do nothing and continue traversing
4. Return count value

---

**Complexity**

- Time complexity:`O(nlog(n))`

- Space complexity:`O(log(n))` (*for recursive calls*)

_Explanation source: [original post](https://leetcode.com/problems/minimum-increment-to-make-array-unique/solutions/5310028/)_

```java
import java.util.*;

public class Solution0945_MinimumIncrementToMakeArrayUnique_Approach1 {

    public int minIncrementForUnique(int[] nums) {
        int minIncrements = 0;

        Arrays.sort(nums);

        for (int i = 1; i < nums.length; i++) {
            // Ensure each element is greater than its previous
            if (nums[i] <= nums[i - 1]) {
                // Add the required increment to minIncrements
                int increment = nums[i - 1] + 1 - nums[i];
                minIncrements += increment;

                // Set the element to be greater than its previous
                nums[i] = nums[i - 1] + 1;
            }
        }

        return minIncrements;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0945_MinimumIncrementToMakeArrayUnique_Approach2.java`](./Solution0945_MinimumIncrementToMakeArrayUnique_Approach2.java)

```java
import java.util.*;

public class Solution0945_MinimumIncrementToMakeArrayUnique_Approach2 {

    public int minIncrementForUnique(int[] nums) {
        int n = nums.length;
        int max = 0;
        int minIncrements = 0;

        // Find maximum value in array to determine range of frequencyCount array
        for (int val : nums) {
            max = Math.max(max, val);
        }

        // Create a frequencyCount array to store the frequency of each value in nums
        int[] frequencyCount = new int[n + max];

        // Populate frequencyCount array with the frequency of each value in nums
        for (int val : nums) {
            frequencyCount[val]++;
        }

        // Iterate over the frequencyCount array to make all values unique
        for (int i = 0; i < frequencyCount.length; i++) {
            if (frequencyCount[i] <= 1) continue;

            // Determine excess occurrences, carry them over to the next value,
            // ensure single occurrence for current value, and update minIncrements.
            int duplicates = frequencyCount[i] - 1;
            frequencyCount[i + 1] += duplicates;
            frequencyCount[i] = 1;
            minIncrements += duplicates;
        }

        return minIncrements;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0945_MinimumIncrementToMakeArrayUnique_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0945_minimum_increment_to_make_array_unique/java/Solution0945_MinimumIncrementToMakeArrayUnique_Approach1Test.java)
- [`Solution0945_MinimumIncrementToMakeArrayUnique_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0945_minimum_increment_to_make_array_unique/java/Solution0945_MinimumIncrementToMakeArrayUnique_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
