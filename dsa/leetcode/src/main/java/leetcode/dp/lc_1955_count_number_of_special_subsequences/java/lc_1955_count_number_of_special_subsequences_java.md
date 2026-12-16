<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1955 — Count Number of Special Subsequences

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1955** | 🔴 Hard | Array, Dynamic Programming | [`Solution1955_CountNumberOfSpecialSubsequences_Approach1.java`](./Solution1955_CountNumberOfSpecialSubsequences_Approach1.java) · [`Solution1955_CountNumberOfSpecialSubsequences_Approach2.java`](./Solution1955_CountNumberOfSpecialSubsequences_Approach2.java) | [Open Problem](https://leetcode.com/problems/count-number-of-special-subsequences/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A sequence is **special** if it consists of a **positive** number of `0`s, followed by a **positive** number of `1`s, then a **positive** number of `2`s.

  * For example, `[0,1,2]` and `[0,0,1,1,1,2]` are special.
  * In contrast, `[2,1,0]`, `[1]`, and `[0,1,2,0]` are not special.



Given an array `nums` (consisting of **only** integers `0`, `1`, and `2`), return _the**number of different subsequences** that are special_. Since the answer may be very large, **return it modulo**`10^9 + 7`.

A **subsequence** of an array is a sequence that can be derived from the array by deleting some or no elements without changing the order of the remaining elements. Two subsequences are **different** if the **set of indices** chosen are different.

**Example 1:**
    
    
    **Input:** nums = [0,1,2,2]
    **Output:** 3
    **Explanation:** The special subsequences are bolded [**_0_** ,**_1_** ,**_2_** ,2], [**_0_** ,**_1_** ,2,**_2_**], and [**_0_** ,**_1_** ,**_2_** ,**_2_**].
    

**Example 2:**
    
    
    **Input:** nums = [2,2,0,0]
    **Output:** 0
    **Explanation:** There are no special subsequences in [2,2,0,0].
    

**Example 3:**
    
    
    **Input:** nums = [0,1,2,0,1,2]
    **Output:** 7
    **Explanation:** The special subsequences are bolded:
    - [**_0_** ,**_1_** ,**_2_** ,0,1,2]
    - [**_0_** ,**_1_** ,2,0,1,**_2_**]
    - [**_0_** ,**_1_** ,**_2_** ,0,1,**_2_**]
    - [**_0_** ,**_1_** ,2,0,**_1_** ,**_2_**]
    - [**_0_** ,1,2,**_0_** ,**_1_** ,**_2_**]
    - [**_0_** ,1,2,0,**_1_** ,**_2_**]
    - [0,1,2,**_0_** ,**_1_** ,**_2_**]
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 2`

---

## ☕ Java Solutions

### 💡 Approach 1: Easiest Java Solution!!! — [`Solution1955_CountNumberOfSpecialSubsequences_Approach1.java`](./Solution1955_CountNumberOfSpecialSubsequences_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-number-of-special-subsequences/solutions/8590352/)_

```java
import java.util.*;

public class Solution1955_CountNumberOfSpecialSubsequences_Approach1 {
    int mod = 1000000007;
    Integer dp[][];
    public int countSpecialSubsequences(int[] nums) {
        int n = nums.length;
        dp = new Integer[n][4];
        return recur(0,0,nums,n);
    }
    int recur(int idx,int val,int nums[],int n)
    {
        if(idx==n)
        {
            if(val == 3)return 1;
            return 0;
        }
        if(dp[idx][val]!=null)return dp[idx][val];
        int res = 0;
        int cur = nums[idx]+1;
        int diff = cur-val;
        if(diff == 0 || diff == 1)
        {
            res = (res + recur(idx+1,cur,nums,n))%mod;
        }
        res = (res + recur(idx+1,val,nums,n))%mod;
        return dp[idx][val]=res;
    }
}
```

### 💡 Approach 2: DP solution with detailed approach || Java — [`Solution1955_CountNumberOfSpecialSubsequences_Approach2.java`](./Solution1955_CountNumberOfSpecialSubsequences_Approach2.java)

#### 📝 Explanation

**Intuition**

**Approach**

To achieve this, we use dynamic programming with state variables:

zero: Tracks the count of valid subsequences that end with 0.
one: Tracks the count of valid subsequences that end with 1 (including subsequences that start with a 0).
two: Tracks the count of valid subsequences that end with 2 (including subsequences that start with a 0 and 1).
We iterate through the nums array and for each element
we observe:
Every occurrence of a 0 can either:
Start a new subsequence (adding 1 to zero).(//No call in recursion)
Extend any existing subsequence ending with 0 (doubling zero).(//Yes call in recursion)
Hence, zero = 2 * zero + 1.
Similarly,every occurrence of a 1 can:
Extend any existing subsequence ending with 1 (doubling one).
Start a new subsequence after any valid subsequence ending with 0.
Hence, one = 2 * one + zero.
Every occurrence of a 2 can:
Extend any existing subsequence ending with 2 (doubling two).
Start a new subsequence after any valid subsequence ending with 1.
Hence, two = 2 * two + one.

**Complexity**

- Time complexity:
O(N)

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/count-number-of-special-subsequences/solutions/6303437/)_

```java
import java.util.*;

public class Solution1955_CountNumberOfSpecialSubsequences_Approach2 {
    public int countSpecialSubsequences(int[] nums) {
        int zero = 0, one = 0, two = 0;
        int mod = (int)1e9+7;

        for(int i = 0;i<nums.length;i++){
            if(nums[i] == 0){
                zero = ((2*zero)%mod)+1;
            }else if(nums[i] == 1){
                one = (((2*one)%mod)+zero)%mod;
            }else{
                two = (((2*two)%mod)+one)%mod;
            }
        }

        return (int)(two%mod);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1955_CountNumberOfSpecialSubsequences_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1955_count_number_of_special_subsequences/java/Solution1955_CountNumberOfSpecialSubsequences_Approach1Test.java)
- [`Solution1955_CountNumberOfSpecialSubsequences_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1955_count_number_of_special_subsequences/java/Solution1955_CountNumberOfSpecialSubsequences_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
