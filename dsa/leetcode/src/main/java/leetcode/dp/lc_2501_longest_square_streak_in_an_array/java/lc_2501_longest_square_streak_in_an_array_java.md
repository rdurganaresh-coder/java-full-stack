<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2501 — Longest Square Streak in an Array

### *Dynamic Programming · Array, Hash Table, Binary Search, Dynamic Programming, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2501** | 🟡 Medium | Array, Hash Table, Binary Search, Dynamic Programming, Sorting | [`Solution2501_LongestSquareStreakInAnArray_Approach1.java`](./Solution2501_LongestSquareStreakInAnArray_Approach1.java) · [`Solution2501_LongestSquareStreakInAnArray_Approach2.java`](./Solution2501_LongestSquareStreakInAnArray_Approach2.java) · [`Solution2501_LongestSquareStreakInAnArray_Approach3.java`](./Solution2501_LongestSquareStreakInAnArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/longest-square-streak-in-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`. A subsequence of `nums` is called a **square streak** if:

  * The length of the subsequence is at least `2`, and
  * **after** sorting the subsequence, each element (except the first element) is the **square** of the previous number.



Return _the length of the**longest square streak** in _`nums` _, or return_`-1` _if there is no**square streak**._

A **subsequence** is an array that can be derived from another array by deleting some or no elements without changing the order of the remaining elements.

**Example 1:**
    
    
    **Input:** nums = [4,3,6,16,8,2]
    **Output:** 3
    **Explanation:** Choose the subsequence [4,16,2]. After sorting it, it becomes [2,4,16].
    - 4 = 2 * 2.
    - 16 = 4 * 4.
    Therefore, [4,16,2] is a square streak.
    It can be shown that every subsequence of length 4 is not a square streak.
    

**Example 2:**
    
    
    **Input:** nums = [2,3,5,6,7]
    **Output:** -1
    **Explanation:** There is no square streak in nums so return -1.
    

**Constraints:**

  * `2 <= nums.length <= 10^5`
  * `2 <= nums[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2501_LongestSquareStreakInAnArray_Approach1.java`](./Solution2501_LongestSquareStreakInAnArray_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The problem involves finding the longest "square streak" in a list of numbers, where each number in a streak is the square of the previous number. Observing the problem, one might realize that if we can store and reference each square root\'s streak length, we can build up streaks efficiently by iterating over a sorted list of numbers.

**Approach**

1. **Sort the Array**: Sorting the input list of numbers in ascending order ensures that smaller numbers and their squares appear before the larger squares in the list.
2. **Initialize a Map**: Use a map `mp` to keep track of the streak length for each number.
3. **Iterate Through Numbers**: For each number in the sorted list, calculate its integer square root.
   - If the number is a perfect square (i.e., the square of the square root equals the number) and the square root exists in the map, we can extend a streak.
   - Update the map entry for the current number to `mp[_sqrt] + 1` to indicate it\'s part of an extended streak.
4. **Track the Longest Streak**: Update the result with the maximum streak length found during the iteration.

Finally, return the result, which represents the longest square streak.

**Complexity**

- Time complexity:
  Sorting takes $$O(n \\log n)$$, and iterating over the list to calculate the square root and update the map takes $$O(n)$$, making the overall complexity $$O(n \\log n)$$.

- Space complexity:
  The map `mp` may store up to $$O(n)$$ entries (for each unique number in `nums`), giving a space complexity of $$O(n)$$.

**Code Breakdown**

- **Sorting**: Sorts the array in $$O(n \\log n)$$ to ensure that smaller squares are processed before larger ones.
- **Map Setup**: A map `mp` tracks the length of streaks associated with each number.
- **Square Check and Update**: For each number, we check if it\u2019s a perfect square and if its square root has a streak in the map, extending that streak if both conditions are met. Otherwise, we initialize a new streak.
- **Result Calculation**: The maximum streak length is updated continuously, so at the end, `res` contains the length of the longest square streak.

_Explanation source: [original post](https://leetcode.com/problems/longest-square-streak-in-an-array/solutions/5976360/)_

```java
import java.util.*;

public class Solution2501_LongestSquareStreakInAnArray_Approach1 {

    public int longestSquareStreak(int[] nums) {
        Arrays.sort(nums);
        // Set to keep track of numbers we've already processed
        Set<Integer> processedNumbers = new HashSet<>();
        int longestStreak = 0;

        // Iterate through each number in the sorted array
        for (int current : nums) {
            // Skip if we've already processed this number
            if (processedNumbers.contains(current)) continue;

            int streak = current;
            int streakLength = 1;

            // Continue the streak as long as we can find the square of the current number
            while (true) {
                // Break if the square would be larger than 10^5 (problem constraint)
                if ((long) streak * (long) streak > 1e5) break;
                // If we find the square, continue the streak
                if (binarySearch(nums, streak * streak)) {
                    streak *= streak;
                    processedNumbers.add(streak);
                    streakLength++;
                } else {
                    break;
                }
            }
            // Update the longest streak if necessary
            longestStreak = Math.max(longestStreak, streakLength);
        }

        // Return -1 if no valid streak found, otherwise return the longest streak
        return longestStreak < 2 ? -1 : longestStreak;
    }

    // Binary search helper function to efficiently find a value in the sorted array
    private boolean binarySearch(int[] nums, int target) {
        if (target < 0) return false;

        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) return true;
            if (nums[mid] > target) right = mid - 1;
            else left = mid + 1;
        }

        return false;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2501_LongestSquareStreakInAnArray_Approach2.java`](./Solution2501_LongestSquareStreakInAnArray_Approach2.java)

```java
import java.util.*;

public class Solution2501_LongestSquareStreakInAnArray_Approach2 {

    public int longestSquareStreak(int[] nums) {
        int longestStreak = 0;

        // Create a Set to store all unique numbers from the input array
        Set<Integer> uniqueNumbers = new HashSet<>();
        for (int num : nums) {
            uniqueNumbers.add(num);
        }

        // Iterate through each number in the input array
        for (int startNumber : nums) {
            int currentStreak = 0;
            long current = startNumber;

            // Continue the streak as long as we can find the next square in the set
            while (uniqueNumbers.contains((int) current)) {
                currentStreak++;

                // Break if the next square would be larger than 10^5 (problem constraint)
                if (current * current > 1e5) break;

                current *= current;
            }

            // Update the longest streak if necessary
            longestStreak = Math.max(longestStreak, currentStreak);
        }

        // Return -1 if no valid streak found, otherwise return the longest streak
        return longestStreak < 2 ? -1 : longestStreak;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2501_LongestSquareStreakInAnArray_Approach3.java`](./Solution2501_LongestSquareStreakInAnArray_Approach3.java)

```java
import java.util.*;

public class Solution2501_LongestSquareStreakInAnArray_Approach3 {

    public int longestSquareStreak(int[] nums) {
        // Map to store the length of square streak for each number
        Map<Integer, Integer> streakLengths = new HashMap<>();

        Arrays.sort(nums);

        for (int number : nums) {
            int root = (int) Math.sqrt(number);

            // Check if the number is a perfect square and its square root is in the map
            if (root * root == number && streakLengths.containsKey(root)) {
                // If so, extend the streak from its square root
                streakLengths.put(number, streakLengths.get(root) + 1);
            } else {
                // Otherwise, start a new streak
                streakLengths.put(number, 1);
            }
        }

        // Find the maximum streak length
        int longestStreak = 0;
        for (int streakLength : streakLengths.values()) {
            longestStreak = Math.max(longestStreak, streakLength);
        }

        // Return -1 if no valid streak found, otherwise return the longest streak
        return longestStreak == 1 ? -1 : longestStreak;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2501_LongestSquareStreakInAnArray_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2501_longest_square_streak_in_an_array/java/Solution2501_LongestSquareStreakInAnArray_Approach1Test.java)
- [`Solution2501_LongestSquareStreakInAnArray_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2501_longest_square_streak_in_an_array/java/Solution2501_LongestSquareStreakInAnArray_Approach2Test.java)
- [`Solution2501_LongestSquareStreakInAnArray_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_2501_longest_square_streak_in_an_array/java/Solution2501_LongestSquareStreakInAnArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
