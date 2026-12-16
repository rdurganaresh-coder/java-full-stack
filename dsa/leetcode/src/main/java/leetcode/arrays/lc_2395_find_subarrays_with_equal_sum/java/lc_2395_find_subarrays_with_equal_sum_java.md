<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2395 — Find Subarrays With Equal Sum

### *Arrays, Hashing & Greedy · Array, Hash Table*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2395** | 🟢 Easy | Array, Hash Table | [`Solution2395_FindSubarraysWithEqualSum_Approach1.java`](./Solution2395_FindSubarraysWithEqualSum_Approach1.java) · [`Solution2395_FindSubarraysWithEqualSum_Approach2.java`](./Solution2395_FindSubarraysWithEqualSum_Approach2.java) | [Open Problem](https://leetcode.com/problems/find-subarrays-with-equal-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a **0-indexed** integer array `nums`, determine whether there exist **two** subarrays of length `2` with **equal** sum. Note that the two subarrays must begin at **different** indices.

Return `true` _if these subarrays exist, and_`false` _otherwise._

A **subarray** is a contiguous non-empty sequence of elements within an array.

**Example 1:**
    
    
    **Input:** nums = [4,2,4]
    **Output:** true
    **Explanation:** The subarrays with elements [4,2] and [2,4] have the same sum of 6.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4,5]
    **Output:** false
    **Explanation:** No two subarrays of size 2 have the same sum.
    

**Example 3:**
    
    
    **Input:** nums = [0,0,0]
    **Output:** true
    **Explanation:** The subarrays [nums[0],nums[1]] and [nums[1],nums[2]] have the same sum of 0. 
    Note that even though the subarrays have the same content, the two subarrays are considered different because they are in different positions in the original array.
    

**Constraints:**

  * `2 <= nums.length <= 1000`
  * `-10^9 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: 100% Beats || Easy and Beginner Friendly || Hash Map || — [`Solution2395_FindSubarraysWithEqualSum_Approach1.java`](./Solution2395_FindSubarraysWithEqualSum_Approach1.java)

#### 📝 Explanation

**Intuition**

We want to check if any subarray sum of size 2 repeats.

As we iterate through the array, we calculate the sum of each pair of consecutive elements.

We can store each sum in a hash map (Python dict, Java HashMap, C++ unordered_map).

If a sum is seen more than once, we return true.
**Approach**

1. We want to check if any subarray sum of size 2 repeats.

2. As we iterate through the array, we calculate the sum of each pair of consecutive elements.

3. We can store each sum in a hash map (Python dict, Java HashMap, C++ unordered_map).

4. If a sum is seen more than once, we return true.
**Complexity**

Time Complexity: O(n) — iterate through the array once.

Space Complexity: O(n) — store sums in the hash map.

_Explanation source: [original post](https://leetcode.com/problems/find-subarrays-with-equal-sum/solutions/7089114/)_

```java
import java.util.*;

public class Solution2395_FindSubarraysWithEqualSum_Approach1 {
    public boolean findSubarrays(int[] nums) {
        if(nums.length < 2) return false;
        
        Map<Integer, Integer> freq = new HashMap<>();
        
        for(int i = 0; i < nums.length - 1; i++){
            int sum = nums[i] + nums[i + 1];
            if(freq.getOrDefault(sum, 0) > 0){
                return true;
            }
            freq.put(sum, freq.getOrDefault(sum, 0) + 1);
        }
        
        return false;
    }
}
```

### 💡 Approach 2: Hash Set of Adjacent Sums | C++ Java Python JS — [`Solution2395_FindSubarraysWithEqualSum_Approach2.java`](./Solution2395_FindSubarraysWithEqualSum_Approach2.java)

#### 📝 Explanation

**Intuition**

**A subarray of length 2 is just an adjacent pair, so the question is whether any pair sum shows up twice.** Two different starting indices with the same sum is exactly a repeated value in the list of pair sums.

**Approach**

Walk `i` from `0` to `n - 2` and look at `s = nums[i] + nums[i+1]`. The hash map `x` remembers the sums seen so far: if `x[s]` is already `1`, return `true`, otherwise set `x[s] = 1` and move on. If the loop ends, return `false`.

For `nums = [3,1,5,2,4]` the sums are `4, 6, 7, 6`. The fourth sum, `2 + 4 = 6`, matches the second, `1 + 5 = 6`, so the answer is **true**.

*Can the two subarrays overlap?* Yes. In `[0,0,0]` both pairs sum to `0`, and they share the middle element. Each starting index is visited once, so a repeated sum always comes from two different starts.

*Can the sum overflow `int`?* Each value is within `[-10^9, 10^9]`, so a pair sum stays within `[-2 * 10^9, 2 * 10^9]`, which fits in a 32-bit `int`.

**Complexity**

- Time complexity: $O(n)$ -- one pass, each map lookup and insert is $O(1)$ on average
- Space complexity: $O(n)$ -- up to $n - 1$ stored sums

_Explanation source: [original post](https://leetcode.com/problems/find-subarrays-with-equal-sum/solutions/8648962/)_

```java
import java.util.*;

public class Solution2395_FindSubarraysWithEqualSum_Approach2 {
    public boolean findSubarrays(int[] nums) {
        Map<Integer, Integer> x = new HashMap<>();
        for (int i = 0; i < nums.length - 1; i++) {
            if (x.getOrDefault(nums[i] + nums[i + 1], 0) != 0) return true;
            else x.put(nums[i] + nums[i + 1], 1);
        }
        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2395_FindSubarraysWithEqualSum_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2395_find_subarrays_with_equal_sum/java/Solution2395_FindSubarraysWithEqualSum_Approach1Test.java)
- [`Solution2395_FindSubarraysWithEqualSum_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2395_find_subarrays_with_equal_sum/java/Solution2395_FindSubarraysWithEqualSum_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
