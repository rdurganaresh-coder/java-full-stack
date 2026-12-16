<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #659 — Split Array into Consecutive Subsequences

### *Heaps & Priority Queues · Array, Hash Table, Greedy, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#659** | 🟡 Medium | Array, Hash Table, Greedy, Heap (Priority Queue) | [`Solution0659_SplitArrayIntoConsecutiveSubsequences.java`](./Solution0659_SplitArrayIntoConsecutiveSubsequences.java) | [Open Problem](https://leetcode.com/problems/split-array-into-consecutive-subsequences/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` that is **sorted in non-decreasing order**.

Determine if it is possible to split `nums` into **one or more subsequences** such that **both** of the following conditions are true:

  * Each subsequence is a **consecutive increasing sequence** (i.e. each integer is **exactly one** more than the previous integer).
  * All subsequences have a length of `3`**or more**.



Return `true` _if you can split_`nums` _according to the above conditions, or_`false` _otherwise_.

A **subsequence** of an array is a new array that is formed from the original array by deleting some (can be none) of the elements without disturbing the relative positions of the remaining elements. (i.e., `[1,3,5]` is a subsequence of `[_1_ ,2,_3_ ,4,_5_]` while `[1,3,2]` is not).

**Example 1:**
    
    
    **Input:** nums = [1,2,3,3,4,5]
    **Output:** true
    **Explanation:** nums can be split into the following subsequences:
    [**_1_** ,**_2_** ,**_3_** ,3,4,5] --> 1, 2, 3
    [1,2,3,**_3_** ,**_4_** ,**_5_**] --> 3, 4, 5
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,3,4,4,5,5]
    **Output:** true
    **Explanation:** nums can be split into the following subsequences:
    [**_1_** ,**_2_** ,**_3_** ,3,**_4_** ,4,**_5_** ,5] --> 1, 2, 3, 4, 5
    [1,2,3,**_3_** ,4,**_4_** ,5,**_5_**] --> 3, 4, 5
    

**Example 3:**
    
    
    **Input:** nums = [1,2,3,4,4,5]
    **Output:** false
    **Explanation:** It is impossible to split nums into consecutive increasing subsequences of length 3 or more.
    

**Constraints:**

  * `1 <= nums.length <= 10^4`
  * `-1000 <= nums[i] <= 1000`
  * `nums` is sorted in **non-decreasing** order.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0659_SplitArrayIntoConsecutiveSubsequences.java`](./Solution0659_SplitArrayIntoConsecutiveSubsequences.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Consider this hypothetical story to better understand this question : [After reading this you will understand the code like a breeze. I hope you enjoy the story!]**

1. Consider the numbers in the nums array are actual persons that are looking for a job. If they are available, they try to find a job. If no one wants them they go on to start their own company. But, here is the twist, a new company can be started only if it can have atleast 3 persons available. ( Are you thinking why 3? => Read the question description again.)

2. The most important thing to note here is that each person in num, first tries to look for a job and if he/she does not gets success, he/she starts a company with 3 consecutive members. [as we want to find subsequences with consecutive numbers of length atleast 3. Think a subsequence as a company for now]

3. So, let\'s come to our first scenario - A person `(let\'s say x)` looks for a job and finds it. YAY!! So, this person joins an already existing company and then he/she creates a vacancy for another person `x+1` in the job search section, so that another one like him/her do not have to face any struggle like he/she faced. He/She is a good guy/girl. No?

4. Now, let\'s come to our second possibility of our story. The guy/girl was not able to find a job :(
BUT, he/she `(let\'s say x)` was very ambitious. So he/she decides- \'Let\'s build a company with me (that is x), x+1 and x+2\'. So he/she checks with (x+1) and (x+2), if they are available to build a company as it requires 3 persons to start a company.

Here comes two scenario:

a. x finds both the potential teammates/partners, `(x+1)` & `(x+2)` to be available so, they go on to start a new company and then after finding their own company, as a goodwill they create a new job vacancy looking for `(x+3)` so that `(x+3)` do not face any struggle they faced. People are good, believe me :)

b. x was just out of luck, he/she was able to find their teammates i.e. (x+1) & (x+2). In this case have hope and just return false to quickly complete the program execution (BACK TO REALITY :p )

**Here is the code [If you haven\'t read the story above, please read it to understand the solution] :**

***Again to reiterate the logic :
The logic is to just apply a greedy approach and try to find a group of 3 consecutive numbers first and then for other numbers try to check if existing groups can be used or it is neccessary to create a new group.***

_Explanation source: [original post](https://leetcode.com/problems/split-array-into-consecutive-subsequences/solutions/844738/)_

```java
import java.util.*;

public class Solution0659_SplitArrayIntoConsecutiveSubsequences {
    public boolean isPossible(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0659_SplitArrayIntoConsecutiveSubsequencesTest.java`](../../../../../../test/java/leetcode/heaps/lc_0659_split_array_into_consecutive_subsequences/java/Solution0659_SplitArrayIntoConsecutiveSubsequencesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
