<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2588 — Count the Number of Beautiful Subarrays

### *Bit Manipulation & Math · Array, Hash Table, Bit Manipulation, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2588** | 🟡 Medium | Array, Hash Table, Bit Manipulation, Prefix Sum | [`Solution2588_CountTheNumberOfBeautifulSubarrays_Approach1.java`](./Solution2588_CountTheNumberOfBeautifulSubarrays_Approach1.java) · [`Solution2588_CountTheNumberOfBeautifulSubarrays_Approach2.java`](./Solution2588_CountTheNumberOfBeautifulSubarrays_Approach2.java) | [Open Problem](https://leetcode.com/problems/count-the-number-of-beautiful-subarrays/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`. In one operation, you can:

  * Choose two different indices `i` and `j` such that `0 <= i, j < nums.length`.
  * Choose a non-negative integer `k` such that the `k^th` bit (**0-indexed**) in the binary representation of `nums[i]` and `nums[j]` is `1`.
  * Subtract `2^k` from `nums[i]` and `nums[j]`.



A subarray is **beautiful** if it is possible to make all of its elements equal to `0` after applying the above operation any number of times (including zero).

Return _the number of**beautiful subarrays** in the array_ `nums`.

A subarray is a contiguous **non-empty** sequence of elements within an array.

**Note** : Subarrays where all elements are initially 0 are considered beautiful, as no operation is needed.

**Example 1:**
    
    
    **Input:** nums = [4,3,1,2,4]
    **Output:** 2
    **Explanation:** There are 2 beautiful subarrays in nums: [4,_3,1,2_ ,4] and [_4,3,1,2,4_].
    - We can make all elements in the subarray [3,1,2] equal to 0 in the following way:
      - Choose [_3_ , 1, _2_] and k = 1. Subtract 2^1 from both numbers. The subarray becomes [1, 1, 0].
      - Choose [_1_ , _1_ , 0] and k = 0. Subtract 2^0 from both numbers. The subarray becomes [0, 0, 0].
    - We can make all elements in the subarray [4,3,1,2,4] equal to 0 in the following way:
      - Choose [_4_ , 3, 1, 2, _4_] and k = 2. Subtract 2^2 from both numbers. The subarray becomes [0, 3, 1, 2, 0].
      - Choose [0, _3_ , _1_ , 2, 0] and k = 0. Subtract 2^0 from both numbers. The subarray becomes [0, 2, 0, 2, 0].
      - Choose [0, _2_ , 0, _2_ , 0] and k = 1. Subtract 2^1 from both numbers. The subarray becomes [0, 0, 0, 0, 0].
    

**Example 2:**
    
    
    **Input:** nums = [1,10,4]
    **Output:** 0
    **Explanation:** There are no beautiful subarrays in nums.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: 🚀 Count Beautiful Subarrays using Prefix XOR + HashMap | Java  C++  Python  — [`Solution2588_CountTheNumberOfBeautifulSubarrays_Approach1.java`](./Solution2588_CountTheNumberOfBeautifulSubarrays_Approach1.java)

#### 📝 Explanation

**Intuition**

At first glance, checking every subarray would be **O(n²)** — too slow.

The key observation is:

> If two prefix XORs are equal, then the XOR of the subarray between them is **0**.

Why?
Because XOR cancels out:

So if:

Then:

That means instead of checking all subarrays, we just need to **count equal prefix XORs**.

---

**Approach**

1. Use a **HashMap** to store frequency of prefix XOR values.

2. Initialize:

3. Traverse the array:

   * Maintain running XOR → `presum`
   * If `presum` already exists in map:

     * It means we found subarrays with XOR = 0
     * Add its frequency to result
   * Update map with new frequency

4. Return total count

---

**Key Insight**

> “Same XOR again ⇒ everything in between cancels out ⇒ XOR = 0”

---

**Complexity**

* **Time complexity:**
  $$O(n)$$
  (Single pass through array)

* **Space complexity:**
  $$O(n)$$
  (HashMap stores prefix XORs)

---

**Important Note**

Use `long` for `count` ❗
Number of subarrays can be very large and may overflow `int`.

---

This pattern is very common:

* Subarray sum = k → Prefix Sum + HashMap
* Subarray XOR = 0 → Prefix XOR + HashMap

 Same idea, different operation!

---

**If you found this explanation helpful, please consider giving it an upvote ⭐ — it really keeps me motivated to create more beginner-friendly solutions!**

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-beautiful-subarrays/solutions/8133748/)_

```java
import java.util.*;

public class Solution2588_CountTheNumberOfBeautifulSubarrays_Approach1 {
    public long beautifulSubarrays(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);

        int presum = 0;
        long count = 0;

        for (int x : nums) {
            presum ^= x;

            int y = map.getOrDefault(presum, 0);
            count += y;

            map.put(presum, y + 1);
        }

        return count;
    }
}
```

### 💡 Approach 2: Easiest Java Solution!!! — [`Solution2588_CountTheNumberOfBeautifulSubarrays_Approach2.java`](./Solution2588_CountTheNumberOfBeautifulSubarrays_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-beautiful-subarrays/solutions/8596359/)_

```java
import java.util.*;

public class Solution2588_CountTheNumberOfBeautifulSubarrays_Approach2 {
    public long beautifulSubarrays(int[] nums) {
        Map<Integer,Integer> map = new HashMap<>();
        map.put(0,1);
        int prefix = 0;
        long res = 0;
        for(int num : nums)
        {
            prefix ^= num;
            int y = map.getOrDefault(prefix,0);
            res+=y;

            map.put(prefix,y+1);
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2588_CountTheNumberOfBeautifulSubarrays_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2588_count_the_number_of_beautiful_subarrays/java/Solution2588_CountTheNumberOfBeautifulSubarrays_Approach1Test.java)
- [`Solution2588_CountTheNumberOfBeautifulSubarrays_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2588_count_the_number_of_beautiful_subarrays/java/Solution2588_CountTheNumberOfBeautifulSubarrays_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
