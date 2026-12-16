<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1588 — Sum of All Odd Length Subarrays

### *Bit Manipulation & Math · Array, Math, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1588** | 🟢 Easy | Array, Math, Prefix Sum | [`Solution1588_SumOfAllOddLengthSubarrays_Approach1.java`](./Solution1588_SumOfAllOddLengthSubarrays_Approach1.java) · [`Solution1588_SumOfAllOddLengthSubarrays_Approach2.java`](./Solution1588_SumOfAllOddLengthSubarrays_Approach2.java) · [`Solution1588_SumOfAllOddLengthSubarrays_Approach3.java`](./Solution1588_SumOfAllOddLengthSubarrays_Approach3.java) | [Open Problem](https://leetcode.com/problems/sum-of-all-odd-length-subarrays/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of positive integers `arr`, return _the sum of all possible**odd-length subarrays** of _`arr`.

A **subarray** is a contiguous subsequence of the array.

**Example 1:**
    
    
    **Input:** arr = [1,4,2,5,3]
    **Output:** 58
    **Explanation:** The odd-length subarrays of arr and their sums are:
    [1] = 1
    [4] = 4
    [2] = 2
    [5] = 5
    [3] = 3
    [1,4,2] = 7
    [4,2,5] = 11
    [2,5,3] = 10
    [1,4,2,5,3] = 15
    If we add all these together we get 1 + 4 + 2 + 5 + 3 + 7 + 11 + 10 + 15 = 58

**Example 2:**
    
    
    **Input:** arr = [1,2]
    **Output:** 3
    **Explanation:** There are only 2 subarrays of odd length, [1] and [2]. Their sum is 3.

**Example 3:**
    
    
    **Input:** arr = [10,11,12]
    **Output:** 66
    

**Constraints:**

  * `1 <= arr.length <= 100`
  * `1 <= arr[i] <= 1000`



**Follow up:**

Could you solve this problem in O(n) time complexity?

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1588_SumOfAllOddLengthSubarrays_Approach1.java`](./Solution1588_SumOfAllOddLengthSubarrays_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Well, this problem is not as easy as it looks. A bit tricky tbh!
But here\'s a simple explaination :
* No. of even subarrays = Total/2
* No. of odd subarrays = (Total+1)/2
Total subarrays can be found by considering an element and taking all subarrays to its left and right.
Subarrays to the left = i+1
Subarrays to the right = n-i
We then add 1 i.e (i+1 * n-i )+1 to include the entire array as the subarray.
And that is done for each element from i=0 to i=arr.size()-1
And finally the sum is returned.
**Please upvote if it helps  \uD83D\uDE4F.**

**Please upvote if it helps  \uD83D\uDE4F.**

_Explanation source: [original post](https://leetcode.com/problems/sum-of-all-odd-length-subarrays/solutions/2341230/)_

```java
import java.util.*;

public class Solution1588_SumOfAllOddLengthSubarrays_Approach1 {
    public int sumOddLengthSubarrays(int[] arr) {
        int n = arr.length, answer = 0;

        for (int left = 0; left < n; ++left) {
            for (int right = left; right < n; ++right) {
                if ((right - left + 1) % 2 == 1) {
                    int currentSum = 0;
                    for (int index = left; index < right + 1; ++index) {
                        currentSum += arr[index];
                    }
                    answer += currentSum;
                }
            }
        }
        return answer;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1588_SumOfAllOddLengthSubarrays_Approach2.java`](./Solution1588_SumOfAllOddLengthSubarrays_Approach2.java)

```java
import java.util.*;

public class Solution1588_SumOfAllOddLengthSubarrays_Approach2 {
    public int sumOddLengthSubarrays(int[] arr) {
        int n = arr.length, answer = 0;

        for (int left = 0; left < n; ++left) {
            int currentSum = 0;  
            for (int right = left; right < n; ++right) {
                currentSum += arr[right];
                answer += (right - left + 1) % 2 == 1 ? currentSum : 0;
            }
        }
        return answer;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1588_SumOfAllOddLengthSubarrays_Approach3.java`](./Solution1588_SumOfAllOddLengthSubarrays_Approach3.java)

```java
import java.util.*;

public class Solution1588_SumOfAllOddLengthSubarrays_Approach3 {
    public int sumOddLengthSubarrays(int[] arr) {
        int n = arr.length, answer = 0;
        
        for (int i = 0; i < n; ++i) {
            int left = i, right = n - i - 1;
            answer += arr[i] * (left / 2 + 1) * (right / 2 + 1);
            answer += arr[i] * ((left + 1) / 2) * ((right + 1) / 2);
        }
        
        return answer;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1588_SumOfAllOddLengthSubarrays_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1588_sum_of_all_odd_length_subarrays/java/Solution1588_SumOfAllOddLengthSubarrays_Approach1Test.java)
- [`Solution1588_SumOfAllOddLengthSubarrays_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1588_sum_of_all_odd_length_subarrays/java/Solution1588_SumOfAllOddLengthSubarrays_Approach2Test.java)
- [`Solution1588_SumOfAllOddLengthSubarrays_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1588_sum_of_all_odd_length_subarrays/java/Solution1588_SumOfAllOddLengthSubarrays_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
