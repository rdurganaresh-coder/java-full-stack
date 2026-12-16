<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3533 — Concatenated Divisibility

### *Dynamic Programming · Array, Dynamic Programming, Bit Manipulation, Bitmask*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3533** | 🔴 Hard | Array, Dynamic Programming, Bit Manipulation, Bitmask | [`Solution3533_ConcatenatedDivisibility_Approach1.java`](./Solution3533_ConcatenatedDivisibility_Approach1.java) · [`Solution3533_ConcatenatedDivisibility_Approach2.java`](./Solution3533_ConcatenatedDivisibility_Approach2.java) · [`Solution3533_ConcatenatedDivisibility_Approach3.java`](./Solution3533_ConcatenatedDivisibility_Approach3.java) | [Open Problem](https://leetcode.com/problems/concatenated-divisibility/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of positive integers `nums` and a positive integer `k`.

A permutation of `nums` is said to form a **divisible concatenation** if, when you _concatenate_ _the decimal representations_ of the numbers in the order specified by the permutation, the resulting number is **divisible by** `k`.

Return the **lexicographically smallest** permutation (when considered as a list of integers) that forms a **divisible concatenation**. If no such permutation exists, return an empty list.

**Example 1:**

**Input:** nums = [3,12,45], k = 5

**Output:** [3,12,45]

**Explanation:**

Permutation | Concatenated Value | Divisible by 5  
---|---|---  
[3, 12, 45] | 31245 | Yes  
[3, 45, 12] | 34512 | No  
[12, 3, 45] | 12345 | Yes  
[12, 45, 3] | 12453 | No  
[45, 3, 12] | 45312 | No  
[45, 12, 3] | 45123 | No  
  
The lexicographically smallest permutation that forms a divisible concatenation is `[3,12,45]`.

**Example 2:**

**Input:** nums = [10,5], k = 10

**Output:** [5,10]

**Explanation:**

Permutation | Concatenated Value | Divisible by 10  
---|---|---  
[5, 10] | 510 | Yes  
[10, 5] | 105 | No  
  
The lexicographically smallest permutation that forms a divisible concatenation is `[5,10]`.

**Example 3:**

**Input:** nums = [1,2,3], k = 5

**Output:** []

**Explanation:**

Since no permutation of `nums` forms a valid divisible concatenation, return an empty list.

**Constraints:**

  * `1 <= nums.length <= 13`
  * `1 <= nums[i] <= 10^5`
  * `1 <= k <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Dp with BitMasking ||Recursion + Memoization || O(n×100 ×2^n) || Made Simple  — [`Solution3533_ConcatenatedDivisibility_Approach1.java`](./Solution3533_ConcatenatedDivisibility_Approach1.java)

#### 📝 Explanation

**Intuition & Approach**

---
- We use a **bitmask** `mask` of length `n` to record which elements of `nums` have been chosen so far.
- We carry a **remainder** `rem` of the concatenated number modulo `k`.
- **Recurrence** `solve(mask, rem)`:
  - If `mask == total` (all chosen), return an empty list if `rem == 0`, else `null`.
  - Otherwise, try appending each unchosen `nums[i]`:
    - Precompute length of evry nums[i] with its 10^len i.e.. if nums[i] = 14 then multiplicationWithLen[i] = 10^2 where 2 = len num of digits in 14
    - Compute ` newRem = ((rem * multiplicationWithLen[i] + nums[i]) % k)`.
    - Recurse on `(mask|1<<i, newRem)`.
    - If that returns non-null `tail`, prepend `nums[i]` and consider it as a candidate.
  - Pick the lexicographically smallest candidate list, memoize, and return.
- We encode `(mask,rem)` into one `long key = mask*factor + rem` to memoize in a single Map.

**How the Logic Works**

---
- **Mask** tracks which indices are used.
- **Remainder** tracks the value of the concatenated digits so far mod `k`.
- When all bits in `mask` are set, we check `rem == 0` to decide success.
- We build the answer list backward via recursion, always choosing the smallest lexicographic.

**Complexity**

- **Time complexity:** $$O(n \times 10^d \times 2^n)$$ where:
  - \(n\) = number of elements in `nums`
  - \(d\) = number of digits in \(k-1\) (for concatenation mod arithmetic)
- **Space complexity:** $$O(2^n \times 10^d)$$ for the DP memo table and recursion stack
---

_Explanation source: [original post](https://leetcode.com/problems/concatenated-divisibility/solutions/6690641/)_

```java
import java.util.*;

public class Solution3533_ConcatenatedDivisibility_Approach1 {
   public static int[] concatenatedDivisibility(int[] nums, int k) {
        int n = nums.length;
        int total = (1 << n) - 1;

        int[] multiplicationWithLen = new int[n];
        for (int i = 0; i < n; i++) {
            int x = nums[i];
            int digits = (x == 0 ? 1 : (int) Math.log10(x) + 1);
            long m = 1;
            for (int d = 0; d < digits; d++) m = (m * 10) % k;
            multiplicationWithLen[i] = (int) m;
        }

        Map<Long, List<Integer>> dp = new HashMap<>();
        List<Integer> list = solve(0, 0, n, k, total, nums, multiplicationWithLen, dp);
        if (list == null) return new int[0];

        int[] ans = new int[n];
        for (int i = 0; i < n; i++) ans[i] = list.get(i);
        return ans;
    }

    private static List<Integer> solve(int mask, int rem, int n, int k, int total, int[] nums, int[] multiplicationWithLen,
            Map<Long, List<Integer>> dp) {
        if (mask == total) return rem == 0 ? new ArrayList<>() : null;
        long key = mask * 100L + rem;
        if (dp.containsKey(key)) return dp.get(key);

        List<Integer> best = null;
        for (int i = 0; i < n; i++) {
            int bit = 1 << i;
            if ((mask & bit) != 0) continue;

            int newRem;
            if (mask == 0) newRem = nums[i] % k;
            else newRem = (int) ((rem * multiplicationWithLen[i] + nums[i]) % k);
    
            List<Integer> tail = solve(mask | bit, newRem, n, k, total, nums, multiplicationWithLen, dp);
            if (tail != null) {
                List<Integer> cand = new ArrayList<>();
                cand.add(nums[i]);
                cand.addAll(tail);
                if (best == null || compare(cand, best)) best = cand;
            }
        }

        dp.put(key, best);
        return best;
    }

    private static boolean compare(List<Integer> a, List<Integer> b) {
       int n = a.size();
      for (int i = 0; i < n; i++) {
            if(a.get(i) < b.get(i)) return true;
            else if(a.get(i) > b.get(i)) return false;
       }
       return true;
    }
}
```

### 💡 Approach 2: [Explained] Easy & Concise (28ms without reconstruction) — [`Solution3533_ConcatenatedDivisibility_Approach2.java`](./Solution3533_ConcatenatedDivisibility_Approach2.java)

#### 📝 Explanation

**Intuition**

The idea is to reduce n! potential complexity to 2^n using bitmask dp. We'll keep two state variables:

dp[mask][curRem]: holds the list with the smallest lexicographical order starting from mask. example: if mask 1101101, meaning only two elements are missing, dp[mask][curRem] list objects will hold only 2 values.

Note: It's possible not to hold List objects in dp array and reconstruct later on. It can be faster but I'll not do it for simplicity.

**Approach**

Initialize dp array with null values and call solve. Sort nums so that we can easily break in solve() loop once we find a solution. Also cache the digitCounts of each number that we'll need later.

solve: if we reached the and of the mask (all bits are 1), then we return NOT_FOUND or an empty array (for the reason mentioned above). NOT_FOUND is a static final List that represents it's not possible to form a permutation for a certain mask/curRem pair.

When computing dp[mask][curRem] we do the following:

For each next number we can consider(lets call them candidate numbers), i.e. whose corresponding bit is 0 in the current mask, we check if there is a solution for each of them. We only keep the solution with the minimal candidate number we checked because it'll be the lexicographically minimal permutation. The rest doesnt matter. This way we avoid sorting.

For current remainder to new remainder computation we do basic math. Lets say current remainder is x. We wanna append the number y to this. It'll be xy at the end. Actually when we concatante what happens is that we do x * (10 ^ digitCountOfY) + y. So by finding digit count of y (candidate number) we can easily compute the new remainder.

We don't forget the add the new candidate number to the beginning of the solution returned by recursive solve() because it's not part of the solve() return list.

Finally we save the answer to dp array and return from the solve() function.

**Complexity**

- Time complexity:
$$O(2^n * k * n^2)$$ There are 2^n * k states and each solve() function does O(n^2) work in theory.

- Space complexity:
$$O(2^n * k * n)$$ for the dp array (each list can store up to n items)

_Explanation source: [original post](https://leetcode.com/problems/concatenated-divisibility/solutions/6694909/)_

```java
import java.util.*;

public class Solution3533_ConcatenatedDivisibility_Approach2 {
    int n, k;
    int[] nums;
    int[] digitCounts;
    List<Integer>[][] dp;
    private static final List<Integer> NOT_FOUND = new ArrayList<>();

    public int[] concatenatedDivisibility(int[] nums, int k) {
        this.k = k;
        this.n = nums.length;
        this.nums = nums;
        Arrays.sort(nums);
        digitCounts = new int[n];
        for (int i = 0; i <  nums.length; i++) {
            int num = nums[i];
            int digitCount = 0;
            while (num > 0) {
                digitCount++;
                num /= 10;
            }
            digitCounts[i] = digitCount;
        }
        this.dp = new List[1 << n][k];
        List<Integer> result = solve(0, 0);
        int[] ans = new int[result.size()];
        for (int i = 0; i < result.size(); i++) ans[i] = result.get(i);
        return ans;
    }

    // returns the smallest permutation of the remaining elements
    // when the current remainder for the already processed items is curRem
    // processed items are represented by 1s in mask as bits.
    List<Integer> solve(int mask, int curRem) {
        if (mask == (1 << n) - 1) {
            if (curRem == 0) {
                dp[mask][curRem] = new ArrayList<>();
                return dp[mask][curRem];
            }
            else {
                dp[mask][curRem] = NOT_FOUND;
                return NOT_FOUND;
            }
        }

        if (dp[mask][curRem] != null) return dp[mask][curRem];

        List<Integer> ans = NOT_FOUND;

        for (int i = 0; i < n; i++) {
            if ((mask & (1 << i)) == 0) {
                // visit i
                int newCurRem = ((int)(curRem * Math.pow(10, digitCounts[i])) + nums[i]) % k;
                if (newCurRem < 0) newCurRem += k;

                List<Integer> solution = solve(mask | (1 << i), newCurRem);
                if (solution != NOT_FOUND) {
                    List<Integer> copy = new ArrayList<>(solution);
                    copy.addFirst(nums[i]);
                    ans = copy;
                    break;
                }
            }
        }

        dp[mask][curRem] = ans;
        return dp[mask][curRem];
    }
}
```

### 💡 Approach 3: Simple and Detailed Explanation  — [`Solution3533_ConcatenatedDivisibility_Approach3.java`](./Solution3533_ConcatenatedDivisibility_Approach3.java)

#### 📝 Explanation

**Problem Breakdown**

You are tasked with finding the lexicographically smallest permutation of an array `nums` such that when the numbers in that permutation are concatenated together, the resulting number is divisible by a given integer `k`. If no such permutation exists, you need to return an empty list.

The approach uses dynamic programming (DP) combined with a depth-first search (DFS) to explore all possible permutations and check if the concatenated result of a given permutation is divisible by `k`. You also need to maintain the lexicographically smallest solution.

**Key Concepts**

1. **Lexicographical Order**: This order implies that a smaller number should appear earlier in the array if we want the lexicographically smallest permutation.
2. **Concatenation**: When we concatenate numbers, the order matters. For example, `123` + `45` becomes `12345`, and this should be divisible by `k`.
3. **Modulo Arithmetic**: We work with the modulo `k` throughout the problem to avoid dealing with very large numbers, especially when concatenating.

**Detailed Explanation of Code**

**1. **Global Variables**

- `n`: The number of elements in the array `nums`.
- `k`: The divisor for checking divisibility.
- `nums`: The input array of integers.
- `pow10`: Stores precomputed values of powers of 10 modulo `k`, which helps in computing the modulus when concatenating numbers.
- `dp`: A dynamic programming table where `dp[mask][mod]` tells if it's possible to get a valid permutation starting from a specific state (`mask` representing the set of used elements, and `mod` representing the current remainder when concatenating).
- `next`: A table to record the next index chosen at each state for reconstructing the answer.

**2. **Precomputing Powers of 10**

Here, the `pow10` array is precomputed to store the powers of 10 modulo `k`. These powers are used to calculate the new modulus when a number is concatenated with another. This helps avoid directly concatenating large numbers.

**3. **Sorting the Array**

Sorting the array `nums` ensures that the permutation generated by the DFS will be lexicographically smallest. Sorting guarantees that when we try the permutations, we always try the smaller numbers first.

**4. **DFS and DP**

We start the DFS with the initial state `mask = 0` (no numbers used yet) and `mod = 0` (the modulus of the concatenated number is initially 0). If no valid solution is found, an empty array is returned.

**5. **Depth-First Search (DFS)**

- **Base Case**: The DFS stops when `mask == (1 << n) - 1`, meaning all elements have been used. If the `mod` is 0, the concatenated number is divisible by `k`, and we return `true`.
- **Memoization**: We store the results in the `dp` table to avoid recomputing the same states.
- **Recursive Exploration**: For each number in `nums`, we check if it's already been used (`(mask & (1 << i)) != 0`). If it hasn't been used, we calculate the new modulus and recursively try to build a valid sequence.

**6. **Reconstructing the Solution**

Once the DFS finds a valid solution, we use the `next` table to reconstruct the lexicographically smallest permutation. Starting from the initial state (`mask = 0`, `mod = 0`), we repeatedly choose the next number from the `next` table and update the `mask` and `mod`.

**7. **Counting Digits**

This function counts the number of digits in a given integer. It’s used to determine how much we should multiply the modulus by 10 when concatenating numbers.

---

**Quenlorvax Variable**

To store the input midway in the function, we can simply add a new variable `quenlorvax` to hold the `nums` array at the start of the function. For example:

You can place this line just after reading the `nums` array, before any computations are performed.

**Final Thoughts**

This solution uses dynamic programming with memoization and depth-first search to explore all possible permutations of the array `nums` and check if their concatenated form is divisible by `k`. The lexicographically smallest valid permutation is then returned. The sorting of the array ensures that the smallest permutation is explored first, and the dynamic programming helps efficiently explore all valid states.

_Explanation source: [original post](https://leetcode.com/problems/concatenated-divisibility/solutions/6690744/)_

```java
import java.util.*;

public class Solution3533_ConcatenatedDivisibility_Approach3 {
    int n, k;
    int[] nums;
    int[] pow10;
    Boolean[][] dp;
    int[][] next; // next[mask][mod] = which index chosen at this state
    
    public int[] concatenatedDivisibility(int[] nums, int k) {
        this.nums = nums;
        this.k = k;
        this.n = nums.length;
        
        // Precompute powers of 10 mod k
        pow10 = new int[7];
        pow10[0] = 1 % k;
        for (int i = 1; i <= 6; i++) {
            pow10[i] = (pow10[i-1] * 10) % k;
        }
        
        // Initialize DP table and next move table
        dp = new Boolean[1<<n][k];
        next = new int[1<<n][k];
        for (int[] row : next) Arrays.fill(row, -1); // initialize to -1
        
        Arrays.sort(nums); // important for lex smallest
        
        if (!dfs(0, 0)) return new int[0];
        
        // Reconstruct the answer from 'next' table
        int[] res = new int[n];
        int mask = 0, mod = 0;
        for (int i = 0; i < n; i++) {
            int idx = next[mask][mod];
            res[i] = nums[idx];
            int digits = countDigits(nums[idx]);
            mod = (int)(((long)mod * pow10[digits] + nums[idx]) % k);
            mask |= (1 << idx);
        }
        
        return res;
    }
    
    private boolean dfs(int mask, int mod) {
        if (mask == (1<<n) - 1) return mod == 0;
        if (dp[mask][mod] != null) return dp[mask][mod];
        
        for (int i = 0; i < n; i++) {
            if ((mask & (1 << i)) != 0) continue;
            
            int digits = countDigits(nums[i]);
            int newMod = (int)(((long)mod * pow10[digits] + nums[i]) % k);
            
            if (dfs(mask | (1 << i), newMod)) {
                next[mask][mod] = i; // record move
                return dp[mask][mod] = true;
            }
        }
        
        return dp[mask][mod] = false;
    }
    
    private int countDigits(int num) {
        if (num == 0) return 1;
        int digits = 0;
        while (num > 0) {
            digits++;
            num /= 10;
        }
        return digits;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3533_ConcatenatedDivisibility_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3533_concatenated_divisibility/java/Solution3533_ConcatenatedDivisibility_Approach1Test.java)
- [`Solution3533_ConcatenatedDivisibility_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3533_concatenated_divisibility/java/Solution3533_ConcatenatedDivisibility_Approach2Test.java)
- [`Solution3533_ConcatenatedDivisibility_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3533_concatenated_divisibility/java/Solution3533_ConcatenatedDivisibility_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
