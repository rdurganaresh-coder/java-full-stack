<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1590 — Make Sum Divisible by P

### *Arrays, Hashing & Greedy · Array, Hash Table, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1590** | 🟡 Medium | Array, Hash Table, Prefix Sum | [`Solution1590_MakeSumDivisibleByP_Approach1.java`](./Solution1590_MakeSumDivisibleByP_Approach1.java) · [`Solution1590_MakeSumDivisibleByP_Approach2.java`](./Solution1590_MakeSumDivisibleByP_Approach2.java) · [`Solution1590_MakeSumDivisibleByP_Approach3.java`](./Solution1590_MakeSumDivisibleByP_Approach3.java) | [Open Problem](https://leetcode.com/problems/make-sum-divisible-by-p/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of positive integers `nums`, remove the **smallest** subarray (possibly **empty**) such that the **sum** of the remaining elements is divisible by `p`. It is **not** allowed to remove the whole array.

Return _the length of the smallest subarray that you need to remove, or_`-1` _if it's impossible_.

A **subarray** is defined as a contiguous block of elements in the array.

**Example 1:**
    
    
    **Input:** nums = [3,1,4,2], p = 6
    **Output:** 1
    **Explanation:** The sum of the elements in nums is 10, which is not divisible by 6. We can remove the subarray [4], and the sum of the remaining elements is 6, which is divisible by 6.
    

**Example 2:**
    
    
    **Input:** nums = [6,3,5,2], p = 9
    **Output:** 2
    **Explanation:** We cannot remove a single element to get a sum divisible by 9. The best way is to remove the subarray [5,2], leaving us with [6,3] with sum 9.
    

**Example 3:**
    
    
    **Input:** nums = [1,2,3], p = 3
    **Output:** 0
    **Explanation:** Here the sum is 6. which is already divisible by 3. Thus we do not need to remove anything.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * `1 <= p <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1590_MakeSumDivisibleByP_Approach1.java`](./Solution1590_MakeSumDivisibleByP_Approach1.java)

```java
import java.util.*;

public class Solution1590_MakeSumDivisibleByP_Approach1 {

    public int minSubarray(int[] nums, int p) {
        int n = nums.length;
        long totalSum = 0;

        // Calculate the total sum
        for (int num : nums) {
            totalSum += num;
        }

        // If the total sum is already divisible by p, no subarray needs to be removed
        if (totalSum % p == 0) return 0;

        int minLen = n; // Initialize minLen to the size of the array

        // Try removing every possible subarray
        for (int start = 0; start < n; ++start) {
            long subSum = 0; // Initialize subarray sum
            for (int end = start; end < n; ++end) {
                subSum += nums[end]; // Calculate the subarray sum

                // Check if removing this subarray makes the remaining sum divisible by p
                long remainingSum = (totalSum - subSum) % p;

                if (remainingSum == 0) {
                    minLen = Math.min(minLen, end - start + 1); // Update the smallest subarray length
                }
            }
        }

        // If no valid subarray is found, return -1
        return minLen == n ? -1 : minLen;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1590_MakeSumDivisibleByP_Approach2.java`](./Solution1590_MakeSumDivisibleByP_Approach2.java)

```java
import java.util.*;

public class Solution1590_MakeSumDivisibleByP_Approach2 {

    public int minSubarray(int[] nums, int p) {
        int n = nums.length;
        int totalSum = 0;

        // Step 1: Calculate total sum and target remainder
        for (int num : nums) {
            totalSum = (totalSum + num) % p;
        }

        int target = totalSum % p;
        if (target == 0) {
            return 0; // The array is already divisible by p
        }

        // Step 2: Use a hash map to track prefix sum mod p
        HashMap<Integer, Integer> modMap = new HashMap<>();
        modMap.put(0, -1); // To handle the case where the whole prefix is the answer
        int currentSum = 0;
        int minLen = n;

        // Step 3: Iterate over the array
        for (int i = 0; i < n; ++i) {
            currentSum = (currentSum + nums[i]) % p;

            // Calculate what we need to remove
            int needed = (currentSum - target + p) % p;

            // If we have seen the needed remainder, we can consider this subarray
            if (modMap.containsKey(needed)) {
                minLen = Math.min(minLen, i - modMap.get(needed));
            }

            // Store the current remainder and index
            modMap.put(currentSum, i);
        }

        // Step 4: Return result
        return minLen == n ? -1 : minLen;
    }
}
```

### 💡 Approach 3: ✅ EXPLAINED ✅ ⚡ C++, JAVA, PYTHON, RUST, JAVASCRIPT⚡ — [`Solution1590_MakeSumDivisibleByP_Approach3.java`](./Solution1590_MakeSumDivisibleByP_Approach3.java)

#### 📝 Explanation

**Code (Explanation Below)**

To make the sum of the array divisible by p, we need to remove the smallest subarray whose sum modulo p is equal to the overall remainder.

1. Compute the total sum of the array and take total % p.
This tells us how much extra remainder needs to be removed. Call this target.

2. If target is zero, the entire array is already divisible by p, so no subarray needs to be removed. Return 0.

3. Use prefix sums modulo p. As you move through the array, maintain prefix = current prefix sum % p.

4. For each prefix, you need an earlier prefix such that:
(current_prefix - earlier_prefix) % p == target
That difference represents the sum of a subarray you can remove.

5. Rearranging gives:
earlier_prefix % p == (current_prefix - target + p) % p.
Compute this value as need.

6. Store all seen prefix values in a hashmap with their earliest indices.
If need is found in the hashmap, compute the length of that removable subarray and update the minimum length.

7. Continue scanning, updating prefix and the hashmap.

8. If no valid removable subarray is found, return -1. Otherwise return the minimum length found.

This approach works in **LINEAR TIME** using a single scan and a map lookup for each position.

_Explanation source: [original post](https://leetcode.com/problems/make-sum-divisible-by-p/solutions/7382334/)_

```java
import java.util.*;

public class Solution1590_MakeSumDivisibleByP_Approach3 {
    public int minSubarray(int[] nums, int p) {
        long total = 0;
        for (int num : nums) total += num;

        long target = total % p;
        if (target == 0) return 0;

        Map<Integer, Integer> mMap = new HashMap<>();
        mMap.put(0, -1);

        long prefix = 0;
        int res = nums.length;

        for (int i = 0; i < nums.length; i++) {
            prefix = (prefix + nums[i]) % p;
            int need = (int)((prefix - target + p) % p);

            if (mMap.containsKey(need)) {
                res = Math.min(res, i - mMap.get(need));
            }

            mMap.put((int)prefix, i);
        }

        return res == nums.length ? -1 : res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1590_MakeSumDivisibleByP_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1590_make_sum_divisible_by_p/java/Solution1590_MakeSumDivisibleByP_Approach1Test.java)
- [`Solution1590_MakeSumDivisibleByP_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1590_make_sum_divisible_by_p/java/Solution1590_MakeSumDivisibleByP_Approach2Test.java)
- [`Solution1590_MakeSumDivisibleByP_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1590_make_sum_divisible_by_p/java/Solution1590_MakeSumDivisibleByP_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
