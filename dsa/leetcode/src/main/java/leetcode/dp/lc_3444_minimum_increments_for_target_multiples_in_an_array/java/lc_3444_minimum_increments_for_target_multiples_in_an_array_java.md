<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3444 — Minimum Increments for Target Multiples in an Array

### *Dynamic Programming · Array, Math, Dynamic Programming, Bit Manipulation, Number Theory, Bitmask*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3444** | 🔴 Hard | Array, Math, Dynamic Programming, Bit Manipulation, Number Theory, Bitmask | [`Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach1.java`](./Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach1.java) · [`Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach2.java`](./Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach2.java) · [`Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach3.java`](./Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-increments-for-target-multiples-in-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two arrays, `nums` and `target`.

In a single operation, you may increment any element of `nums` by 1.

Return **the minimum number** of operations required so that each element in `target` has **at least** one multiple in `nums`.

**Example 1:**

**Input:** nums = [1,2,3], target = [4]

**Output:** 1

**Explanation:**

The minimum number of operations required to satisfy the condition is 1.

  * Increment 3 to 4 with just one operation, making 4 a multiple of itself.



**Example 2:**

**Input:** nums = [8,4], target = [10,5]

**Output:** 2

**Explanation:**

The minimum number of operations required to satisfy the condition is 2.

  * Increment 8 to 10 with 2 operations, making 10 a multiple of both 5 and 10.



**Example 3:**

**Input:** nums = [7,9,10], target = [7]

**Output:** 0

**Explanation:**

Target 7 already has a multiple in nums, so no additional operations are needed.

**Constraints:**

  * `1 <= nums.length <= 5 * 10^4`
  * `1 <= target.length <= 4`
  * `target.length <= nums.length`
  * `1 <= nums[i], target[i] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: [Java/C++/Python] Easy and Concise | Beats 100% | Full Explanation — [`Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach1.java`](./Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach1.java)

#### 📝 Explanation

**Step-by-Step Explanation**

1. **Understanding the Problem**:
We are given two arrays:

   - `nums[]`: Represents numbers we can modify.

   - `target[]`: Contains numbers for which we need to adjust elements in `nums` so that their LCM constraints are met.

The goal is to **modify elements in** `nums[]` by incrementing them to make them **multiples of LCMs of subsets of** `target[]` while minimizing the total increment cost.

---

2. **Using Bitmasking to Represent Subsets**:
   - Since `target` has `m` elements, we can represent its subsets using a **bitmask of size** `m`.

   - `1 << m` represents `2^m` subsets.

   - Example for `m = 3` (`target = [a, b, c]`):
`000` → Empty set `{}`.
`001` → `{c}`
`010` → `{b}`
`011` → `{b, c}`
`100` → `{a}`
`111` → `{a, b, c}` (full set).

Each subset is represented as a bitmask, where:

   - `1` means the element is included.
   - `0` means it is not included.

---

3. **Precomputing LCMs for Subsets**:
   - We compute the LCM of each subset of `target` and store it in `lcmArr[mask]`.

   - This allows us to quickly access LCM values when updating the DP table.

Example for `target = [3, 4, 6]`:

---

4. **Using Dynamic Programming**:
We define `dp[mask]` as the minimum cost to satisfy the subset `mask`.

    A. **Base Case**:

    - `dp[0] = 0` (No constraints, so no cost).
    - `dp[mask] = INF` for all other subsets.

    B. **Processing `nums[]` one by one**:

    - We create a new `newdp` array (copy of previous `dp`).
    - We iterate over each subset mask (from `1` to `2^m - 1`).
    - For each subset, we retrieve its `LCM`.
    - Compute how much we need to increment `x` to make it a multiple of LCM.
    - Update DP: Merge this subset with previous subsets and store the minimum cost.

---

5. **Transition Formula**:
For each `x` in `nums`:

    - Compute remainder `r = x % L`
    - Compute increment cost:
        - If `r == 0`, `cost = 0`
        - Else, `cost = L - r` (increment `x` to the next multiple of `L`)
    - Update `dp[newMask]`:
`
    - Where `newMask = old | mask` (merging subsets).

---

6. **Final Answer**:
    - The answer is `dp[fullMask]`, where `fullMask = (1 << m) - 1`, representing the subset `{a, b, c, ..., m}`.
    - This is the minimum cost needed to satisfy **all** conditions.

---

7. **Time Complexity Analysis**:
    - Precompute LCM for subsets → `O(m * 2^m)`
    - Iterate over nums → `O(n * 2^m * 2^m)`
    - Total Complexity: `O(n * m * 2^m)`, feasible for `m ≤ 10`.

---

8. **Example Walkthrough**:

**Bitmask Representation of** `target`:

**Processing** `nums[]`:
1. Processing `6`
- It’s already a multiple of `3` and `6`.
- It needs `+2` to become a multiple of `4`.
- Update `dp` accordingly.

2. Processing `12`

- It’s a multiple of `4`, `3`, and `6` → No change needed.

3. Processing `15`

- Needs `+3` to become a multiple of `3`, `6`, `4`.
- Update `dp` accordingly.

---

**Summary**
- **We use bitmasking** to represent subsets of `target`.
- **We precompute LCM** values to optimize lookup.
- **We use DP** to track the minimum cost to adjust `nums[]`.
- **The final answer is in** `dp[fullMask]`, which stores the minimum cost to satisfy all constraints.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-increments-for-target-multiples-in-an-array/solutions/6360437/)_

```java
import java.util.*;

public class Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach1 {
    public int minimumIncrements(int[] nums, int[] target) {
        int m = target.length;
        int fullMask = (1 << m) - 1;
        long[] lcmArr = new long[1 << m];
        for (int mask = 1; mask < (1 << m); mask++) {
            long L = 1;
            for (int j = 0; j < m; j++) {
                if ((mask & (1 << j)) != 0) {
                    L = lcm(L, target[j]);
                }
            }
            lcmArr[mask] = L;
        }
        long INF = Long.MAX_VALUE / 2;
        long[] dp = new long[1 << m];
        for (int i = 0; i < (1 << m); i++) {
            dp[i] = INF;
        }
        dp[0] = 0;
        for (int x : nums) {
            long[] newdp = dp.clone();
            for (int mask = 1; mask < (1 << m); mask++) {
                long L = lcmArr[mask];
                long r = x % L;
                long cost = (r == 0 ? 0 : L - r);
                for (int old = 0; old < (1 << m); old++) {
                    int newMask = old | mask;
                    newdp[newMask] = Math.min(newdp[newMask], dp[old] + cost);
                }
            }
            dp = newdp;
        }
        return (int) dp[fullMask];
    }

    private long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    private long lcm(long a, long b) {
        return a / gcd(a, b) * b;
    }}
```

### 💡 Approach 2: DP with BitMasking || O(16*16*n) || Must check || LCM of set bits indexed element — [`Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach2.java`](./Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach2.java)

#### 📝 Explanation

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(16*16*n)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/minimum-increments-for-target-multiples-in-an-array/solutions/6359974/)_

```java
import java.util.*;

public class Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach2 {
    static public int minimumIncrements(int[] nums, int[] target) {
        Long[][] dp = new Long[nums.length + 1][(1 << target.length)];
        long ans = solve(0, nums, target, 0, dp);
        return (int) ans;
    }

    static long solve(int i, int[] arr, int[] target, int mask, Long[][] dp) {
        int want = (1 << target.length) - 1;
        if (dp[i][mask] != null) {
            return dp[i][mask];
        }

        if (i == arr.length) {
            if (mask == want) return 0;
            return 100000;
        }

        int current = want & ~mask;
        long ans = 100000, min = 100000;

        for (int j = current; j > 0; j = ((j - 1) & current)) {
            long lcm = LCM(j, target);
            long x = (long) (Math.ceil(arr[i] / (lcm * 1.0)));
            ans = ((lcm * x) - arr[i]) + solve(i + 1, arr, target, mask | j, dp);
            min = Math.min(min, ans);
        }

        long notConsider = solve(i + 1, arr, target, mask, dp);
        long result = Math.min(min, notConsider);
        dp[i][mask] = result;
        return result;
    }

    static long LCM(int mask, int[] target) {
        ArrayList<Long> l = new ArrayList<>();
        for (int i = 0; i < target.length; i++) {
            if ((mask & (1 << i)) != 0) {
                l.add((long) target[i]);
            }
        }

        if (l.size() == 1) return l.get(0);

        long lcm = l.get(0);
        for (int i = 1; i < l.size(); i++) {
            lcm = (lcm * l.get(i)) / gcd(lcm, l.get(i));
        }
        return lcm;
    }

    static long gcd(long a, long b) {
        if (a == 0) return b;
        return gcd(b % a, a);
    }
}
```

### 💡 Approach 3: Java DP — [`Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach3.java`](./Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
If target length is 1, then just go through nums and find each value's cost, return the min one.
If target legnth is 2, then need at least n * 3 dp value (or 3 value since we only need prev's value, not other historical ones):
First one: save the cost to make the target[0]'s multiplier.
Second one: save the cost to make the target[1]'s multiplier.
Third one: save the cost to fit both.
For first value in nums, the
first value dp[01(binary)]: cost to make nums[0] to fit target[0]
second value dp[10]: cost to make nums[0] to fit target[1]
last value dp[11]: cost to make nums[0] to fit both target[0] and target[1] (fit lcm of target[0] and target[1]).
For the other's values (index j) in nums:
dp[01]: check the cost to make nums[j] to fit target[0], if it is lower then existing one, update it.
dp[10]: check the cost to make nums[j] to fit target[1]
dp[11]: There are 3 ways to make it:
1, make nums[j] to fit lcm, if the cost is lower then dp[11], use it.
2, make nums[j] to fit target[0] and plus the cost of last dp[10], since we use cost dp[10] to make target[1] working, then we plus the cost make nums[j] to fit target[0], then we are good for both target.
3, make nums[j] to fit target[1] and plus the cost of last dp[01]
Go through the nums, find the last dp[11], that is the result.
If the target length is 3, we need at least n * 7 dp values:
dp[001]: the cost to make it fit target[0]
dp[010]: the cost to make it fit target[1]
dp[100]: the cost to make it fit target[2]
dp[011]: the cost to make it fit target[0] and target[1]
dp[101]: the cost to make it fit target[0] and target[2]
dp[110]: the cost to make it fit target[1] and target[2]
dp[111]: the cost to make it fit all 3 value.
Use dp[111] as example:
It can get from:
1, nothing from prev, cost to make nums[j] to lcm of all.
2, prev dp[001] + current cost to fit lcm of (target 1, 2) -- lcm[110]
3, prev dp[010] + current cost to fit lcm of (target 0, 2) -- lcm[101]
4, prev dp[100] + current cost to fit lcm of (target 0, 1) -- lcm[011]
4, prev dp[011] + current cost to fit target 2 -- lcm[100]
4, prev dp[101] + current cost to fit target 1 -- lcm[010]
4, prev dp[110] + current cost to fit target 0 -- lcm[001]
If we also put lcm to binary, then it is exactly the ^ of dp index value.
This can expand to target length = 4.
For each dp[abcd], the abcd's ones can either from prev dp, or from current cost, just check all the combinations.
Like 1101, can do last 1000 + current 0101. Or last 1100 + current 0001. Or last 1001 + current 0100, ... (I didn't list all), just make sure 1101' all ones in either last or current.

**Approach**

<!-- Describe your approach to solving the problem. -->
Target length = 1, we need len = 1
Target length = 2, we need len = 3.
Target length = 3, we need len = 7.
Target length = 4, we need len = 15.
Just make len = pow(2, target length), and ignore the index 0.

**Complexity**

- Time complexity: 16 * 16 * n
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: 16 * n
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-increments-for-target-multiples-in-an-array/solutions/6365408/)_

```java
import java.util.*;

public class Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach3 {
    public int minimumIncrements(int[] nums, int[] target) {
        int n = nums.length;
        int len = 1 << target.length;
        long[][] result = new long[n][len]; //will be the dp values. Using long is avoid overflow, then final result won't exceed, but the middle calculation may cause problem if only int.
        long[] lcm = new long[len]; //Save the combination of the lcm
        for (int i = 0; i < target.length; i++)
        	 lcm[1 << i] = target[i];
        for (int i = 1; i < len; i++) {
        	if (lcm[i] > 0) {
        		result[0][i] = need(nums[0], lcm[i]);
        		continue;
        	}
        	lcm[i] = 1;
        	int index = 1;
        	while (index < i) {
        		if ((index & i) != 0)
        			lcm[i] = lcm(lcm[i], lcm[index]);
        		index = index << 1;
        	}
        	result[0][i] = need(nums[0], lcm[i]);
        } // calc lcm and the dp[0] values, the cost for nums[0] to fit each lcm combination.

        for (int j = 1; j < n; j++) {
            long[] now = new long[len];
            for (int i = 1; i < len; i++) 
            	now[i] = need(nums[j], lcm[i]);
            for (int i = 1; i < len; i++) {
            	result[j][i] = Math.min(result[j - 1][i], now[i]);
            	for (int k = 1; k < len; k++) {
            		if ((i | k) != i)
            			continue; // ignore the ones no need, like when we calc 101, only need 001 and 100, we don't need any x1x costs
            		result[j][i] = Math.min(result[j][i], now[k] + result[j - 1][i ^ k]);
            	}
            }
        }
       return (int)result[n - 1][len - 1];
    }
	
	private static long need(long num, long target) {
		long mod = num % target;
		if (mod == 0)
			return 0;
		else
			return target - mod;
    }
	
	private static long gcd(long a, long b) {
		if (a == 0)
          return b;
        if (b == 0)
          return a;
      
        if (a == b)
            return a;
      
        if (a > b)
            return gcd(a % b, b);
        return gcd(a, b % a);
	}
	
	private static long lcm(long a, long b) {
		long gcd = gcd(a, b);
		return (a / gcd) * b;
	}
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3444_minimum_increments_for_target_multiples_in_an_array/java/Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach1Test.java)
- [`Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3444_minimum_increments_for_target_multiples_in_an_array/java/Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach2Test.java)
- [`Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3444_minimum_increments_for_target_multiples_in_an_array/java/Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
