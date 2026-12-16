<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1608 — Special Array With X Elements Greater Than or Equal X

### *Binary Search · Array, Binary Search, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1608** | 🟢 Easy | Array, Binary Search, Sorting | [`Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach1.java`](./Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach1.java) · [`Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach2.java`](./Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach2.java) · [`Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach3.java`](./Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach3.java) | [Open Problem](https://leetcode.com/problems/special-array-with-x-elements-greater-than-or-equal-x/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums` of non-negative integers. `nums` is considered **special** if there exists a number `x` such that there are **exactly** `x` numbers in `nums` that are **greater than or equal to** `x`.

Notice that `x` **does not** have to be an element in `nums`.

Return `x` _if the array is**special** , otherwise, return _`-1`. It can be proven that if `nums` is special, the value for `x` is **unique**.

**Example 1:**
    
    
    **Input:** nums = [3,5]
    **Output:** 2
    **Explanation:** There are 2 values (3 and 5) that are greater than or equal to 2.
    

**Example 2:**
    
    
    **Input:** nums = [0,0]
    **Output:** -1
    **Explanation:** No numbers fit the criteria for x.
    If x = 0, there should be 0 numbers >= x, but there are 2.
    If x = 1, there should be 1 number >= x, but there are 0.
    If x = 2, there should be 2 numbers >= x, but there are 0.
    x cannot be greater since there are only 2 numbers in nums.
    

**Example 3:**
    
    
    **Input:** nums = [0,4,3,0,4]
    **Output:** 3
    **Explanation:** There are 3 values that are greater than or equal to 3.
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `0 <= nums[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach1.java`](./Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**\uD83C\uDFAFProblem Explanation**

You are given a list of integers  and want to find the special number  for which here\'s exactly  numbers greater then or equal to . (If  doesn\'t exist then return -1)

**\uD83D\uDCE5Input**

- Integer array

**\uD83D\uDCE4Output**

Special number  or -1 if it doesn\'t exist

**\uD83E\uDDE0 Approach 1: Brute force with binary search**

**\uD83E\uDD14 Intuition**

Okay, so this problem has some points to think about before we start code something.
- Firstly, in which range the speacial number  can be? If we take  then in array must be 0 elements which is impossible by constraints and if we take  then in the array must be  number greater then or equal to  but its length is  so this is impossible => .
- After we figured out this we can come up with very simple brute force solution - let\'s iterate through every possible i from 1 to n and calculate how many elements are greater than or equal to this . If we haven\'t found number like this then return -1.

**\uD83D\uDCBB Coding**

The main point in this solution is to how to find number of elements greater then or equal efficiently.
- To find something efficiently we can use . This is it, we don\'t interested in the order of elements in array so we can just sort it and implement binary search to find out how many elements are greater than or equal to
- Let\'s talk about binary search and consider a simple example.
    - We don\'t want to find some element with binary search but rather number of elements greater or equal to .
    - So, in fact, what we are interested in is the index of first element in array which is greater or equal to  because if array sorted and  then . (So we want to return the index of  at the time we changed right pointer last time because we know for sure that )
- There\'s my image which exemplifies binary search algorithm for our situation.

**\uD83D\uDCD2 Complexity**

- \u23F0 Time complexity: O(n*log n), we use sorting (nlogn) and also for every num in range [1, n] we call binary search which is also O(nlogn)
- \uD83E\uDDFA Space complexity: O(1) no extra space is used

**\uD83E\uDDD1\u200D\uD83D\uDCBB Code**

**\uD83E\uDDE0 Approach 2: Suffix-sum with pretty logic**

**\uD83E\uDD14 Intuition**

This approach is optimized but a little harder to understand but I\'m sure you will.
- One of the main point to understand is that maximum value of  is  so this is doesn\'t matter whether we have  or . For our solution this numbers are the same, they\'re both greater then any possible  so when we will calculate frequency we can calculate any number greater than  as frequency of  to reduce space complexity.
- Okay, the next very important thing is that (was already said) if  so . That means that if we will iterate  in reverse order then we can just use previous number of elements greater or equal and add only elements which is equal to this  (because step of  is -1).
- So if at any moment we have situation where  we want to return this  and in case we\'ve reached the end of the loop and haven\'t returned any value then this special number doesn\'t exist and we want to return -1.

**\uD83D\uDCBB Coding**

Let\'s code this up
- Initialize array for frequency  (any number from [n, +inf] is the same as n so we will count this just to ).
- Count every frequency with loop
- Iterate  from n to one and for every number add to  number of numbers which are equal to current  and on every step check whether current candidate for special number is equal to number of greater or equal.

**\uD83D\uDCD2 Complexity**

- \u23F0 Time complexity: O(n), we iterate from 1 to n which is O(n) and also every num in array to store frequency which is O(n)
- \uD83E\uDDFA Space complexity: O(n), since we\'re creating array of size n + 1 (from 0 to n) which is O(n)

**\uD83E\uDDD1\u200D\uD83D\uDCBB Code**

**\uD83D\uDCA1I encourage you to check out [my profile](https://leetcode.com/heir-of-god/) and [Project-S](https://github.com/Heir-of-God/Project-S) project for detailed explanations and code for different problems (not only Leetcode). Happy coding and learning! \uD83D\uDCDA**

**Please consider *upvote* because I try really hard not just to put here my code and rewrite testcase to show that it works but explain you WHY it works and HOW. Thank you\u2764\uFE0F**

**If you have any doubts or questions feel free to ask them in comments. I will be glad to help you with understanding\u2764\uFE0F\u2764\uFE0F\u2764\uFE0F**

_Explanation source: [original post](https://leetcode.com/problems/special-array-with-x-elements-greater-than-or-equal-x/solutions/5214328/)_

```java
import java.util.*;

public class Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach1 {
    private int getFirstGreaterOrEqual(int[] nums, int val) {
        int start = 0;
        int end = nums.length - 1;

        int index = nums.length;
        while (start <= end) {
            int mid = (start + end) / 2;

            if (nums[mid] >= val) {
                index = mid;
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }

        return index;
    }

    public int specialArray(int[] nums) {
        Arrays.sort(nums);

        int N = nums.length;
        for (int i = 1; i <= N; i++) {
            int k = getFirstGreaterOrEqual(nums, i);

            if (N - k == i) {
                return i;
            }
        }

        return -1;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach2.java`](./Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach2.java)

```java
import java.util.*;

public class Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach2 {
    public int specialArray(int[] nums) {
        int N = nums.length;
        int[] freq = new int[N + 1];

        for (int i = 0; i < N; i++) {
            freq[Math.min(N, nums[i])]++;
        }
        
        int numGreaterThanOrEqual = 0;
        for (int i = N; i >= 1; i--) {
            numGreaterThanOrEqual += freq[i];
            if (i == numGreaterThanOrEqual) {
                return i;
            }
        }
        
        return -1;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach3.java`](./Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach3.java)

```java
import java.util.*;

public class Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach3 {
    public int specialArray(int[] nums) {
        int[] count = new int[nums.length + 1];
        for (int n : nums) {
            int index = n < nums.length ? n : nums.length;
            count[index] += 1;
        }

        int totalRight = 0;
        for (int i = nums.length; i >= 0; i--) {
            totalRight += count[i];
            if (i == totalRight) {
                return totalRight;
            }
        }

        return -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1608_special_array_with_x_elements_greater_than_or_equal_x/java/Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach1Test.java)
- [`Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1608_special_array_with_x_elements_greater_than_or_equal_x/java/Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach2Test.java)
- [`Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1608_special_array_with_x_elements_greater_than_or_equal_x/java/Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
