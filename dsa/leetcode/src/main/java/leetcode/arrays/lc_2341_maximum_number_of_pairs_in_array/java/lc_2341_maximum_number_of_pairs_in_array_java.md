<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2341 — Maximum Number of Pairs in Array

### *Arrays, Hashing & Greedy · Array, Hash Table, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2341** | 🟢 Easy | Array, Hash Table, Counting | [`Solution2341_MaximumNumberOfPairsInArray.java`](./Solution2341_MaximumNumberOfPairsInArray.java) | [Open Problem](https://leetcode.com/problems/maximum-number-of-pairs-in-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`. In one operation, you may do the following:

  * Choose **two** integers in `nums` that are **equal**.
  * Remove both integers from `nums`, forming a **pair**.



The operation is done on `nums` as many times as possible.

Return _a**0-indexed** integer array _`answer` _of size_`2` _where_`answer[0]`_is the number of pairs that are formed and_`answer[1]`_is the number of leftover integers in_`nums` _after doing the operation as many times as possible_.

**Example 1:**
    
    
    **Input:** nums = [1,3,2,1,3,2,2]
    **Output:** [3,1]
    **Explanation:**
    Form a pair with nums[0] and nums[3] and remove them from nums. Now, nums = [3,2,3,2,2].
    Form a pair with nums[0] and nums[2] and remove them from nums. Now, nums = [2,2,2].
    Form a pair with nums[0] and nums[1] and remove them from nums. Now, nums = [2].
    No more pairs can be formed. A total of 3 pairs have been formed, and there is 1 number leftover in nums.
    

**Example 2:**
    
    
    **Input:** nums = [1,1]
    **Output:** [1,0]
    **Explanation:** Form a pair with nums[0] and nums[1] and remove them from nums. Now, nums = [].
    No more pairs can be formed. A total of 1 pair has been formed, and there are 0 numbers leftover in nums.
    

**Example 3:**
    
    
    **Input:** nums = [0]
    **Output:** [0,1]
    **Explanation:** No pairs can be formed, and there is 1 number leftover in nums.
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `0 <= nums[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2341_MaximumNumberOfPairsInArray.java`](./Solution2341_MaximumNumberOfPairsInArray.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**C++**

    vector<int> numberOfPairs(vector<int>& nums) {
        int cnt[101]{};
        for(auto i:nums) cnt[i]++;
        int pairs=0, leftover=0;
        for(int i:cnt){
            pairs+= i/2;
            leftover+= i%2;
        }
        return {pairs,leftover};
    }
\t
 **Java**

\t public int[] numberOfPairs(int[] nums) {
        int cnt[]= new int[101];
        for(int i:nums) cnt[i]++;
        int pairs=0, leftover=0;
        for(int i:cnt){
            pairs+= i/2;
            leftover+= i%2;
        }
        return new int[]{pairs,leftover};
    }
\t
**Worst Time** - O(100+100)
**Worst Space** - O(101)

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-pairs-in-array/solutions/2292669/)_

```java
import java.util.*;

public class Solution2341_MaximumNumberOfPairsInArray {
    public int[] numberOfPairs(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2341_MaximumNumberOfPairsInArrayTest.java`](../../../../../../test/java/leetcode/arrays/lc_2341_maximum_number_of_pairs_in_array/java/Solution2341_MaximumNumberOfPairsInArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
