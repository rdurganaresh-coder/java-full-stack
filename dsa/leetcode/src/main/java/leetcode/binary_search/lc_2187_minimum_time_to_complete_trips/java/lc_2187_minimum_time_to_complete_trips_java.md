<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2187 — Minimum Time to Complete Trips

### *Binary Search · Array, Binary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2187** | 🟡 Medium | Array, Binary Search | [`Solution2187_MinimumTimeToCompleteTrips.java`](./Solution2187_MinimumTimeToCompleteTrips.java) | [Open Problem](https://leetcode.com/problems/minimum-time-to-complete-trips/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `time` where `time[i]` denotes the time taken by the `i^th` bus to complete **one trip**.

Each bus can make multiple trips **successively** ; that is, the next trip can start **immediately after** completing the current trip. Also, each bus operates **independently** ; that is, the trips of one bus do not influence the trips of any other bus.

You are also given an integer `totalTrips`, which denotes the number of trips all buses should make **in total**. Return _the**minimum time** required for all buses to complete **at least** _`totalTrips` _trips_.

**Example 1:**
    
    
    **Input:** time = [1,2,3], totalTrips = 5
    **Output:** 3
    **Explanation:**
    - At time t = 1, the number of trips completed by each bus are [1,0,0]. 
      The total number of trips completed is 1 + 0 + 0 = 1.
    - At time t = 2, the number of trips completed by each bus are [2,1,0]. 
      The total number of trips completed is 2 + 1 + 0 = 3.
    - At time t = 3, the number of trips completed by each bus are [3,1,1]. 
      The total number of trips completed is 3 + 1 + 1 = 5.
    So the minimum time needed for all buses to complete at least 5 trips is 3.
    

**Example 2:**
    
    
    **Input:** time = [2], totalTrips = 1
    **Output:** 2
    **Explanation:**
    There is only one bus, and it will complete its first trip at t = 2.
    So the minimum time needed to complete 1 trip is 2.
    

**Constraints:**

  * `1 <= time.length <= 10^5`
  * `1 <= time[i], totalTrips <= 10^7`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2187_MinimumTimeToCompleteTrips.java`](./Solution2187_MinimumTimeToCompleteTrips.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Good Binary Search Problems**
* [1552. Magnetic Force Between Two Balls](https://leetcode.com/problems/magnetic-force-between-two-balls/)
* [1870. Minimum Speed to Arrive on Time](https://leetcode.com/problems/minimum-speed-to-arrive-on-time/)
* [875. Koko Eating Bananas](https://leetcode.com/problems/koko-eating-bananas/)
* [1011. Capacity To Ship Packages Within D Days](https://leetcode.com/problems/capacity-to-ship-packages-within-d-days/)
* [1283. Find the Smallest Divisor Given a Threshold](https://leetcode.com/problems/find-the-smallest-divisor-given-a-threshold/)
* [1482. Minimum Number of Days to Make m Bouquets](https://leetcode.com/problems/minimum-number-of-days-to-make-m-bouquets/)
* [2064. Minimized Maximum of Products Distributed to Any Store](https://leetcode.com/problems/minimized-maximum-of-products-distributed-to-any-store/)
* [1231. Divide Chocolate](https://leetcode.com/problems/divide-chocolate/)
* [774. Minimize Max Distance to Gas Station](https://leetcode.com/problems/minimize-max-distance-to-gas-station/)
* [410. Split Array Largest Sum](https://leetcode.com/problems/split-array-largest-sum/)
* [1539. Kth Missing Positive Number](https://leetcode.com/problems/kth-missing-positive-number/)
* [162. Find Peak Element](https://leetcode.com/problems/find-peak-element/)
* [441. Arranging Coins](https://leetcode.com/problems/arranging-coins/)
* [378. Kth Smallest Element in a Sorted Matrix](https://leetcode.com/problems/kth-smallest-element-in-a-sorted-matrix/)
* [287. Find the Duplicate Number](https://leetcode.com/problems/find-the-duplicate-number/)
* [209. Minimum Size Subarray Sum](https://leetcode.com/problems/minimum-size-subarray-sum/)
* [1760. Minimum Limit of Balls in a Bag](https://leetcode.com/problems/minimum-limit-of-balls-in-a-bag/)
* [1631. Path With Minimum Effort](https://leetcode.com/problems/path-with-minimum-effort/)
* [2070. Most Beautiful Item for Each Query](https://leetcode.com/problems/most-beautiful-item-for-each-query/)
* [475. Heaters](https://leetcode.com/problems/heaters/)
* [1818. Minimum Absolute Sum Difference](https://leetcode.com/problems/minimum-absolute-sum-difference/)
* [1838. Frequency of the Most Frequent Element](https://leetcode.com/problems/frequency-of-the-most-frequent-element/)
* [778. Swim in Rising Water](https://leetcode.com/problems/swim-in-rising-water/)
* [668. Kth Smallest Number in Multiplication Table](https://leetcode.com/problems/kth-smallest-number-in-multiplication-table/)
* [878. Nth Magical Number](https://leetcode.com/problems/nth-magical-number/)
* [719. Find K-th Smallest Pair Distance](https://leetcode.com/problems/find-k-th-smallest-pair-distance/)
* [2141. Maximum Running Time of N Computers](https://leetcode.com/problems/maximum-running-time-of-n-computers/)
* [1287. Element Appearing More Than 25% In Sorted Array](https://leetcode.com/problems/element-appearing-more-than-25-in-sorted-array/)
* [34. Find First and Last Position of Element in Sorted Array](https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/)
* [774. Minimize Max Distance to Gas Station](https://leetcode.com/problems/minimize-max-distance-to-gas-station/)
* [1150. Check If a Number Is Majority Element in a Sorted Array](https://leetcode.com/problems/check-if-a-number-is-majority-element-in-a-sorted-array/)
* [1482. Minimum Number of Days to Make m Bouquets](https://leetcode.com/problems/minimum-number-of-days-to-make-m-bouquets/)
* [981. Time Based Key-Value Store](https://leetcode.com/problems/time-based-key-value-store/)
* [1201. Ugly Number III](https://leetcode.com/problems/ugly-number-iii/)
* [704. Binary Search](https://leetcode.com/problems/binary-search/)
* [69. Sqrt(x)](https://leetcode.com/problems/sqrtx/)
* [35. Search Insert Position](https://leetcode.com/problems/search-insert-position/)
* [278. First Bad Version](https://leetcode.com/problems/first-bad-version/)
* https://leetcode.com/discuss/interview-question/777057/the-painters-partition-problem
* https://www.codechef.com/problems/PREZ
* For more problems you can refer to this page :- https://leetcode.com/problemset/all/?topicSlugs=binary-search&page=1

_Explanation source: [original post](https://leetcode.com/problems/minimum-time-to-complete-trips/solutions/3266855/)_

```java
import java.util.*;

public class Solution2187_MinimumTimeToCompleteTrips {
    public long minimumTime(int[] time, int totalTrips) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2187_MinimumTimeToCompleteTripsTest.java`](../../../../../../test/java/leetcode/binary_search/lc_2187_minimum_time_to_complete_trips/java/Solution2187_MinimumTimeToCompleteTripsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
