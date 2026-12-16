<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #164 — Maximum Gap

### *Arrays, Hashing & Greedy · Array, Sorting, Bucket Sort, Radix Sort, Pigeonhole Principle*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#164** | 🟡 Medium | Array, Sorting, Bucket Sort, Radix Sort, Pigeonhole Principle | [`Solution0164_MaximumGap.java`](./Solution0164_MaximumGap.java) | [Open Problem](https://leetcode.com/problems/maximum-gap/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums`, return _the maximum difference between two successive elements in its sorted form_. If the array contains less than two elements, return `0`.

You must write an algorithm that runs in linear time and uses linear extra space.

**Example 1:**
    
    
    **Input:** nums = [3,6,9,1]
    **Output:** 3
    **Explanation:** The sorted form of the array is [1,3,6,9], either (3,6) or (6,9) has the maximum difference 3.
    

**Example 2:**
    
    
    **Input:** nums = [10]
    **Output:** 0
    **Explanation:** The array contains less than 2 elements, therefore return 0.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: JS, Python, Java, C++ | Simple Bucket Sort Solution w/ Explanation — [`Solution0164_MaximumGap.java`](./Solution0164_MaximumGap.java)

#### 📝 Explanation

---

**Idea**

For this problem, we don't need to actually sort every element, which would take longer than **O(N) time**. What we need to do is to find a way to group together numbers in such a way as to allow us to check the larger gaps between consecutive numbers. For this, we can turn to a **bucket sort**.

A bucket sort involves creating an array (**buckets**) in which the elements represent buckets that cover the spread of the numbers to be sorted. Imagine trying to sort a deck of cards; it would only take once through the deck to sort it entirely into **13** "buckets", one for each value. Then we could go through the individual buckets and perform another, smaller sort before joining the entire deck together.

In this situation, however, we only need to perform the first part of the bucket sort. The idea is to define the size of our buckets such that the maximum gap will necessarily be larger than a single bucket. That would mean that our answer could then be found by comparing the highest value in each bucket with the lowest value in the next occupied bucket.

To achieve the right bucket size (**bsize**) for this to work, we'll need to iterate through **nums** once to find the total range (**hi - lo**), then use that to figure out the absolute smallest possible maximum gap value (**(hi - lo) / (nums.length - 1)**). If we make sure to define the bucket size _smaller_ than this value, then as stated earlier, the two numbers that form the maximum gap will have to be found in separate buckets.

Since there are exactly **N** numbers spread throughout the buckets, and since it only requires a single iteration of each number in a bucket to observe the local high and lo values (**currhi, currlo**), then it will take a total of **O(N) time** to perform this process for the entire **buckets** array. And since we only need to make one comparison per pair of buckets with consecutive numbers, and as there are only a maximum of **2 * N** buckets, the comparisons will only take **O(N) time**, as well.

We'll just need to make sure that we remember the previous occupied bucket's high value (**prevhi**) for the next comparison, as well as keeping track of the best result found so far (**ans**). Then, once we reach the end of our **buckets** array, we can simply **return ans**.

 - _**Time Complexity: O(N)** where **N** is the length of **nums**_
    - _finding **hi** and **lo** in **nums**: **O(N)**_
    - _fill **buckets**: **O(N)**_
    - _finding all bucket **hi**'s and **lo**'s: **O(N)**_
    - _comparing all bucket gaps: **O(N)** for up to **2 * N** buckets_
 - _**Space Complexity: O(N)** for **N** numbers spread among at most **2 * N** buckets_

---

**Javascript Code**

---

**Python Code**

---

**Java Code**

---

**C++ Code**

_Explanation source: [original post](https://leetcode.com/problems/maximum-gap/solutions/1240838/)_

```java
import java.util.*;

public class Solution0164_MaximumGap {
    public int maximumGap(int[] nums) {
        if (nums.length < 2) return 0;
        int hi = 0, lo = Integer.MAX_VALUE, ans = 0;
        for (int n : nums) {
            hi = Math.max(hi, n);
            lo = Math.min(lo, n);
        }
        int bsize = Math.max((hi - lo) / (nums.length - 1), 1);
        List<List<Integer>> buckets = new ArrayList<>();
        for (int i = (hi - lo) / bsize; i >= 0; i--)
            buckets.add(new ArrayList<>());
        for (int n : nums)
            buckets.get((n - lo) / bsize).add(n);
        int prevhi = buckets.get(0).get(0);
        for (List<Integer> b : buckets) {
            if (b.isEmpty())
                continue;
            int currlo = b.get(0), currhi = b.get(0);
            for (int n : b) {
                currhi = Math.max(currhi, n);
                currlo = Math.min(currlo, n);
            }
            ans = Math.max(ans, currlo - prevhi);
            prevhi = currhi;
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0164_MaximumGapTest.java`](../../../../../../test/java/leetcode/arrays/lc_0164_maximum_gap/java/Solution0164_MaximumGapTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
