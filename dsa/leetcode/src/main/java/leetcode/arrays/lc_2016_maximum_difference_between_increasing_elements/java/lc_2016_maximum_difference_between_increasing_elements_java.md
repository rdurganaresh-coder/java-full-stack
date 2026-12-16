<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2016 — Maximum Difference Between Increasing Elements

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2016** | 🟢 Easy | Array | [`Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach1.java`](./Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach1.java) · [`Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach2.java`](./Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach2.java) · [`Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach3.java`](./Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-difference-between-increasing-elements/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a **0-indexed** integer array `nums` of size `n`, find the **maximum difference** between `nums[i]` and `nums[j]` (i.e., `nums[j] - nums[i]`), such that `0 <= i < j < n` and `nums[i] < nums[j]`.

Return _the**maximum difference**. _If no such `i` and `j` exists, return `-1`.

**Example 1:**
    
    
    **Input:** nums = [7,**_1_** ,**_5_** ,4]
    **Output:** 4
    **Explanation:**
    The maximum difference occurs with i = 1 and j = 2, nums[j] - nums[i] = 5 - 1 = 4.
    Note that with i = 1 and j = 0, the difference nums[j] - nums[i] = 7 - 1 = 6, but i > j, so it is not valid.
    

**Example 2:**
    
    
    **Input:** nums = [9,4,3,2]
    **Output:** -1
    **Explanation:**
    There is no i and j such that i < j and nums[i] < nums[j].
    

**Example 3:**
    
    
    **Input:** nums = [**_1_** ,5,2,**_10_**]
    **Output:** 9
    **Explanation:**
    The maximum difference occurs with i = 0 and j = 3, nums[j] - nums[i] = 10 - 1 = 9.
    

**Constraints:**

  * `n == nums.length`
  * `2 <= n <= 1000`
  * `1 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach1.java`](./Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach1.java)

```java
import java.util.*;

public class Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach1 {

    public int maximumDifference(int[] nums) {
        int n = nums.length;
        int ans = -1, premin = nums[0];
        for (int i = 1; i < n; ++i) {
            if (nums[i] > premin) {
                ans = Math.max(ans, nums[i] - premin);
            } else {
                premin = nums[i];
            }
        }
        return ans;
    }
}
```

### 💡 Approach 2: 3 Approach || Very Easy Explained Brute to Optimal || illustration / dry run || clean & easy code — [`Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach2.java`](./Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach2.java)

#### 📝 Explanation

**Video Explanation**

**Thinking Analogy**

Think of this question as, how much profit you can make if you buy stock at indices and sell them,
1. You always try to choose minimum possible amount to buy stock and then try to sell it on maximum possible day i.e. `buy on 2 sell on 10`
2. When you find a deal lesser than your current buyed stock you will buy that stock i.e. `2 -> 1`

e.g. so in above bars we **buy at 2 sell at 10** `profit = diff = 8`
then **buy at 1 sell at 8** `profit = diff = 7`
now, we return maximum profit/difference.

**Video Lecture Notes**

> This notes are hand prepared, They are long but ensures you grasp the concept and approach to solve this problem
This Might have illustration, dry run, concept approaches, etc...

<details>
<summary>Click to expand</summary>

</details>

**Complexity**

- Time complexity: `O(N)`
- Space complexity: `O(1)`

_Explanation source: [original post](https://leetcode.com/problems/maximum-difference-between-increasing-elements/solutions/6847188/)_

```java
import java.util.*;

public class Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach2 {
    public int maximumDifference(int[] nums) {
        int diff = -1;
        int mn = nums[0];
        
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > mn) {
                diff = Math.max(diff, nums[i] - mn);
            }
            if (nums[i] < mn) {
                mn = nums[i];
            }
        }
        
        return diff;
    }
}
```

### 💡 Approach 3: 🔥BEATS 💯 % 🎯 |✨ 2 Approach 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART — [`Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach3.java`](./Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach3.java)

#### 📝 Explanation

---

**✅ Intuition**

We need to find the maximum difference `nums[j] - nums[i]` such that `j > i` and `nums[i] < nums[j]`.
The naive way is to try all pairs `(i, j)` and track the maximum valid difference.

---

**✅ Approach**

* Iterate through all pairs `(i, j)` where `j > i`.
* Check if `nums[i] < nums[j]`.
* If yes, compute `nums[j] - nums[i]` and update the maximum difference found so far.
* If no such pair exists, return `-1`.

---

**✅ Complexity**

* **Time complexity:** $O(n^2)$
  We check every pair of indices in the array.

* **Space complexity:** $O(1)$
  We only use constant space to track the answer.

---

----

**APPROACH (2)**

---

**✅ Intuition**

Instead of checking all possible pairs, we can just keep track of the **minimum value seen so far** and check the difference between the current value and that minimum.
If `nums[i] > minVal`, the current value can form a valid increasing pair and we compute the difference.

---

**✅ Approach**

* Start with the first element as the minimum (`minVal`).
* Traverse the array from the second element.
* For each element:

  * If it's greater than `minVal`, update `maxDiff` with `nums[i] - minVal`.
  * Otherwise, update `minVal` to the current number.
* Return `maxDiff` (or `-1` if no valid pair was found).

---

**✅ Complexity**

* **Time complexity:** $O(n)$
  Single pass through the list.

* **Space complexity:** $O(1)$
  Constant extra space.

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/maximum-difference-between-increasing-elements/solutions/6848804/)_

```java
import java.util.*;

public class Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach3 {
    public int maximumDifference(int[] nums) {
        int ans = -1;
        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] < nums[j]) {
                    ans = Math.max(ans, nums[j] - nums[i]);
                }
            }
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2016_maximum_difference_between_increasing_elements/java/Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach1Test.java)
- [`Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2016_maximum_difference_between_increasing_elements/java/Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach2Test.java)
- [`Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2016_maximum_difference_between_increasing_elements/java/Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
