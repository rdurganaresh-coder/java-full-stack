<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2441 — Largest Positive Integer That Exists With Its Negative

### *Sliding Window & Two Pointers · Array, Hash Table, Two Pointers, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2441** | 🟢 Easy | Array, Hash Table, Two Pointers, Sorting | [`Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach1.java`](./Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach1.java) · [`Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach2.java`](./Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach2.java) · [`Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach3.java`](./Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach3.java) | [Open Problem](https://leetcode.com/problems/largest-positive-integer-that-exists-with-its-negative/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums` that **does not contain** any zeros, find **the largest positive** integer `k` such that `-k` also exists in the array.

Return _the positive integer_`k`. If there is no such integer, return `-1`.

**Example 1:**
    
    
    **Input:** nums = [-1,2,-3,3]
    **Output:** 3
    **Explanation:** 3 is the only valid k we can find in the array.
    

**Example 2:**
    
    
    **Input:** nums = [-1,10,6,7,-7,1]
    **Output:** 7
    **Explanation:** Both 1 and 7 have their corresponding negative values in the array. 7 has a larger value.
    

**Example 3:**
    
    
    **Input:** nums = [-10,8,6,7,-2,-3]
    **Output:** -1
    **Explanation:** There is no a single valid k, we return -1.
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `-1000 <= nums[i] <= 1000`
  * `nums[i] != 0`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach1.java`](./Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**\uD83D\uDE80 Hi, I\'m [Mohammed Raziullah Ansari](https://leetcode.com/Mohammed_Raziullah_Ansari/), and I\'m excited to share 2 ways to solve this question with detailed explanation of each approach**

**\uD83C\uDFAFProblem Explaination**

You are given an array of integers. Your task is to find the largest positive integer in the array such that its negative counterpart also exists in the array. If such a pair exists, return the largest positive integer; otherwise, return -1.

**\uD83D\uDCE5Input**

- An array of integers `nums`.
- Each integer `nums[i]` represents an element of the array.

**\uD83D\uDCE4Output**

- An integer representing the largest positive integer satisfying the given condition. If no such integer exists, return -1.

**\uD83D\uDD0D Methods To Solve This Problem**

I\'ll be covering two different methods to solve this problem:
1. Sorting
2. Two Pointers

**1\uFE0F\u20E3 Sorting**

**Approach\uD83E\uDD13**

- Sort the array in ascending order.
- Iterate through the sorted array from the end.
- Return the first positive integer and its negative counterpart.
**Complexity\uD83E\uDDD1\uD83C\uDFFB\u200D\uD83D\uDD2C**

- \u23F0 Time complexity: O(n log n) due to sorting.
- \uD83C\uDF0C Space Complexity: O(1)

<!-- ### Algorithm\uD83E\uDD13:

1. Initialize an empty list to store rectangles.
2. Iterate through each cell in the grid:
   - If a cell contains `1` and hasn\'t been visited:
     - Initiate a DFS from that cell to explore the connected farmland.
     - During DFS, keep track of the boundaries (min/max row and column) of the current region.
     - Once DFS completes for a region, record the rectangle\'s coordinates.
3. Implement the DFS function recursively or using a stack to traverse adjacent cells.
4. Return the list of identified rectangles. -->

<!-- # Complexity
- \u23F1\uFE0F Time Complexity: `O(n)` where n is the number of pairs in the list.
 -->
<!-- - \uD83D\uDE80 Space Complexity: `O(n)` for the HashSet. -->

**Code\uD83D\uDC68\uD83C\uDFFB\u200D\uD83D\uDCBB**

**2\uFE0F\u20E3  Two Pointers**

**Approach\uD83D\uDE0E**

- Sort the array in ascending order.
- Use two pointers, one starting from the beginning and one from the end.
- Move the pointers towards each other until you find a positive integer with its negative counterpart.
- Keep track of the largest positive integer found.
**Complexity\uD83E\uDDD1\uD83C\uDFFB\u200D\uD83D\uDD2C**

- \u23F0 Time complexity: O(n log n) due to sorting.
- \uD83C\uDF0C Space Complexity: O(1)

<!--
**Algorithm\uD83D\uDE0E**

1. Initialize a queue (`queue`) to perform BFS and a set (`visited`) to keep track of visited cells.
2. Iterate through each cell `(i, j)` in the grid:
   - If `land[i][j]` is `1` and `(i, j)` is not visited:
     - Initialize `min_row`, `min_col`, `max_row`, `max_col` to the current cell `(i, j)`.
     - Enqueue `(i, j)` into the queue and mark it as visited.
     - While the queue is not empty:
       - Dequeue a cell `(cur_i, cur_j)` from the queue.
       - Explore its four neighboring cells `(nx, ny)` (up, down, left, right).
       - If `(nx, ny)` is within the grid bounds and `land[nx][ny]` is `1` and not visited:
         - Enqueue `(nx, ny)`.
         - Mark `(nx, ny)` as visited.
         - Update `min_row`, `min_col`, `max_row`, `max_col` based on `(nx, ny)`.
     - After BFS completes for the current region, record the rectangle `[min_row, min_col, max_row, max_col]`.
3. Return the list of identified rectangles. -->

<!-- # Complexity
- \u23F1\uFE0F Time Complexity: `O(n)` where n is the number of pairs in the list.

- \uD83D\uDE80 Space Complexity: `O(n)` for the two lists. -->

**Code\uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBB**

**\uD83D\uDCA1 I invite you to check out [my profile](https://leetcode.com/Mohammed_Raziullah_Ansari/) for detailed explanations and code for each method. Happy coding and learning! \uD83D\uDCDA**

_Explanation source: [original post](https://leetcode.com/problems/largest-positive-integer-that-exists-with-its-negative/solutions/5098710/)_

```java
import java.util.*;

public class Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach1 {
    public int findMaxK(int[] nums) {
        int ans = -1;
        
        for (int i : nums) {
            for (int j : nums) {
                // If there exists a number j such that i is the negative of j
                if (i == -j) {
                    // Update the answer to the maximum of current ans and absolute value of i
                    ans = Math.max(ans, Math.abs(i));
                }
            }
        }

        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach2.java`](./Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach2.java)

```java
import java.util.*;

public class Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach2 {
    public int findMaxK(int[] nums) {
        // Sort the input array in ascending order
        Arrays.sort(nums);

        int lo = 0;
        int hi = nums.length - 1;
        while (lo < hi) {
            
            // If the negation of the element at lo is equal to the element at hi
            if (-nums[lo] == nums[hi]) {
                return nums[hi];
            }

            // If the negation of element at lo is greater than element at hi
            else if (-nums[lo] > nums[hi]) { 
                ++lo;
            } 
            
            // If the negation of element at lo is smaller than element at hi
            else {
                --hi; 
            }
        }
        return -1;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach3.java`](./Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach3.java)

```java
import java.util.*;

public class Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach3 {
    public int findMaxK(int[] nums) {
        // Initialize a HashSet to store negative numbers
        Set<Integer> neg = new HashSet<>();
        
        // Loop through the numbers and insert negative numbers into the set
        for (int num : nums) {
            if (num < 0)
                neg.add(num);
        }
        
        int ans = -1;
        
        for (int num : nums) {
            // If current number is greater than ans and its negation exists in the set
            if (num > ans && neg.contains(-num))
                ans = num;
        }
        
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2441_largest_positive_integer_that_exists_with_its_negative/java/Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach1Test.java)
- [`Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2441_largest_positive_integer_that_exists_with_its_negative/java/Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach2Test.java)
- [`Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2441_largest_positive_integer_that_exists_with_its_negative/java/Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
