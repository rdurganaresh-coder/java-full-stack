<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #795 — Number of Subarrays with Bounded Maximum

### *Sliding Window & Two Pointers · Array, Two Pointers*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#795** | 🟡 Medium | Array, Two Pointers | [`Solution0795_NumberOfSubarraysWithBoundedMaximum.java`](./Solution0795_NumberOfSubarraysWithBoundedMaximum.java) | [Open Problem](https://leetcode.com/problems/number-of-subarrays-with-bounded-maximum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums` and two integers `left` and `right`, return _the number of contiguous non-empty**subarrays** such that the value of the maximum array element in that subarray is in the range _`[left, right]`.

The test cases are generated so that the answer will fit in a **32-bit** integer.

**Example 1:**
    
    
    **Input:** nums = [2,1,4,3], left = 2, right = 3
    **Output:** 3
    **Explanation:** There are three subarrays that meet the requirements: [2], [2, 1], [3].
    

**Example 2:**
    
    
    **Input:** nums = [2,9,2,5,6], left = 2, right = 8
    **Output:** 7
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^9`
  * `0 <= left <= right <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: EASY JAVA SOLUTION IN O(N) TIME COMPLEXITY. — [`Solution0795_NumberOfSubarraysWithBoundedMaximum.java`](./Solution0795_NumberOfSubarraysWithBoundedMaximum.java)

#### 📝 Explanation

**Advice**

<!-- Describe your first thoughts on how to solve this problem. -->
Don’t focus too much on the two-pointer approach—try to first understand what the problem is actually asking.

**Approach**

<!-- Describe your approach to solving the problem. -->
This question was a little bit tricky but given a little bit of time it can be easily solved. First maintain two pointers start and end and take an index initially assigned end. Now write a while loop which runs until end < nums.length. Now lets take an example :

Given the array [2, 9, 2, 5, 1] with left = 2 and right = 8, imagine you're at the last index. How many subarrays end at the last index and have a maximum value between left and right (inclusive)? In this case, the valid subarrays are [5, 1] and [2, 5, 1].
Do you notice something? At any given index, we need to find the most recent index where the element is within the range [left, right]. For the last index, that would be index 3 (0-based), because once we know the most recent index with a valid element (i.e., in range), we can say that the smallest subarray ending at the current index starts from that index. So, we add ind - start + 1 to the count — in this case, 3 - 2 + 1 = 2.
Now you might be wondering: how did start reach the second index? Notice that the element at index 1 (i.e., the previous element) is 9, which is greater than right. If an element is greater than right, then no subarray that includes it can be valid, because the maximum of that subarray would exceed right. For example, the subarray [2, 9, 2, 5] has a maximum of 9, which is outside the allowed range.

So, we basically increment end (end = end + 1) and set start = end whenever we encounter an element greater than right. Voilà! That gives us our approach: keep moving end forward, and whenever you find an element greater than right, reset the window by setting start = end.
Otherwise, if you find an element within the range [left, right], store its index in ind. Then, as long as nums[ind] remains within [left, right], simply update the count with count += ind - start + 1.

Please Consider upvoting if you find this Approach helpful!

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-subarrays-with-bounded-maximum/solutions/6943112/)_

```java
import java.util.*;

public class Solution0795_NumberOfSubarraysWithBoundedMaximum {
    public int numSubarrayBoundedMax(int[] nums, int left, int right) {
       int ind = 0;
       int start = 0, end = 0, count = 0;
       while(end < nums.length){
        if(nums[end] > right){
            end = end+1;
            start = end;
            ind = end;
        }else{
            if(nums[end] >= left){
                ind = end;
            }
            if(nums[ind] >= left)
            count += ind-start+1;
            end++;
        }
       }
       return count; 
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0795_NumberOfSubarraysWithBoundedMaximumTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_0795_number_of_subarrays_with_bounded_maximum/java/Solution0795_NumberOfSubarraysWithBoundedMaximumTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
