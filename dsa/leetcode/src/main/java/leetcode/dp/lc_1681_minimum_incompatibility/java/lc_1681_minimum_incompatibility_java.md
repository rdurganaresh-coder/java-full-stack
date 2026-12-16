<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1681 — Minimum Incompatibility

### *Dynamic Programming · Array, Hash Table, Dynamic Programming, Bit Manipulation, Bitmask*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1681** | 🔴 Hard | Array, Hash Table, Dynamic Programming, Bit Manipulation, Bitmask | [`Solution1681_MinimumIncompatibility_Approach1.java`](./Solution1681_MinimumIncompatibility_Approach1.java) · [`Solution1681_MinimumIncompatibility_Approach2.java`](./Solution1681_MinimumIncompatibility_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-incompatibility/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`​​​ and an integer `k`. You are asked to distribute this array into `k` subsets of **equal size** such that there are no two equal elements in the same subset.

A subset's **incompatibility** is the difference between the maximum and minimum elements in that array.

Return _the**minimum possible sum of incompatibilities** of the _`k` _subsets after distributing the array optimally, or return_`-1` _if it is not possible._

A subset is a group integers that appear in the array with no particular order.

**Example 1:**
    
    
    **Input:** nums = [1,2,1,4], k = 2
    **Output:** 4
    **Explanation:** The optimal distribution of subsets is [1,2] and [1,4].
    The incompatibility is (2-1) + (4-1) = 4.
    Note that [1,1] and [2,4] would result in a smaller sum, but the first subset contains 2 equal elements.

**Example 2:**
    
    
    **Input:** nums = [6,3,8,1,3,1,2,2], k = 4
    **Output:** 6
    **Explanation:** The optimal distribution of subsets is [1,2], [2,3], [6,8], and [1,3].
    The incompatibility is (2-1) + (3-2) + (8-6) + (3-1) = 6.
    

**Example 3:**
    
    
    **Input:** nums = [5,3,3,6,3,3], k = 3
    **Output:** -1
    **Explanation:** It is impossible to distribute nums into 3 subsets where no two elements are equal in the same subset.
    

**Constraints:**

  * `1 <= k <= nums.length <= 16`
  * `nums.length` is divisible by `k`
  * `1 <= nums[i] <= nums.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Most friendly solution for beginners to learn bitmasking and bitmask DP — [`Solution1681_MinimumIncompatibility_Approach1.java`](./Solution1681_MinimumIncompatibility_Approach1.java)

#### 📝 Explanation

**Approach**

First check if it is possible to divide the array into k subsets such that no two same values are in one subset i.e we need to create new subset for each same value. It means the maximum frequency in nums should be less than or equal to k.

I thought of sorting the array as it would be easy to skip duplicates later though here it works even without sorting.

Then anyone would think of a backtracking approach to solve these as the constraints are small to get an AC but there's a way we can optimize backtracking. Bitmasking is used to optimize backtracking. The reason for folks who don't get the why behind this is let's suppose you have 5 books and you want to choose 3 out of it then those 5 books can be represented by a binary representation of 5 bits in which you can set any 3 bits to choose 3 books.

Now, let's understand the current question, we have n array elements here and want to choose a subset such that there are no duplicate elements and the size = n/k of each subset. So, we need to set exactly n/k bits out of n bits, which can be easily done by checking for all masks.

I precomputed costs for all such valid masks and stored them in a map as (mask, cost). The msb and lsb stuff is nothing but just to check which highest bit is set and which lowest bit is set as here we need to find difference between max-min in a subset, and I had previously sorted the array so don't need to check all pairs.

Then comes the main part, bitmask dp, here all we do is use our precomputed map to find k subsets i.e k masks such that they are non-overlapping and cover all the elements.

For each mask, if the number of set bits are not divisible by n/k (group size) then we cannot create a valid subset as we had already ensured just subsets with size n/k are stored in costM map, so some a + b to be divisible by k when b is divisible k , a must be divisible by k so the extra if condition.

Now, we need to find such a subMask which is non-overlapping with our current mask, if yes then find the new mask as OR of both masks and the cost for this would cost for mask + the precomputed cost for submask.

**Complexity**

- Time complexity:
Precomputation (costM building):

Iterating all masks → O(2^n)
For each mask, scanning all n bits → O(n)
Total: O(n * 2^n)

DP:

Outer loop over all masks → O(2^n)
Inner loop over costM — how many valid submasks of size grpSi exist? In the worst case this is C(n, grpSi), but bounded by O(2^n)
Total: O(4^n) in the worst case

So overall: O(4^n)

- Space complexity: O(2^n)

_Explanation source: [original post](https://leetcode.com/problems/minimum-incompatibility/solutions/7694346/)_

```java
import java.util.*;

public class Solution1681_MinimumIncompatibility_Approach1 {
    public int minimumIncompatibility(int[] nums, int k) {
        Arrays.sort(nums);
        Map<Integer, Integer> map = new HashMap<>();
        int maxF = 0;

        for (int x : nums) {
            map.put(x, map.getOrDefault(x, 0) + 1);
            maxF = Math.max(maxF, map.get(x));
        }

        if (maxF > k)
            return -1;

        int n = nums.length;
        int grpSi = n / k;
        int total = (1 << n);
        Map<Integer, Integer> costM = new HashMap<>(); // (mask, cost)

        for (int mask = 0; mask < total; mask++) {
            if (Integer.bitCount(mask) != grpSi)
                continue;

            Set<Integer> set = new HashSet<>();
            boolean canTake = true;

            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    if(set.contains(nums[i])) canTake = false;
                    set.add(nums[i]);
                }
            }

            if(!canTake) continue;

            int msb = -1, lsb = -1;

            for (int j = n - 1; j >= 0; j--) {
                if ((mask & (1 << j)) != 0) {
                    msb = j;
                    break;
                }
            }

            for (int j = 0; j < n; j++) {
                if ((mask & (1 << j)) != 0) {
                    lsb = j;
                    break;
                }
            }

            if(lsb == -1 || msb == -1) continue;

            costM.put(mask, nums[msb] - nums[lsb]);

        }

        int[] dp = new int[total];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;

        for(int mask = 0; mask < total; mask++) {
            if(dp[mask] == Integer.MAX_VALUE) continue;

            if(Integer.bitCount(mask) % grpSi != 0) continue;

            for(int subMask: costM.keySet()) {
                if((mask & subMask) != 0) continue;

                int nMask = (mask | subMask);
                dp[nMask] = Math.min(dp[nMask], dp[mask] + costM.get(subMask));
            }
        }

        return dp[total-1] == Integer.MAX_VALUE ? -1 : dp[total-1];
    }
}
```

### 💡 Approach 2:  JAVA || No Bitmask | Backtracking || Beats 100%🔥🔥 — [`Solution1681_MinimumIncompatibility_Approach2.java`](./Solution1681_MinimumIncompatibility_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/minimum-incompatibility/solutions/7642809/)_

```java
import java.util.*;

public class Solution1681_MinimumIncompatibility_Approach2 {
    int ans = Integer.MAX_VALUE;
    int subsetSize;

    public int minimumIncompatibility(int[] nums, int k) {
        int n = nums.length;
        if (k == n) return 0;

        // Early exit: Pigeonhole principle for duplicates
        int[] count = new int[n + 1];
        for (int x : nums) {
            count[x]++;
            if (count[x] > k) return -1;
        }

        // Sorting is critical for the running sum optimization
        Arrays.sort(nums);
        subsetSize = n / k;

        // State trackers for k sets
        int[] size = new int[k];
        int[] min = new int[k];
        int[] max = new int[k];
        boolean[][] hasVal = new boolean[k][n + 1]; 

        backtrack(nums, 0, size, min, max, hasVal, 0);

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }

    private void backtrack(int[] nums, int i, int[] size, int[] min, int[] max, boolean[][] hasVal, int currentIncomp) {
        // Base Case: All elements successfully placed
        if (i == nums.length) {
            ans = Math.min(ans, currentIncomp);
            return;
        }

        //  If the running incompatibility is already worse than our best so far, stop.
        if (currentIncomp >= ans) return;

        int val = nums[i];

        // buckets
        for (int j = 0; j < size.length; j++) {
            //  Don't overfill buckets, don't allow duplicate values in the same bucket
            if (size[j] == subsetSize || hasVal[j][val]) continue;

            // Identical empty buckets. 
            // If the previous bucket is empty, placing the first element in *this* bucket 
            // is effectively the exact same state. Skip to avoid redundant permutations.
            if (j > 0 && size[j] == 0 && size[j - 1] == 0) continue;

            // Backup state for backtracking
            int oldMin = min[j];
            int oldMax = max[j];

            int newIncomp = currentIncomp;
            
            // Calculate new incompatibility
            if (size[j] == 0) {
                min[j] = val;
                max[j] = val;
                // A single element has 0 incompatibility, so newIncomp doesn't change
            } else {
                // Since `nums` is sorted ascending, `val` is strictly >= `oldMax`.
                // The bucket's incompatibility increases by the difference between the new max and old max.
                newIncomp += (val - oldMax);
                max[j] = val;
            }

            // Apply changes
            size[j]++;
            hasVal[j][val] = true;

            // Recurse
            backtrack(nums, i + 1, size, min, max, hasVal, newIncomp);

            // Backtrack (undo changes)
            size[j]--;
            hasVal[j][val] = false;
            min[j] = oldMin;
            max[j] = oldMax;

            // If we just started a brand new bucket with this 'val',
            // there's no point in trying to start a different brand new bucket 
            // with the same 'val' in this loop.
            if (size[j] == 0) break;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1681_MinimumIncompatibility_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1681_minimum_incompatibility/java/Solution1681_MinimumIncompatibility_Approach1Test.java)
- [`Solution1681_MinimumIncompatibility_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1681_minimum_incompatibility/java/Solution1681_MinimumIncompatibility_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
