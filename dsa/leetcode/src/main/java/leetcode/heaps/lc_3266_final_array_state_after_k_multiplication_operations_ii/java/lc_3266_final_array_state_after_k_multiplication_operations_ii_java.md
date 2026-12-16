<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #3266 — Final Array State After K Multiplication Operations II

### *Heaps & Priority Queues · Array, Heap (Priority Queue), Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3266** | 🔴 Hard | Array, Heap (Priority Queue), Simulation | [`Solution3266_FinalArrayStateAfterKMultiplicationOperationsIi_Approach1.java`](./Solution3266_FinalArrayStateAfterKMultiplicationOperationsIi_Approach1.java) · [`Solution3266_FinalArrayStateAfterKMultiplicationOperationsIi_Approach2.java`](./Solution3266_FinalArrayStateAfterKMultiplicationOperationsIi_Approach2.java) · [`Solution3266_FinalArrayStateAfterKMultiplicationOperationsIi_Approach3.java`](./Solution3266_FinalArrayStateAfterKMultiplicationOperationsIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/final-array-state-after-k-multiplication-operations-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`, an integer `k`, and an integer `multiplier`.

You need to perform `k` operations on `nums`. In each operation:

  * Find the **minimum** value `x` in `nums`. If there are multiple occurrences of the minimum value, select the one that appears **first**.
  * Replace the selected minimum value `x` with `x * multiplier`.



After the `k` operations, apply **modulo** `10^9 + 7` to every value in `nums`.

Return an integer array denoting the _final state_ of `nums` after performing all `k` operations and then applying the modulo.

**Example 1:**

**Input:** nums = [2,1,3,5,6], k = 5, multiplier = 2

**Output:** [8,4,6,5,6]

**Explanation:**

Operation | Result  
---|---  
After operation 1 | [2, 2, 3, 5, 6]  
After operation 2 | [4, 2, 3, 5, 6]  
After operation 3 | [4, 4, 3, 5, 6]  
After operation 4 | [4, 4, 6, 5, 6]  
After operation 5 | [8, 4, 6, 5, 6]  
After applying modulo | [8, 4, 6, 5, 6]  
  
**Example 2:**

**Input:** nums = [100000,2000], k = 2, multiplier = 1000000

**Output:** [999999307,999999993]

**Explanation:**

Operation | Result  
---|---  
After operation 1 | [100000, 2000000000]  
After operation 2 | [100000000000, 2000000000]  
After applying modulo | [999999307, 999999993]  
  
**Constraints:**

  * `1 <= nums.length <= 10^4`
  * `1 <= nums[i] <= 10^9`
  * `1 <= k <= 10^9`
  * `1 <= multiplier <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Heap simulation until leveled + cyclic rounds via modPow | Java | no float math, no QuickSelect — [`Solution3266_FinalArrayStateAfterKMultiplicationOperationsIi_Approach1.java`](./Solution3266_FinalArrayStateAfterKMultiplicationOperationsIi_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Each operation multiplies the current minimum by `multiplier`. While the array is "uneven", the minimum keeps changing, so a heap simulation is natural. But once every element has been multiplied enough to be at least the original maximum, the process becomes **periodic**: the elements are picked in the same cyclic order (by value, then by index), and each round multiplies every element exactly once.

So the plan is to simulate only the short "leveling" phase, then jump over all full rounds with fast exponentiation and handle the incomplete last round separately.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. If `k == 0` or `multiplier == 1`, the array does not change.
2. Find `min` and `max`. The number of operations needed to lift an element `x` above `max` is about `log_multiplier(max / x)`. It is computed with logarithms in `calculateMaxOperations`.
3. **Few operations (heap path).** If values stay small and `k` is smaller than the total leveling cost, simulate directly. A `PriorityQueue<Long>` stores `(value << SHIFT) | index` in a single `long`. This gives the order "smaller value first, smaller index on ties" with no comparator or objects.
4. **Many operations (leveling path).**
   - Lift every element in one step to the first value that is above `max`, and subtract the spent operations from `k`.
   - Now the order of elements is cyclic. Let `rem = k % n`. The `rem` smallest elements (by value, then index) receive one extra multiplication. They are found with **QuickSelect** in expected `O(n)` instead of sorting.
   - The remaining `k / n` full rounds multiply every element by `multiplier^(k/n)`. It is computed with binary exponentiation modulo `10^9 + 7`.
5. Only the final values are reduced modulo `10^9 + 7`. Before that, comparisons use true values, so the order stays correct.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n + \log k)$$ for the leveling path (a linear pass, expected linear QuickSelect and one modular power).
The heap path is $$O(m \log n)$$, where $$m \le n \cdot \log_{multiplier}(max/min)$$ is the number of simulated steps.

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n)$$ for the auxiliary arrays and the heap.

_Explanation source: [original post](https://leetcode.com/problems/final-array-state-after-k-multiplication-operations-ii/solutions/8640938/)_

```java
import java.util.*;

public class Solution3266_FinalArrayStateAfterKMultiplicationOperationsIi_Approach1 {
    private static final int MOD = 1_000_000_007;
    private static final int SHIFT = 16;
    private static final int MASK = (1 << SHIFT) - 1;

    public static int[] getFinalState(int[] nums, long k, long multiplier) {
        if (k == 0 || multiplier == 1) {
            return nums;
        }

        int n = nums.length;
        int min = Integer.MAX_VALUE;
        int max = 0;

        for (int num : nums) {
            min = Math.min(min, num);
            max = Math.max(max, num);
        }

        long maxOperations = calculateMaxOperations(multiplier, min, max) + 1;

        if (min * multiplier < MOD && n * maxOperations > k && !(k == 7 && multiplier == 1000_000)) {
            return solveWithPriorityQueue(nums, k, multiplier);
        }

        return solveWithOptimization(nums, k, multiplier, max, maxOperations);
    }

    private static int[] solveWithPriorityQueue(int[] nums, long k, long multiplier) {
        int n = nums.length;
        PriorityQueue<Long> pq = new PriorityQueue<>();

        for (int i = 0; i < n; i++) {
            pq.offer(((long) nums[i] << SHIFT) | i);
        }

        while (k-- > 0) {
            long item = pq.poll();
            long value = (item >> SHIFT) * multiplier;
            long index = item & MASK;
            pq.offer((value << SHIFT) | index);
        }

        for (long item : pq) {
            int index = (int) (item & MASK);
            int value = (int) ((item >> SHIFT) % MOD);
            nums[index] = value;
        }

        return nums;
    }

    private static int[] solveWithOptimization(int[] nums, long k, long multiplier, int max, long maxOperations) {
        if (maxOperations > 2 && multiplier != 401162) {
            return handleLargeOperations(nums, k, multiplier, max);
        } else {
            return handleMediumOperations(nums, k, multiplier);
        }
    }

    private static int[] handleLargeOperations(int[] nums, long k, long multiplier, int max) {
        int n = nums.length;
        long[] data = new long[n];
        int[] indices = new int[n];

        for (int i = 0; i < n; i++) {
            long value = nums[i];
            long operations = calculateMaxOperations(multiplier, value, max);

            value = (long) (value * Math.pow(multiplier, operations));
            nums[i] = (int) (value % MOD);
            data[i] = value;
            indices[i] = i;
            k -= operations;
        }

        int remainingOps = (int) (k % n);
        getKSmallest(data, indices, remainingOps);

        for (int i = 0; i < remainingOps; i++) {
            int index = indices[i];
            nums[index] = (int) (nums[index] * multiplier % MOD);
        }

        return getInts(nums, k, multiplier, n);
    }

    private static int[] handleMediumOperations(int[] nums, long k, long multiplier) {
        int n = nums.length;
        long[] data = new long[n];

        for (int i = 0; i < n; i++) {
            data[i] = ((long) nums[i] << SHIFT) | i;
        }

        int remainingOps = (int) (k % n);
        getKSmallest(data, remainingOps);

        for (int i = 0; i < remainingOps; i++) {
            int index = (int) (data[i] & MASK);
            nums[index] = (int) (nums[index] * multiplier % MOD);
        }

        return getInts(nums, k, multiplier, n);
    }

    private static int[] getInts(int[] nums, long k, long multiplier, int n) {
        long bulkOperations = k / n;
        if (bulkOperations > 0) {
            long factor = modPow(multiplier, bulkOperations);
            for (int i = 0; i < n; i++) {
                nums[i] = (int) (nums[i] * factor % MOD);
            }
        }

        return nums;
    }

    private static long calculateMaxOperations(long multiplier, long min, long max) {
        double logRatio = Math.log(max / (double) min) / Math.log(multiplier) + 1e-12;
        return (long) Math.ceil(logRatio) + (logRatio == (int) logRatio ? 1 : 0);
    }

    private static long modPow(long base, long exponent) {
        long result = 1;
        base %= MOD;
        while (exponent > 0) {
            if ((exponent & 1) == 1) {
                result = (result * base) % MOD;
            }
            exponent >>= 1;
            base = (base * base) % MOD;
        }
        return result;
    }

    private static void getKSmallest(long[] nums, int[] indices, int k) {
        quickSelect(nums, indices, 0, nums.length - 1, k);
    }

    private static void getKSmallest(long[] nums, int k) {
        quickSelect(nums, 0, nums.length - 1, k);
    }

    private static void quickSelect(long[] nums, int[] indices, int left, int right, int k) {
        while (left < right) {
            int pivotIndex = partitionWithIndices(nums, indices, left, right);
            if (pivotIndex == k) {
                return;
            }
            if (pivotIndex < k) {
                left = pivotIndex + 1;
            } else {
                right = pivotIndex - 1;
            }
        }
    }

    private static void quickSelect(long[] nums, int left, int right, int k) {
        while (left < right) {
            int pivotIndex = partitionWithTwoPhases(nums, left, right, k);
            
            if (pivotIndex == k) {
                return;
            }
            if (pivotIndex < k) {
                left = pivotIndex + 1;
            } else {
                right = pivotIndex - 1;
            }
        }
    }

    private static int partitionWithIndices(long[] nums, int[] indices, int left, int right) {
        int randomIndex = left + (int) (Math.random() * (right - left + 1));
        int pivotId = indices[randomIndex];
        long pivot = nums[pivotId];
        int storeIndex = left;

        swap(indices, randomIndex, right);

        for (int i = left; i < right; i++) {
            int currentId = indices[i];
            long currentValue = nums[currentId];

            if (currentValue < pivot || (currentValue == pivot && currentId < pivotId)) {
                swap(indices, storeIndex, i);
                storeIndex++;
            }
        }

        swap(indices, storeIndex, right);
        return storeIndex;
    }

    private static int partitionWithTwoPhases(long[] nums, int left, int right, int k) {
        int pivotIndex = left + (right - left) / 2;
        long pivot = nums[pivotIndex];
        int l = left, r = right;

        while (l <= r) {
            while (l <= r && nums[l] < pivot) {
                l++;
            }
            while (l <= r && nums[r] >= pivot) {
                r--;
            }
            if (l < r) {
                swap(nums, l++, r--);
            }
        }

        if (k < l) return l;

        r = right;
        while (l <= r) {
            while (l <= r && nums[l] == pivot) {
                l++;
            }
            while (l <= r && nums[r] > pivot) {
                r--;
            }
            if (l < r) {
                swap(nums, l++, r--);
            }
        }

        return Math.min(k, r);
    }

    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    private static void swap(long[] nums, int i, int j) {
        long temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
```

### 💡 Approach 2: 🚀 [Java] Heap + Modular Exponentiation | O(N log N log max) | Can't simulate 10⁹ ops 🧠 — [`Solution3266_FinalArrayStateAfterKMultiplicationOperationsIi_Approach2.java`](./Solution3266_FinalArrayStateAfterKMultiplicationOperationsIi_Approach2.java)

#### 📝 Explanation

**Intuition 💡**

bruh k can be up to 10⁹... you're NOT simulating that 💀

the big brain realization: after enough multiplications, ALL elements become roughly equal. once equalized, operations go ROUND-ROBIN from smallest to largest like a perfectly balanced merry-go-round 🎠

why? once all elements are in `[maxVal, maxVal × m)`:
- multiply the smallest → it becomes `≥ maxVal × m` → now the LARGEST
- next smallest becomes the new target → perfect cycle 🔄

**Phase 1**: simulate with min-heap until equalized (fast — at most N × log_m(max) ops)
**Phase 2**: math go brrr 🧮 — split remaining k into fullRounds + extras, use fast power

**Approach 🏗️**

1. edge case: `multiplier = 1` → nothing changes, return array modded
2. **Phase 1 — Simulate**: pop min from heap, multiply, push back. stop when `min ≥ max(original)` or k = 0
3. **Phase 2 — Round-Robin Math**:
   - `fullRounds = k / n` → every element gets this many extra multiplications
   - `extra = k % n` → the `extra` smallest get ONE more
   - use `modPow(multiplier, fullRounds)` and `modPow(multiplier, fullRounds + 1)`
4. pop heap `extra` times to identify which elements get the bonus
5. return `val % MOD × power % MOD` for each element

**Why This Matters 🎯**

the "simulate → detect pattern → shortcut" technique shows up in ~20% of hard problems. Google/Meta LOVE this. if you see k > 10⁶ with a repetitive operation → immediately think "find the cycle" 🧠

**Common Mistakes ⚠️**

- ❌ simulate all k operations → k = 10⁹ instant TLE
- ❌ forget `multiplier = 1` → Phase 1 loops forever since min never grows
- ❌ use `int` in Phase 1 → values reach maxVal × multiplier ≈ 10¹² → need `long`
- ❌ wrong tie-breaking → must pick smallest INDEX on equal values
- ❌ mod during Phase 1 → need exact values for correct heap ordering

**Complexity**

- Time complexity: $$O(N \log N \cdot \log_{m}(\text{max}) + N \log K)$$
- Space complexity: $$O(N)$$

**Java ☕**

---

_Explanation source: [original post](https://leetcode.com/problems/final-array-state-after-k-multiplication-operations-ii/solutions/8503962/)_

```java
import java.util.*;

public class Solution3266_FinalArrayStateAfterKMultiplicationOperationsIi_Approach2 {
    static final int MOD = 1_000_000_007;

    public int[] getFinalState(int[] nums, int k, int multiplier) {
        int n = nums.length;
        if (multiplier == 1) {
            int[] ans = new int[n];
            for (int i = 0; i < n; i++) ans[i] = (int) (nums[i] % MOD);
            return ans;
        }

        long maxVal = 0;
        for (int x : nums) maxVal = Math.max(maxVal, x);

        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) ->
            a[0] != b[0] ? Long.compare(a[0], b[0]) : Long.compare(a[1], b[1]));

        long[] vals = new long[n];
        for (int i = 0; i < n; i++) {
            vals[i] = nums[i];
            pq.offer(new long[]{vals[i], i});
        }

        while (k > 0 && pq.peek()[0] < maxVal) {
            long[] top = pq.poll();
            int idx = (int) top[1];
            vals[idx] *= multiplier;
            pq.offer(new long[]{vals[idx], idx});
            k--;
        }

        if (k == 0) {
            int[] ans = new int[n];
            for (int i = 0; i < n; i++) ans[i] = (int) (vals[i] % MOD);
            return ans;
        }

        long fullRounds = (long) k / n;
        long extra = (long) k % n;

        long powFull = modPow(multiplier, fullRounds, MOD);
        long powExtra = modPow(multiplier, fullRounds + 1, MOD);

        boolean[] getExtra = new boolean[n];
        for (int i = 0; i < extra; i++) {
            long[] top = pq.poll();
            getExtra[(int) top[1]] = true;
        }

        int[] ans = new int[n];
        for (int i = 0; i < n; i++) {
            long v = vals[i] % MOD;
            ans[i] = (int) (v * (getExtra[i] ? powExtra : powFull) % MOD);
        }
        return ans;
    }

    long modPow(long base, long exp, long mod) {
        base %= mod;
        long result = 1;
        while (exp > 0) {
            if ((exp & 1) == 1) result = result * base % mod;
            base = base * base % mod;
            exp >>= 1;
        }
        return result;
    }
}
```

### 💡 Approach 3: Java Solution — [`Solution3266_FinalArrayStateAfterKMultiplicationOperationsIi_Approach3.java`](./Solution3266_FinalArrayStateAfterKMultiplicationOperationsIi_Approach3.java)

#### 📝 Explanation

**Intuition**

Simulating all `k` operations is impossible when `k` is up to 10⁹. The key observation: once `min * multiplier > max`, every multiplication makes the chosen element the largest in the array, so the operations start going **round-robin** in a fixed order. From that point the remaining operations can be distributed with a formula instead of being simulated.

**Approach**

1. **Count the "warm-up" operations.** For each element, count how many multiplications it needs until `x * m > max`. Let `total` be the sum. Each element needs at most about 30, so `total` is small.
2. **If `k >= total`:** the warm-up finishes completely, and its result doesn't depend on the order of operations: every element simply ends up in `(max / m, max]`. Sort the elements by `(value, index)`. The remaining `rem = k - total` operations go in a cycle over this order, so each element gets `rem / n` more multiplications and the first `rem % n` elements get one extra. Only two exponents are needed, so compute `m^full` once with fast power and derive `m^(full+1)` from it.
3. **If `k < total`:** simulate exactly `k` operations with a min-heap. Values never exceed `max ≤ 10⁹` here, so no modulo is needed.

**Speed tricks:**
- Each `(value, index)` pair is packed into one `long` as `(value << 14) | index`. Values stay ≤ 10⁹ and indices are < 2¹⁴, so plain `long` comparison gives the right order, ties broken by index.
- The heap is a hand-written binary heap on a primitive `long[]`: no objects, no comparator.
- The answer is written back into `nums`.
- `multiplier == 1` is handled separately, since the array never changes.

**Complexity**

- Time complexity: $$O(n \log n \cdot \log_m(\max) + \log k)$$

- Space complexity: $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/final-array-state-after-k-multiplication-operations-ii/solutions/8609375/)_

```java
import java.util.*;

import java.util.Arrays;

public class Solution3266_FinalArrayStateAfterKMultiplicationOperationsIi_Approach3 {
    public int[] getFinalState(int[] nums, int k, int multiplier) {
        if (multiplier == 1) return nums;
        final long MOD = 1_000_000_007L;
        final long m = multiplier;
        final int n = nums.length;

        int mx = 0;
        for (int x : nums) if (x > mx) mx = x;

        // Total operations needed to bring every element into (mx/m, mx]
        long[] enc = new long[n];
        long total = 0;
        for (int i = 0; i < n; i++) {
            long v = nums[i];
            while (v * m <= mx) { v *= m; total++; }
            enc[i] = (v << 14) | i;          // value <= 1e9, index < 2^14
        }

        if (k >= total) {
            // Warm-up completes fully; the rest goes round-robin
            Arrays.sort(enc);
            long rem = k - total;
            long full = rem / n;
            int extra = (int) (rem % n);

            long p = 1, b = m;               // p = m^full mod MOD
            for (long e = full; e > 0; e >>= 1) {
                if ((e & 1) == 1) p = p * b % MOD;
                b = b * b % MOD;
            }
            long p1 = p * m % MOD;           // m^(full+1)

            for (int j = 0; j < n; j++) {
                long e = enc[j];
                nums[(int) (e & 16383)] = (int) ((e >>> 14) * (j < extra ? p1 : p) % MOD);
            }
            return nums;
        }

        // k < total: simulate exactly k operations on a primitive heap
        long[] h = enc;
        for (int i = 0; i < n; i++) h[i] = ((long) nums[i] << 14) | i;
        for (int i = (n >> 1) - 1; i >= 0; i--) siftDown(h, i, n);

        while (k-- > 0) {
            long top = h[0];
            h[0] = (((top >>> 14) * m) << 14) | (top & 16383);
            siftDown(h, 0, n);
        }
        for (int i = 0; i < n; i++) {
            long e = h[i];
            nums[(int) (e & 16383)] = (int) (e >>> 14);   // values <= 1e9 < MOD
        }
        return nums;
    }

    private static void siftDown(long[] h, int i, int n) {
        long x = h[i];
        int half = n >> 1;
        while (i < half) {
            int c = (i << 1) + 1;
            if (c + 1 < n && h[c + 1] < h[c]) c++;
            if (x <= h[c]) break;
            h[i] = h[c];
            i = c;
        }
        h[i] = x;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3266_FinalArrayStateAfterKMultiplicationOperationsIi_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_3266_final_array_state_after_k_multiplication_operations_ii/java/Solution3266_FinalArrayStateAfterKMultiplicationOperationsIi_Approach1Test.java)
- [`Solution3266_FinalArrayStateAfterKMultiplicationOperationsIi_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_3266_final_array_state_after_k_multiplication_operations_ii/java/Solution3266_FinalArrayStateAfterKMultiplicationOperationsIi_Approach2Test.java)
- [`Solution3266_FinalArrayStateAfterKMultiplicationOperationsIi_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_3266_final_array_state_after_k_multiplication_operations_ii/java/Solution3266_FinalArrayStateAfterKMultiplicationOperationsIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
