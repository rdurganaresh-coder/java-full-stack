<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3434 — Maximum Frequency After Subarray Operation

### *Dynamic Programming · Array, Hash Table, Dynamic Programming, Greedy, Enumeration, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3434** | 🟡 Medium | Array, Hash Table, Dynamic Programming, Greedy, Enumeration, Prefix Sum | [`Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach1.java`](./Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach1.java) · [`Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach2.java`](./Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach2.java) · [`Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach3.java`](./Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-frequency-after-subarray-operation/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums` of length `n`. You are also given an integer `k`.

You perform the following operation on `nums` **once** :

  * Select a subarray `nums[i..j]` where `0 <= i <= j <= n - 1`.
  * Select an integer `x` and add `x` to **all** the elements in `nums[i..j]`.



Find the **maximum** frequency of the value `k` after the operation.

**Example 1:**

**Input:** nums = [1,2,3,4,5,6], k = 1

**Output:** 2

**Explanation:**

After adding -5 to `nums[2..5]`, 1 has a frequency of 2 in `[1, 2, -2, -1, 0, 1]`.

**Example 2:**

**Input:** nums = [10,2,3,4,5,5,4,3,2,2], k = 10

**Output:** 4

**Explanation:**

After adding 8 to `nums[1..9]`, 10 has a frequency of 4 in `[10, 10, 11, 12, 13, 13, 12, 11, 10, 10]`.

**Constraints:**

  * `1 <= n == nums.length <= 10^5`
  * `1 <= nums[i] <= 50`
  * `1 <= k <= 50`

---

## ☕ Java Solutions

### 💡 Approach 1: [Java/C++/Python] One Pass, O(n) — [`Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach1.java`](./Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach1.java)

#### 📝 Explanation

**Solution 1: Kadane**

Not sure if it's appropriate to name it as Kadane.

Pick a subarray, count the biggest frequency of any value.
For the rest part of this subarray, count the frequency of `k`.

This equals to:
Pick a subarray, find out the biggest gap between
the most frequent element and `k`.

The values range is small,
we can check the every element with kadane alogorithm.

Time `O(50n)`
Space `O(50)`
<br>

**Solution 2**

Same `res` mean the maximum increase from `count[k]`
But we can merge the usage of `cur` in solution 1 to `count`.

`count[a]` means the current number of `k,k,k,a,a,a...` sequence,
`k` first then `a`.

Time `O(n)`
Space `O(50)`

_Explanation source: [original post](https://leetcode.com/problems/maximum-frequency-after-subarray-operation/solutions/6329937/)_

```java
import java.util.*;

public class Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach1 {
    public int maxFrequency(int[] A, int k) {
            Map<Integer, Integer> count = new HashMap<>();
            for (int a : A) {
                count.put(a, count.getOrDefault(a, 0) + 1);
            }
    
            int res = 0;
            for (int b : count.keySet()) {
                res = Math.max(res, kadane(A, k, b));
            }
    
            return count.getOrDefault(k, 0) + res;
        }
    
        private int kadane(int[] A, int k, int b) {
            int res = 0, cur = 0;
            for (int a : A) {
                if (a == k) {
                    cur--;
                }
                if (a == b) {
                    cur++;
                }
                if (cur < 0) {
                    cur = 0;
                }
                res = Math.max(res, cur);
            }
            return res;
        }
}
```

### 💡 Approach 2: 100%Beat || Using HashMap || Counting Freq — [`Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach2.java`](./Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->
Initial Frequency Calculation: First, the frequency of k in the original array is calculated

Subarray Transformation: The next part of the solution is to simulate the effect of selecting a subarray and adding a number x to all elements in that subarray. The goal is to find subarrays that, after adding a specific number x, increase the frequency of k. To do this, the code iterates over all possible numbers v in the array (except k), and checks how adding x can result in a transformation that creates more ks.

Maximizing the Frequency of k: The variable curr_sum tracks the ongoing "balance" between occurrences of v and k.

If we encounter a v, we increase curr_sum because it's becoming more like k (after adding the appropriate x).
If we encounter k, we decrease curr_sum because we are subtracting the influence of k in the current subarray.
If at any point curr_sum becomes negative, it is reset to zero, as continuing with a negative sum wouldn't help maximize the result. The maximum value of curr_sum (temp_max) represents the largest potential increase in the frequency of k for that specific value v.

This loop runs for all values of v (from 1 to 50), ensuring that every possible subarray transformation is considered.

Final Result: After iterating through all values of v, the maximum possible increase in the frequency of k is stored in max. The final frequency of k after the transformation is the sum of the initial frequency (k_freq) and the maximum increase (max):

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-frequency-after-subarray-operation/solutions/6329949/)_

```java
import java.util.*;

public class Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach2 {
    public static int solve(int[] nums, int k) {
        int k_freq = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i : nums) {
            map.put(i, map.getOrDefault(i, 0) + 1);
        }
        
        if (map.containsKey(k)) {
            k_freq += map.get(k);
        }
        
        int max = 0;
        
        for (int v = 1; v <= 50; v++) {
            if (v == k) continue;            
            int curr_sum = 0;
            int temp_max = 0;
            for (int num : nums) {
                if (num == v) {
                    curr_sum += 1;
                } else if (num == k) {
                    curr_sum -= 1;
                }

                if (curr_sum < 0) {
                    curr_sum = 0;
                }

                if (curr_sum > temp_max) {
                    temp_max = curr_sum;
                }
            }

            if (temp_max > max) {
                max = temp_max;
            }
        }

        int maxfreq = k_freq + max;
        return maxfreq;
    }

    public int maxFrequency(int[] nums, int k) {
        return solve(nums, k);
    }
}
```

### 💡 Approach 3: easy to understand — [`Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach3.java`](./Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach3.java)

```java
import java.util.*;

public class Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach3 {
    public int maxFrequency(int[] nums, int k) {
       
        int[][] frq = new int[50][];// inner array: 0 -> counter(increment), 
        //1 -> count of K, 2 -> frq Of value - CntK(index[1]), reset array if 2 index value goes negative;
        
        int cntK = 0, max = 1;

       
        for(int i = 0; i < nums.length; i++){

            if(nums[i] == k){cntK++;continue;}

            int[] curr = frq[nums[i] - 1];

            if(curr == null || curr[0] == -100 || (curr != null && (curr[0] - (cntK - curr[1]) <= 0))) {
                
                frq[nums[i] - 1] = new int[]{1, cntK, 1};//frq, cntK, difference

            }else{

                curr[0]++;curr[2] = curr[0] - (cntK - curr[1]);

                if( curr[2] > max ){

                    max = curr[2];
                }
                
                if(curr[2] <= 0){curr[0] = -100;}//-100 -> reset(if count of k is more)

            }

       }
       return (max + cntK > nums.length) ? nums.length : max + cntK;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3434_maximum_frequency_after_subarray_operation/java/Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach1Test.java)
- [`Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3434_maximum_frequency_after_subarray_operation/java/Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach2Test.java)
- [`Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3434_maximum_frequency_after_subarray_operation/java/Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
