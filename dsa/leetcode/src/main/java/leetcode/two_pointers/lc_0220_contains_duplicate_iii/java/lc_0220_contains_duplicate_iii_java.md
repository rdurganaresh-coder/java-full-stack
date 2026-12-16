<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #220 — Contains Duplicate III

### *Sliding Window & Two Pointers · Array, Sliding Window, Sorting, Bucket Sort, Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#220** | 🔴 Hard | Array, Sliding Window, Sorting, Bucket Sort, Ordered Set | [`Solution0220_ContainsDuplicateIii.java`](./Solution0220_ContainsDuplicateIii.java) | [Open Problem](https://leetcode.com/problems/contains-duplicate-iii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and two integers `indexDiff` and `valueDiff`.

Find a pair of indices `(i, j)` such that:

  * `i != j`,
  * `abs(i - j) <= indexDiff`.
  * `abs(nums[i] - nums[j]) <= valueDiff`, and



Return `true` _if such pair exists or_`false` _otherwise_.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,1], indexDiff = 3, valueDiff = 0
    **Output:** true
    **Explanation:** We can choose (i, j) = (0, 3).
    We satisfy the three conditions:
    i != j --> 0 != 3
    abs(i - j) <= indexDiff --> abs(0 - 3) <= 3
    abs(nums[i] - nums[j]) <= valueDiff --> abs(1 - 1) <= 0
    

**Example 2:**
    
    
    **Input:** nums = [1,5,9,1,5,9], indexDiff = 2, valueDiff = 3
    **Output:** false
    **Explanation:** After trying all the possible pairs (i, j), we cannot satisfy the three conditions, so we return false.
    

**Constraints:**

  * `2 <= nums.length <= 10^5`
  * `-10^9 <= nums[i] <= 10^9`
  * `1 <= indexDiff <= nums.length`
  * `0 <= valueDiff <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0220_ContainsDuplicateIii.java`](./Solution0220_ContainsDuplicateIii.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

As a followup question, it naturally also requires maintaining a window of size k. When t == 0, it reduces to the previous question so we just reuse the solution.

Since there is now a constraint on the range of the values of the elements to be considered duplicates, it reminds us of doing a range check which is implemented in tree data structure and would take O(LogN) if a balanced tree structure is used, or doing a bucket check which is constant time. We shall just discuss the idea using bucket here.

Bucketing means we map a range of values to the a bucket. For example, if the bucket size is 3, we consider 0, 1, 2 all map to the same bucket. However, if t == 3, (0, 3) is a considered duplicates but does not map to the same bucket. This is fine since we are checking the buckets immediately before and after as well. So, as a rule of thumb, just make sure the size of the bucket is reasonable such that elements having the same bucket is immediately considered duplicates or duplicates must lie within adjacent buckets. So this actually gives us a range of possible bucket size, i.e. t and t + 1. We just choose it to be t and a bucket mapping to be *num / t*.

Another complication is that negative ints are allowed. A simple *num / t* just shrinks everything towards 0. Therefore, we can just reposition every element to start from Integer.MIN_VALUE.

     public class Solution {
        public boolean containsNearbyAlmostDuplicate(int[] nums, int k, int t) {
            if (k < 1 || t < 0) return false;
            Map<Long, Long> map = new HashMap<>();
            for (int i = 0; i < nums.length; i++) {
                long remappedNum = (long) nums[i] - Integer.MIN_VALUE;
                long bucket = remappedNum / ((long) t + 1);
                if (map.containsKey(bucket)
                        || (map.containsKey(bucket - 1) && remappedNum - map.get(bucket - 1) <= t)
                            || (map.containsKey(bucket + 1) && map.get(bucket + 1) - remappedNum <= t))
                                return true;
                if (map.entrySet().size() >= k) {
                    long lastBucket = ((long) nums[i - k] - Integer.MIN_VALUE) / ((long) t + 1);
                    map.remove(lastBucket);
                }
                map.put(bucket, remappedNum);
            }
            return false;
        }
    }

Edits:

Actually, we can use t + 1 as the bucket size to get rid of the case when t == 0. It simplifies the code. The above code is therefore the updated version.

_Explanation source: [original post](https://leetcode.com/problems/contains-duplicate-iii/solutions/61645/)_

```java
import java.util.*;

public class Solution0220_ContainsDuplicateIii {
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0220_ContainsDuplicateIiiTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_0220_contains_duplicate_iii/java/Solution0220_ContainsDuplicateIiiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
