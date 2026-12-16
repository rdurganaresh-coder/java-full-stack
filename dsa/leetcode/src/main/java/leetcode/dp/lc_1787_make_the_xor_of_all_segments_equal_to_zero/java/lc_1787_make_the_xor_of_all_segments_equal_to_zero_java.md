<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1787 — Make the XOR of All Segments Equal to Zero

### *Dynamic Programming · Array, Hash Table, Dynamic Programming, Bit Manipulation, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1787** | 🔴 Hard | Array, Hash Table, Dynamic Programming, Bit Manipulation, Counting | [`Solution1787_MakeTheXorOfAllSegmentsEqualToZero_Approach1.java`](./Solution1787_MakeTheXorOfAllSegmentsEqualToZero_Approach1.java) · [`Solution1787_MakeTheXorOfAllSegmentsEqualToZero_Approach2.java`](./Solution1787_MakeTheXorOfAllSegmentsEqualToZero_Approach2.java) | [Open Problem](https://leetcode.com/problems/make-the-xor-of-all-segments-equal-to-zero/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums`​​​ and an integer `k`​​​​​. The XOR of a segment `[left, right]` where `left <= right` is the `XOR` of all the elements with indices between `left` and `right`, inclusive: `nums[left] XOR nums[left+1] XOR ... XOR nums[right]`.

Return _the minimum number of elements to change in the array_ such that the `XOR` of all segments of size `k`​​​​​​ is equal to zero.

**Example 1:**
    
    
    **Input:** nums = [1,2,0,3,0], k = 1
    **Output:** 3
    **Explanation:** Modify the array from [_**1**_ ,_**2**_ ,0,_**3**_ ,0] to from [_**0**_ ,_**0**_ ,0,_**0**_ ,0].
    

**Example 2:**
    
    
    **Input:** nums = [3,4,5,2,1,7,3,4,7], k = 3
    **Output:** 3
    **Explanation:** Modify the array from [3,4,**_5_** ,**_2_** ,**_1_** ,7,3,4,7] to [3,4,**_7_** ,**_3_** ,**_4_** ,7,3,4,7].
    

**Example 3:**
    
    
    **Input:** nums = [1,2,4,1,2,5,1,2,6], k = 3
    **Output:** 3
    **Explanation:** Modify the array from [1,2,**_4,_** 1,2,**_5_** ,1,2,**_6_**] to [1,2,**_3_** ,1,2,**_3_** ,1,2,**_3_**].

**Constraints:**

  * `1 <= k <= nums.length <= 2000`
  * `​​​​​​0 <= nums[i] < 2^10`

---

## ☕ Java Solutions

### 💡 Approach 1: 1787. Make the XOR of All Segments Equal to Zero solution, Beats 💯% 📈 — [`Solution1787_MakeTheXorOfAllSegmentsEqualToZero_Approach1.java`](./Solution1787_MakeTheXorOfAllSegmentsEqualToZero_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/make-the-xor-of-all-segments-equal-to-zero/solutions/4572089/)_

```java
import java.util.*;

public class Solution1787_MakeTheXorOfAllSegmentsEqualToZero_Approach1 {
    public int minChanges(int[] nums, int k) {

        int n = nums.length;
        int MAX = 1024;
        int INF = 1_000_000_000;
        int[][] freq = new int[k][MAX];
        int[] size = new int[k];

        for (int i = 0; i < n; i++) {
            int group = i % k;
            freq[group][nums[i]]++;
            size[group]++;
        }
        int[] dp = new int[MAX];
        Arrays.fill(dp, INF);
        dp[0] = 0;
        for (int group = 0; group < k; group++) {
            int[] next = new int[MAX];
            int minPrevious = INF;
            for (int x : dp)
                minPrevious = Math.min(minPrevious, x);
            Arrays.fill(
                    next,
                    minPrevious + size[group]);

            for (int value = 0; value < MAX; value++) {
                int count = freq[group][value];
                if (count == 0)
                    continue;
                int changeCost = size[group] - count;
                for (int xor = 0; xor < MAX; xor++) {
                    if (dp[xor] == INF)
                        continue;
                    int newXor = xor ^ value;
                    next[newXor] = Math.min(
                            next[newXor],
                            dp[xor] + changeCost);
                }
            }
            dp = next;
        }
        return dp[0];
    }
}
```

### 💡 Approach 2: Indices in same residue class mod k must have the same value. — [`Solution1787_MakeTheXorOfAllSegmentsEqualToZero_Approach2.java`](./Solution1787_MakeTheXorOfAllSegmentsEqualToZero_Approach2.java)

```java
import java.util.*;

public class Solution1787_MakeTheXorOfAllSegmentsEqualToZero_Approach2 {
    public int minChanges(int[] nums, int k) {
          /*only way to make xor = 0 is y xor y, 
          so need nums[left] = nums[right+1] for all segments, 
          as when nums[left] leaves the xor winddow aand look at tnextt from left+1 to right+1, 
          this also must be 0 and if original window xor was 0, then nums[left] = nums[right+1].
          This is for all values that leave tthe xor window at sum point so for all indices < n-k

          so for all i < n-k, need nums[i] = nums[i+k]
          all values with indices in the same congruence class modulo k must be the same
          the xor of every congruence classes value together must be 0.

          every congruence/residue class will appear floor(n/k) or floor(n/k) + 1 times inn the array
          to minimize changes, we waant to minimizes changes to congruencee class values from their originals.
          can keep a count of every number that occurs for each congruence class cnt[i][num] where i is congruence, and num is some number to retrieve its count
          the "cost" of channging an individual congruence class to a given int num is count of total = floor((n + k - i - 1)/k) minus the count of curr num .
          So cost of changing to num = 1 + floor((n-i-1)/k) - cnt[i][num]
          since nums are initially bounded within first 10 bits, there is neveer any reason to exceed this, as it introduces unnecessary bits which in the best case would be just 
          as efficientt as not introducing them, as could just introduce more to cancel each other but wouldn't help with lower aalready present bits.

          So every inndex can go between 0 <= num < 2^10. This gives 1024 differentt change possibilities for each index.

          if prrocess chhanges from congruence class 0 up, can store a mask representign xor of different change states which will 
          end up determining the final change state

          let dp[i][mask] = the min cost of reaching cumXor mask from congruence class 0 to i-1
          dp[i+1][mask] = MIN(dp[i][mask ^ num] + cost of changing ith res class to num) (min over all nums)
          this requires the min over all different nums, which would be an eextra 1024 ops leading to O(1024^2 * k), very expensive, ideally reduce search space. 
          
          Observe: for most values, the cost of changing should be the same, that is the size of the entire residue class (as most values aappear never in residue class
          so cost of change is simply dp[i][mask ^ num] + residue class size of i, as all elements are changing to num)

          The exceptions to this are the values that do appear in the residue class.
          Since size is on order of n/k, there are on the order of n/k possible exceptions per class in worst case.

          This means can set a sort of default for dp[i+1][mask] as ith residue class size + MIN(dp[i][mask] for all possible masks), then 
          only have to iterate through O(n/k) values that could appear in ith residue class

            if maintain the min for a dp[i] state across all masks (easy enough in extra simple O(1024) compute per itr, adding up to 
            total of O(k*1024) comppute (much better than k*1024^2)), then only have to do the extra O(n/k) iterations

            this gives O(k*1024 + (n/k)*1024*k) = O(k*1024 + n*1024), since k <= n, this is O(n*1024).
            
            thus have worst case complexity O(n*1024)
        
          */

        int n = nums.length;
        int[][] cnt = new int[k][1024];
        int[][] numsInResidueClass = new int[k][n/k + 2];
        for(int i = 0; i < n; i++) {
            cnt[i % k][nums[i]]++;
        }
        
        for(int i = 0; i < k; i++) {
            int idx = 0;
            for(int num = 0; num < 1024; num++) {
                if(cnt[i][num] == 0) continue;
                numsInResidueClass[i][idx++] = num;
            }
            numsInResidueClass[i][idx] = -1; //mark end of nums in class (so can exit after iterated to this point)
        }


        int[][] dp = new int[2][1024];
        Arrays.fill(dp[0], (int)1e9);
        dp[0][0] = 0;
        int min = 0;
        for(int i = 0; i < k; i++) {
            int classSize = 1 + (n-i-1)/k;
            int currMin = Integer.MAX_VALUE;
            for(int mask = 0; mask < 1024; mask++) {
                dp[1][mask] = min + classSize;
                for(int num : numsInResidueClass[i]) {
                    if(num == -1) break;
                    dp[1][mask] = Math.min(dp[1][mask], dp[0][mask ^ num] + classSize - cnt[i][num]);
                }
                currMin = Math.min(currMin, dp[1][mask]);
            }
            int[] temp = dp[1];
            dp[1] = dp[0];
            dp[0] = temp;
            min = currMin;
        }

        return dp[0][0];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1787_MakeTheXorOfAllSegmentsEqualToZero_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1787_make_the_xor_of_all_segments_equal_to_zero/java/Solution1787_MakeTheXorOfAllSegmentsEqualToZero_Approach1Test.java)
- [`Solution1787_MakeTheXorOfAllSegmentsEqualToZero_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1787_make_the_xor_of_all_segments_equal_to_zero/java/Solution1787_MakeTheXorOfAllSegmentsEqualToZero_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
