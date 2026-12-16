<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1862 — Sum of Floored Pairs

### *Binary Search · Array, Math, Binary Search, Counting, Enumeration, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1862** | 🔴 Hard | Array, Math, Binary Search, Counting, Enumeration, Prefix Sum | [`Solution1862_SumOfFlooredPairs_Approach1.java`](./Solution1862_SumOfFlooredPairs_Approach1.java) · [`Solution1862_SumOfFlooredPairs_Approach2.java`](./Solution1862_SumOfFlooredPairs_Approach2.java) · [`Solution1862_SumOfFlooredPairs_Approach3.java`](./Solution1862_SumOfFlooredPairs_Approach3.java) | [Open Problem](https://leetcode.com/problems/sum-of-floored-pairs/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums`, return the sum of `floor(nums[i] / nums[j])` for all pairs of indices `0 <= i, j < nums.length` in the array. Since the answer may be too large, return it **modulo** `10^9 + 7`.

The `floor()` function returns the integer part of the division.

**Example 1:**
    
    
    **Input:** nums = [2,5,9]
    **Output:** 10
    **Explanation:**
    floor(2 / 5) = floor(2 / 9) = floor(5 / 9) = 0
    floor(2 / 2) = floor(5 / 5) = floor(9 / 9) = 1
    floor(5 / 2) = 2
    floor(9 / 2) = 4
    floor(9 / 5) = 1
    We calculate the floor of the division for every pair of indices in the array then sum them up.
    

**Example 2:**
    
    
    **Input:** nums = [7,7,7,7,7,7,7]
    **Output:** 49
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: This Floor Sum Problem Made Me Rethink Prefix Sums 🤯  — [`Solution1862_SumOfFlooredPairs_Approach1.java`](./Solution1862_SumOfFlooredPairs_Approach1.java)

#### 📝 Explanation

**Example (This is better for understanding)**

**Problem**

We want
> sum of floor( nums[i]  /  nums[j] ) for all pairs (i, j)

**✅ Example**

`
| i | j | nums[i] | nums[j] | floor(nums[i]/nums[j]) |
| - | - | ------- | ------- | ---------------------- |
| 0 | 0 | 2       | 2       | 1                      |
| 0 | 1 | 2       | 5       | 0                      |
| 0 | 2 | 2       | 9       | 0                      |
| 1 | 0 | 5       | 2       | 2                      |
| 1 | 1 | 5       | 5       | 1                      |
| 1 | 2 | 5       | 9       | 0                      |
| 2 | 0 | 9       | 2       | 4                      |
| 2 | 1 | 9       | 5       | 1                      |
| 2 | 2 | 9       | 9       | 1                      |

✅ Total sum = 10

**Brute Force**

A simple `O(n²)` approach works for small `n`,but will TLE when `n = 1e5`.

**We need a optimized approach!!!**

---

---

**(optimized approach!!!)**

**1: Observation**

Let’s fix one number `nums[j]` (as **denominator**),
and observe how `floor(nums[i] / nums[j])` changes as `nums[i]` increases.

Suppose `nums[j] = 3`
| nums[i] range | floor(nums[i]/3) |
| ------------- | ---------------- |
| [0, 2]        | 0                |
| [3, 5]        | 1                |
| [6, 8]        | 2                |
| [9, 11]       | 3                |
| [12, 14]      | 4                |

🔁 Pattern:
Each range of length = `nums[j]` gives the **same quotient**.

So instead of checking every pair (i, j),
we can ****group numbers into ranges (buckets)**** of size nums[j].

**2: Frequency Array**

We’ll first count how many times each number appears.

Let `freq[x]` = number of times `x` appears in `nums`.

Example:

**3: Prefix Sum of Frequency**

> We now build a prefix sum array so we can quickly find
**how many numbers ≤ i exist**.

Now we can find count of elements in any range `[L, R]` using:
`count = prefix[R] - prefix[L - 1]
`
**✅ Works in O(1) time!**

**4: Observation for Each num**

**🔹 Case 1: num = 2**

| Range (l to r) | floor value | Count                 | Contribution |
| -------------- | ----------- | --------------------- | ------------ |
| [2, 3]         | 1           | prefix[3]-prefix[1]=1 | 1×1=1        |
| [4, 5]         | 2           | prefix[5]-prefix[3]=1 | 2×1=2        |
| [6, 7]         | 3           | prefix[7]-prefix[5]=0 | 3×0=0        |
| [8, 9]         | 4           | prefix[9]-prefix[7]=1 | 4×1=4        |

**✅ Total for num = 2 => 7 (1 + 2 + 0 + 4)**

**🔹 Case 2: num = 5**

| Range (l to r) | floor value | Count                 | Contribution |
| -------------- | ----------- | --------------------- | ------------ |
| [5, 9]         | 1           | prefix[9]-prefix[4]=2 | 1×2=2        |

**✅ Total for num = 5 => 2**

**🔹 Case 3: num = 9**

| Range (l to r) | floor value | Count                 | Contribution |
| -------------- | ----------- | --------------------- | ------------ |
| [9, 9]         | 1           | prefix[9]-prefix[8]=1 | 1×1=1        |

**✅ Total for num = 9 => 1**

**✅ Final Sum**

**Complexity**

- Time complexity: **$$O(max(nums) * log (max(nums)))$$**

- Space complexity: **$$O(max(nums))$$**

_Explanation source: [original post](https://leetcode.com/problems/sum-of-floored-pairs/solutions/7328948/)_

```java
import java.util.*;

// T.C: O(maxVal * log(maxVal))
// S.C: O(maxVal)
public class Solution1862_SumOfFlooredPairs_Approach1 {
    public int sumOfFlooredPairs(int[] nums) {
        long MOD = 1_000_000_007;
        int maxi = 100_001;
        int n = nums.length;

        long[] freq = new long[2 * maxi + 1];
        long maxVal = 0;

        // freq and maximum number
        for (int num : nums) {
            freq[num]++;
            maxVal = Math.max(maxVal, num);
        }

        // prefix sum
        for (int i = 1; i <= 2 * maxi; i++) {
            freq[i] += freq[i - 1];   // freq[i] = number of elements <= i
        }

        long sum = 0;
        for (int num = 1; num <= maxVal; num++) {
            if (freq[num] == freq[num - 1]) continue;  // skip numbers not in nums

            long countNum = freq[num] - freq[num - 1];  // frequency of num
            long floorValue = 1;

            while (floorValue * num <= maxVal) {
                long left = floorValue * num;
                long right = Math.min((floorValue + 1) * num - 1, maxVal);

                long countInRange = freq[(int)right] - freq[(int)left - 1];
                sum = (sum + (countNum * floorValue % MOD) * countInRange % MOD) % MOD;

                floorValue++;
            }
        }

        return (int)sum;
    }
}
```

### 💡 Approach 2: Simple Java Solution || Prefix Sum — [`Solution1862_SumOfFlooredPairs_Approach2.java`](./Solution1862_SumOfFlooredPairs_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/sum-of-floored-pairs/solutions/6724569/)_

```java
import java.util.*;

import java.util.Arrays;

public class Solution1862_SumOfFlooredPairs_Approach2 {
    public int sumOfFlooredPairs(int[] arr) {
        
    	int i,j,k,max,n=arr.length;
    	long sum=0,tot=0;
    	Arrays.sort(arr);
    	max=arr[n-1];
    	int count[]=new int[max+1];
    	for(i=0;i<n;i++)
    		count[arr[i]]++;
    	for(i=1;i<=max;i++)
    		count[i]+=count[i-1];
    	for(k=0;k<n;k++)
    	{
            if(k>0&&arr[k]-arr[k-1]==0)
                continue;
            i=arr[k];
    		for(j=2;j<=max/i+1;j++)
    		{
    			int lower=i*(j-1)-1;
    			int upper=i*(j)-1;
    			sum+=(count[Math.min(max, upper)]-count[lower])*(j-1);
    		}
    		tot+=sum*(count[i]-count[i-1]);
            sum=0;
    	}
        return (int)(tot%1000000007);
    }
}
```

### 💡 Approach 3: JAVA — [`Solution1862_SumOfFlooredPairs_Approach3.java`](./Solution1862_SumOfFlooredPairs_Approach3.java)

```java
import java.util.*;

public class Solution1862_SumOfFlooredPairs_Approach3 {
    public int sumOfFlooredPairs(int[] nums) {
        int N = (int) 1e5; // Maximum possible value in nums
        int mod = (int) 1e9 + 7; // Modulo value

        // Step 1: Create a frequency map to count occurrences of each number
        int[] frequencyMap = new int[N + 1];
        for (int num : nums) {
            frequencyMap[num]++;
        }

        // Step 2: Create a prefix sum array for the frequency map
        int[] prefixFreq = new int[N + 1];
        for (int i = 1; i <= N; i++) {
            prefixFreq[i] = prefixFreq[i - 1] + frequencyMap[i];
        }

        long total = 0; // Variable to store the final result

        // Step 3: Iterate through all possible numbers in the frequency map
        for (int i = 1; i <= N; i++) {
            if (frequencyMap[i] == 0) continue; // Skip if the number doesn't exist in nums

            long sum = 0; // Variable to store the sum of floor divisions for the current number i

            // Step 4: Iterate through all multiples of i
            for (int j = 1; i * j <= N; j++) {
                int lower = i * j - 1; // Lower bound of the range
                int upper = i * (j + 1) - 1; // Upper bound of the range

                // Step 5: Calculate the count of numbers in the range [lower + 1, upper]
                int count = prefixFreq[Math.min(N, upper)] - prefixFreq[lower];

                // Step 6: Add the contribution of this range to the sum
                sum += (long) count * j;
            }

            // Step 7: Multiply the sum by the frequency of i and add it to the total
            total = (total + (sum % mod) * frequencyMap[i]) % mod;
        }

        return (int) total; // Return the result modulo 1e9 + 7
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1862_SumOfFlooredPairs_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1862_sum_of_floored_pairs/java/Solution1862_SumOfFlooredPairs_Approach1Test.java)
- [`Solution1862_SumOfFlooredPairs_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1862_sum_of_floored_pairs/java/Solution1862_SumOfFlooredPairs_Approach2Test.java)
- [`Solution1862_SumOfFlooredPairs_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1862_sum_of_floored_pairs/java/Solution1862_SumOfFlooredPairs_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
