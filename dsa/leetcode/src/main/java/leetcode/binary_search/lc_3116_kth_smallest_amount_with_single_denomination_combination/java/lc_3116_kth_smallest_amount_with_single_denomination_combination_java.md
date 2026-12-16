<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #3116 — Kth Smallest Amount With Single Denomination Combination

### *Binary Search · Array, Math, Binary Search, Bit Manipulation, Combinatorics, Number Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3116** | 🔴 Hard | Array, Math, Binary Search, Bit Manipulation, Combinatorics, Number Theory | [`Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach1.java`](./Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach1.java) · [`Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach2.java`](./Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach2.java) · [`Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach3.java`](./Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach3.java) | [Open Problem](https://leetcode.com/problems/kth-smallest-amount-with-single-denomination-combination/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `coins` representing coins of different denominations and an integer `k`.

You have an infinite number of coins of each denomination. However, you are **not allowed** to combine coins of different denominations.

Return the `k^th` **smallest** amount that can be made using these coins.

**Example 1:**

**Input:** coins = [3,6,9], k = 3

**Output:** 9

**Explanation:** The given coins can make the following amounts:  
Coin 3 produces multiples of 3: 3, 6, 9, 12, 15, etc.  
Coin 6 produces multiples of 6: 6, 12, 18, 24, etc.  
Coin 9 produces multiples of 9: 9, 18, 27, 36, etc.  
All of the coins combined produce: 3, 6, _**9**_ , 12, 15, etc.

**Example 2:**

**Input:** coins = [5,2], k = 7

**Output:** 12 

**Explanation:** The given coins can make the following amounts:  
Coin 5 produces multiples of 5: 5, 10, 15, 20, etc.  
Coin 2 produces multiples of 2: 2, 4, 6, 8, 10, 12, etc.  
All of the coins combined produce: 2, 4, 5, 6, 8, 10, _**12**_ , 14, 15, etc.

**Constraints:**

  * `1 <= coins.length <= 15`
  * `1 <= coins[i] <= 25`
  * `1 <= k <= 2 * 10^9`
  * `coins` contains pairwise distinct integers.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach1.java`](./Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach1.java)

```java
import java.util.*;

public class Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach1 {

    public long findKthSmallest(int[] coins, int k) {
        Arrays.sort(coins);
        int n = coins.length;
        int m = 1 << n;

        long l = k;
        long r = (long) coins[0] * k + 1;

        int[] bitCount = new int[m];
        long[] lcm = new long[m];

        for (int mask = 1; mask < m; mask++) {
            long curLcm = 1;
            for (int i = 0; i < n; i++) {
                if (((mask >> i) & 1) == 1) {
                    long g = gcd(curLcm, coins[i]);
                    long tmp = curLcm / g;

                    if (tmp <= r / coins[i]) {
                        curLcm = tmp * coins[i];
                    } else {
                        curLcm = r + 1;
                        break;
                    }
                    bitCount[mask]++;
                }
            }
            lcm[mask] = curLcm;
        }

        while (l < r) {
            long x = l + (r - l) / 2;
            if (count(x, m, lcm, bitCount) >= k) {
                r = x;
            } else {
                l = x + 1;
            }
        }
        return l;
    }

    private long count(long x, int m, long[] lcm, int[] bitCount) {
        long res = 0;
        for (int mask = 1; mask < m; mask++) {
            if (lcm[mask] > x) continue;

            if ((bitCount[mask] & 1) == 1) {
                res += x / lcm[mask];
            } else {
                res -= x / lcm[mask];
            }
        }
        return res;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long t = b;
            b = a % b;
            a = t;
        }
        return a;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach2.java`](./Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach2.java)

```java
import java.util.*;

public class Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach2 {

    public long findKthSmallest(int[] coins, int k) {
        Arrays.sort(coins);
        List<Integer> newCoins = new ArrayList<>();
        for (int x : coins) {
            boolean flag = true;
            for (int y : newCoins) {
                if (x % y == 0) {
                    flag = false;
                    break;
                }
            }
            if (flag) {
                newCoins.add(x);
            }
        }
        coins = newCoins
            .stream()
            .mapToInt(i -> i)
            .toArray();

        int n = coins.length;
        int m = 1 << n;
        int[] bitCount = new int[m];
        long[] lcm = new long[m];
        long l = k;
        long r = (long) coins[0] * k + 1;

        for (int mask = 1; mask < m; mask++) {
            bitCount[mask] = bitCount[mask >> 1] + (mask & 1);
        }

        lcm[0] = 1;
        for (int mask = 1; mask < m; mask++) {
            int preMask = mask & (mask - 1);
            int i = Integer.numberOfTrailingZeros(mask);

            long tmp = lcm[preMask] / gcd(lcm[preMask], coins[i]);
            if (tmp <= r / coins[i]) {
                lcm[mask] = tmp * coins[i];
            } else {
                lcm[mask] = r + 1;
            }
        }

        while (l < r) {
            long x = l + (r - l) / 2;
            if (count(x, m, lcm, bitCount) >= k) {
                r = x;
            } else {
                l = x + 1;
            }
        }
        return l;
    }

    private long count(long x, int m, long[] lcm, int[] bitCount) {
        long res = 0;
        for (int mask = 1; mask < m; mask++) {
            if (lcm[mask] > x) continue;

            if ((bitCount[mask] & 1) == 1) {
                res += x / lcm[mask];
            } else {
                res -= x / lcm[mask];
            }
        }
        return res;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long t = b;
            b = a % b;
            a = t;
        }
        return a;
    }
}
```

### 💡 Approach 3: 3ms | Beats 95.35% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach3.java`](./Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach3.java)

#### 📝 Explanation

---

**Approach**

1. I sort the `coins` array.

2. I remove redundant denominations.

   * If a smaller kept coin divides the current coin, I skip the current coin.
   * For example, with `[2, 4, 6]`, I only need `2` and `6` because every multiple of `4` is already a multiple of `2`.

3. For every non-empty subset of the remaining coins, I calculate its LCM.

   * A number divisible by every coin in that subset must be divisible by the subset's LCM.
   * I also store whether the subset size is odd or even.

4. I create a function `count(x)`.

   * It returns how many numbers from `1` to `x` are divisible by at least one coin.
   * For an odd-sized subset, I add `x / LCM`.
   * For an even-sized subset, I subtract `x / LCM`.

5. I binary search for the answer.

   * The smallest possible answer is `1`.
   * The answer cannot be larger than `min(coins) * k`, because the first `k` multiples of the smallest coin already give `k` valid amounts.

6. During LCM calculation, I cap values larger than the binary search upper bound.

   * This avoids overflow.
   * Any LCM larger than the upper bound will contribute `0` to every `count(x)` call anyway.

---

_Explanation source: [original post](https://leetcode.com/problems/kth-smallest-amount-with-single-denomination-combination/solutions/8473365/)_

```java
import java.util.*;

public class Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach3 {
    public long findKthSmallest(int[] coins, int k) {
        Arrays.sort(coins);

        List<Long> usefulList = new ArrayList<>();

        for (int coin : coins) {
            boolean redundant = false;

            for (long prev : usefulList) {
                if (coin % prev == 0) {
                    redundant = true;
                    break;
                }
            }

            if (!redundant) {
                usefulList.add((long) coin);
            }
        }

        int m = usefulList.size();

        long[] useful = new long[m];
        for (int i = 0; i < m; i++) {
            useful[i] = usefulList.get(i);
        }

        long low = 1;
        long high = useful[0] * k;

        int totalMasks = 1 << m;

        long[] lcms = new long[totalMasks];

        int[] signs = new int[totalMasks];

        for (int mask = 1; mask < totalMasks; mask++) {
            long currentLCM = 1;
            int bits = 0;

            for (int i = 0; i < m; i++) {
                if ((mask & (1 << i)) != 0) {
                    long g = gcd(currentLCM, useful[i]);

                    currentLCM /= g;

                    if (currentLCM > high / useful[i]) {
                        currentLCM = high + 1;
                        break;
                    }

                    currentLCM *= useful[i];
                    bits++;
                }
            }

            lcms[mask] = currentLCM;

            signs[mask] = (bits % 2 == 1) ? 1 : -1;
        }

        while (low < high) {
            long mid = low + (high - low) / 2;
            long count = 0;

            for (int mask = 1; mask < totalMasks; mask++) {
                if (lcms[mask] <= mid) {
                    count += signs[mask] * (mid / lcms[mask]);
                }
            }

            if (count >= k) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = a % b;
            a = b;
            b = temp;
        }

        return a;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3116_kth_smallest_amount_with_single_denomination_combination/java/Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach1Test.java)
- [`Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3116_kth_smallest_amount_with_single_denomination_combination/java/Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach2Test.java)
- [`Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3116_kth_smallest_amount_with_single_denomination_combination/java/Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
