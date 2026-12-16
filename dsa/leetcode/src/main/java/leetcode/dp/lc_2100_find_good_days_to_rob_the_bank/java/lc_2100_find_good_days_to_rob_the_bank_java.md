<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2100 — Find Good Days to Rob the Bank

### *Dynamic Programming · Array, Dynamic Programming, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2100** | 🟡 Medium | Array, Dynamic Programming, Prefix Sum | [`Solution2100_FindGoodDaysToRobTheBank_Approach1.java`](./Solution2100_FindGoodDaysToRobTheBank_Approach1.java) · [`Solution2100_FindGoodDaysToRobTheBank_Approach2.java`](./Solution2100_FindGoodDaysToRobTheBank_Approach2.java) | [Open Problem](https://leetcode.com/problems/find-good-days-to-rob-the-bank/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You and a gang of thieves are planning on robbing a bank. You are given a **0-indexed** integer array `security`, where `security[i]` is the number of guards on duty on the `i^th` day. The days are numbered starting from `0`. You are also given an integer `time`.

The `i^th` day is a good day to rob the bank if:

  * There are at least `time` days before and after the `i^th` day,
  * The number of guards at the bank for the `time` days **before** `i` are **non-increasing** , and
  * The number of guards at the bank for the `time` days **after** `i` are **non-decreasing**.



More formally, this means day `i` is a good day to rob the bank if and only if `security[i - time] >= security[i - time + 1] >= ... >= security[i] <= ... <= security[i + time - 1] <= security[i + time]`.

Return _a list of**all** days **(0-indexed)** that are good days to rob the bank_._The order that the days are returned in does******not** matter._

**Example 1:**
    
    
    **Input:** security = [5,3,3,3,5,6,2], time = 2
    **Output:** [2,3]
    **Explanation:**
    On day 2, we have security[0] >= security[1] >= security[2] <= security[3] <= security[4].
    On day 3, we have security[1] >= security[2] >= security[3] <= security[4] <= security[5].
    No other days satisfy this condition, so days 2 and 3 are the only good days to rob the bank.
    

**Example 2:**
    
    
    **Input:** security = [1,1,1,1,1], time = 0
    **Output:** [0,1,2,3,4]
    **Explanation:**
    Since time equals 0, every day is a good day to rob the bank, so return every day.
    

**Example 3:**
    
    
    **Input:** security = [1,2,3,4,5,6], time = 2
    **Output:** []
    **Explanation:**
    No day has 2 days before it that have a non-increasing number of guards.
    Thus, no day is a good day to rob the bank, so return an empty list.
    

**Constraints:**

  * `1 <= security.length <= 10^5`
  * `0 <= security[i], time <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Good Days to Rob the Bank : Prefix Sum — [`Solution2100_FindGoodDaysToRobTheBank_Approach1.java`](./Solution2100_FindGoodDaysToRobTheBank_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
For a day i to be considered a good day:
1. The security level of the previous time days must be non-increasing.
2. The security level of the next time days must be non-decreasing.
Instead of checking all previous and next days separately for every index, we can precompute the consecutive valid days using two arrays.
- desc[i] stores the number of consecutive non-increasing days ending at index i.
- aesc[i] stores the number of consecutive non-decreasing days starting at index i.
If both counts are greater than or equal to time, index i is a good day.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Create desc[] to count consecutive non-increasing days from left to right.
2. Create aesc[] to count consecutive non-decreasing days from right to left.
3. Traverse from time to n-time.
4. If desc[i] >= time and aesc[i] >= time, add i to the result.

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-good-days-to-rob-the-bank/solutions/8610804/)_

```java
import java.util.*;

public class Solution2100_FindGoodDaysToRobTheBank_Approach1 {
    public List<Integer> goodDaysToRobBank(int[] security, int time) {
        List<Integer> li = new ArrayList<>();
        int n = security.length;
        int[] desc = new int[n];
        int[] aesc = new int[n];

        for(int i = 1; i < n ; i++){
            if(security[i] <= security[i-1])desc[i] = desc[i-1] + 1;
        }
        for(int i = n-2; i >= 0 ; i--){
            if(security[i] <= security[i+1]) aesc[i] = aesc[i+1] + 1;
        }
        for(int i = time ; i < n-time ; i++){
            if(aesc[i] >= time && desc[i] >= time) li.add(i);
        }

        return li;
    }
}
```

### 💡 Approach 2: The easiest one — [`Solution2100_FindGoodDaysToRobTheBank_Approach2.java`](./Solution2100_FindGoodDaysToRobTheBank_Approach2.java)

#### 📝 Explanation

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(2N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-good-days-to-rob-the-bank/solutions/6372476/)_

```java
import java.util.*;

public class Solution2100_FindGoodDaysToRobTheBank_Approach2 {
    public List<Integer> goodDaysToRobBank(int[] security, int time) {
        // Arrays to store the count of consecutive non-increasing (decreasing) and non-decreasing days
        int[] incr = new int[security.length]; // Tracks increasing trend from right to left
        int[] decr = new int[security.length]; // Tracks decreasing trend from left to right
        
        // Initialize the first element of the decreasing array
        decr[0] = 0;

        // Compute the decreasing trend for each day
        for(int i = 1; i < security.length; i++){
            if(security[i] <= security[i - 1]){ 
                decr[i] = decr[i - 1] + 1; // Increment count if current is less than or equal to previous
            } else {
                decr[i] = 0; // Reset count if trend breaks
            }
        }

        // Initialize the last element of the increasing array
        incr[security.length - 1] = 0;

        // Compute the increasing trend for each day (from right to left)
        for(int j = security.length - 2; j >= 0; j--){
            if(security[j] <= security[j + 1]){
                incr[j] = incr[j + 1] + 1; // Increment count if current is less than or equal to next
            } else {
                incr[j] = 0; // Reset count if trend breaks
            }
        }

        // List to store the valid days to rob the bank
        List<Integer> ans = new ArrayList<>();

        // Iterate over days that have at least `time` days before and after them
        for(int i = time; i < security.length - time; i++){
            // A valid day must have `time` decreasing days before and `time` increasing days after
            if(decr[i] >= time && incr[i] >= time){
                ans.add(i); // Add the valid day to the list
            }
        }

        // Return the list of good days to rob the bank
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2100_FindGoodDaysToRobTheBank_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2100_find_good_days_to_rob_the_bank/java/Solution2100_FindGoodDaysToRobTheBank_Approach1Test.java)
- [`Solution2100_FindGoodDaysToRobTheBank_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2100_find_good_days_to_rob_the_bank/java/Solution2100_FindGoodDaysToRobTheBank_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
