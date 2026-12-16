<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3539 — Find Sum of Array Product of Magical Sequences

### *Dynamic Programming · Array, Math, Dynamic Programming, Bit Manipulation, Combinatorics, Bitmask*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3539** | 🔴 Hard | Array, Math, Dynamic Programming, Bit Manipulation, Combinatorics, Bitmask | [`Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach1.java`](./Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach1.java) · [`Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach2.java`](./Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach2.java) · [`Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach3.java`](./Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-sum-of-array-product-of-magical-sequences/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integers, `m` and `k`, and an integer array `nums`.

A sequence of integers `seq` is called **magical** if: 

  * `seq` has a size of `m`.
  * `0 <= seq[i] < nums.length`
  * The **binary representation** of `2^seq[0] + 2^seq[1] + ... + 2^seq[m - 1]` has `k` **set bits**.



The **array product** of this sequence is defined as `prod(seq) = (nums[seq[0]] * nums[seq[1]] * ... * nums[seq[m - 1]])`.

Return the **sum** of the **array products** for all valid **magical** sequences.

Since the answer may be large, return it **modulo** `10^9 + 7`.

A **set bit** refers to a bit in the binary representation of a number that has a value of 1.

**Example 1:**

**Input:** m = 5, k = 5, nums = [1,10,100,10000,1000000]

**Output:** 991600007

**Explanation:**

All permutations of `[0, 1, 2, 3, 4]` are magical sequences, each with an array product of 10^13.

**Example 2:**

**Input:** m = 2, k = 2, nums = [5,4,3,2,1]

**Output:** 170

**Explanation:**

The magical sequences are `[0, 1]`, `[0, 2]`, `[0, 3]`, `[0, 4]`, `[1, 0]`, `[1, 2]`, `[1, 3]`, `[1, 4]`, `[2, 0]`, `[2, 1]`, `[2, 3]`, `[2, 4]`, `[3, 0]`, `[3, 1]`, `[3, 2]`, `[3, 4]`, `[4, 0]`, `[4, 1]`, `[4, 2]`, and `[4, 3]`.

**Example 3:**

**Input:** m = 1, k = 1, nums = [28]

**Output:** 28

**Explanation:**

The only magical sequence is `[0]`.

**Constraints:**

  * `1 <= k <= m <= 30`
  * `1 <= nums.length <= 50`
  * `1 <= nums[i] <= 10^8`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach1.java`](./Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach1.java)

```java
import java.util.*;

public class Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach1 {

    public long quickmul(long x, long y, long mod) {
        long res = 1;
        long cur = x % mod;
        while (y > 0) {
            if ((y & 1) == 1) {
                res = (res * cur) % mod;
            }
            y >>= 1;
            cur = (cur * cur) % mod;
        }
        return res;
    }

    public int magicalSum(int m, int k, int[] nums) {
        int n = nums.length;
        long mod = 1000000007;
        long[] fac = new long[m + 1];
        fac[0] = 1;
        for (int i = 1; i <= m; i++) {
            fac[i] = (fac[i - 1] * i) % mod;
        }
        long[] ifac = new long[m + 1];
        ifac[0] = 1;
        ifac[1] = 1;
        for (int i = 2; i <= m; i++) {
            ifac[i] = quickmul(i, mod - 2, mod);
        }
        for (int i = 2; i <= m; i++) {
            ifac[i] = (ifac[i - 1] * ifac[i]) % mod;
        }
        long[][] numsPower = new long[n][m + 1];
        for (int i = 0; i < n; i++) {
            numsPower[i][0] = 1;
            for (int j = 1; j <= m; j++) {
                numsPower[i][j] = (numsPower[i][j - 1] * nums[i]) % mod;
            }
        }
        long[][][][] f = new long[n][m + 1][m * 2 + 1][k + 1];
        for (int j = 0; j <= m; j++) {
            f[0][j][j][0] = (numsPower[0][j] * ifac[j]) % mod;
        }
        for (int i = 0; i + 1 < n; i++) {
            for (int j = 0; j <= m; j++) {
                for (int p = 0; p <= m * 2; p++) {
                    for (int q = 0; q <= k; q++) {
                        int q2 = (p % 2) + q;
                        if (q2 > k) {
                            break;
                        }
                        for (int r = 0; r + j <= m; r++) {
                            int p2 = p / 2 + r;
                            f[i + 1][j + r][p2][q2] +=
                                (((f[i][j][p][q] * numsPower[i + 1][r]) % mod) *
                                    ifac[r]) %
                                mod;
                            f[i + 1][j + r][p2][q2] %= mod;
                        }
                    }
                }
            }
        }
        long res = 0;
        for (int p = 0; p <= m * 2; p++) {
            for (int q = 0; q <= k; q++) {
                if (Integer.bitCount(p) + q == k) {
                    res = (res + ((f[n - 1][m][p][q] * fac[m]) % mod)) % mod;
                }
            }
        }
        return (int) res;
    }
}
```

### 💡 Approach 2: ❌ You don't understand? You'll understand NOW! ✅ 90% Beats — [`Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach2.java`](./Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach2.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

**Approach**

**<span style="color:green">PART 1</span>**

**THE ESSENCE OF THE PROBLEM**

We have `m=2` (the length of the sequence) and `n=5` (the length of the nums).

We need to create sequences of length 2, where:
- Each element has an index from 0 to 4
- **Order is important!** `[0,1]` and `[1,0]` are different sequences

---

**EXAMPLE OF WORK**

Let's say we're at index processing step 0. We've already selected some elements before that.

**Case 1:** We have not selected any elements yet (`chosen=0`), there are `remaining=2` available positions.

We want to take index 0 exactly `cnt=1` times.

**question:** How many ways can one element with index 0 be placed in two positions?

**Response:** `C[2][1] = 2` methods:
- `[0, _]` — index 0 in the first position
- `[_, 0]` — index 0 in the second position

---

**Case 2:** We have already selected 1 element (`chosen=1'), with `remaining=1` available position.

We want to take the index 0 exactly `cnt=1` times.

**Methods:** `C[1][1] = 1` method:
- You can only bet on the remaining position.

---

**WHY IS THIS NEEDED IN THE TASK?**

We don't explicitly iterate through the sequences (there are too many of them), but rather count **combinatorially.**:

- When we say "index 0 occurs 1 time, index 1 occurs 1 time"
- We need to know: how many ways can we create sequences with such frequencies?
- The answer is: `C[2][1] * C[1][1] = 2 * 1 = 2` The method:
  - `[0,1]` and `[1,0]`

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:red">STEP 1</span>**

Creating a table of size `(m+1) × (m+1)` to store `C[n][k]`.

**WHY M+1?**

Because we need binomial coefficients **from 0 to m inclusive**!

`m` is the length of the sequence.

We may need `C[a][b]` where:
- `a` — number of available positions (from 0 to m)
- `b` — how many positions do we want to occupy (from 0 to m)

**Examples when values from 0 to m are needed:**

- `C[0][0] = 1` — when there are no empty positions left and we don't want to add anything
- `C[m][m] = 1` — when all m available positions are occupied by the current index
- `C[2][1] = 2` — when we select 1 out of 2 positions for the current index

---

**IF WE HAD DONE [m][m] instead of [m+1][m+1]**

The array `C[m][m]` would have indexes from 0 to m-1.

We would not be able to address:
- `C[m][0]`, `C[m][1]`, ..., `C[m][m]`
- `C[0][0]`, `C[1][1]`, ..., `C[m][m]`

We would get **ArrayIndexOutOfBoundsException**!
---
---

---
**<span style="color:red">STEP 2</span>**

Fill in the edges:
- `C[i][0] = 1` — there is only one way to select 0 from i elements (do not select anything)
- `C[i][i] = 1` — all i elements can be selected in one way

---
**<span style="color:red">STEP 3</span>**

**Pascal's Formula:**
`C(n,k) = C(n-1,k-1) + C(n-1,k)`

**Meaning:**
- `C(n-1,k-1)` — cases where we INCLUDE the current element
- `C(n-1,k)` — cases where we DO NOT include the current element

---

**APPLICATION FOR EXAMPLE WITH m=2**

Table C for m=2:

**How it is used:**
- If there are 2 positions left and we want to take 1 of them → `C[2][1] = 2`
- If there is 1 position left and we want to take 1 of them → `C[1][1] = 1`
- If there are 2 positions left and we want to take 2 of them → `C[2][2] = 1`

---

**WHY IS THIS THE CASE FROM THE CONDITION?**

The condition says: "Return the sum of the array of products for all valid magical sequences"

We must take into account **ALL** sequences, including different orders. Binomial coefficients are a mathematical way to account for all permutations without explicit iteration.

Without them, we would manually iterate through all the `n^m` sequences, which is impossible for m=30, n=50 (`50^30` is an astronomical number).

**<span style="color:green">PART 2</span>**

**<span style="color:red">STEP 1</span>**

**What does:** Creating a 'pow` table of size `n × (m+1)`
**Why:** To store `nums[i]^cnt` for all i and all powers from 0 to m
**Example for n=5, m=2:** 5×3 table, where:
- `pow[0][0]`, `pow[0][1]`, `pow[0][2]` — degrees of nums[0]
- `pow[1][0]`, `pow[1][1]`, `pow[1][2]` — degrees of nums[1]
- etc.

---
**<span style="color:red">STEP 2</span>**

**Line 3**

**What does:** `nums[i]^0 =1` for any number
**Why:** Any number to the power of zero = 1. This is the base for calculating the remaining degrees.
**Example:** If nums[2] = 100, then `pow[2][0] = 1`

---
**<span style="color:red">STEP 3</span>**

**Line 4**

**What does:** Iterating through the powers from 1 to m
**Why:** Calculate nums[i]^1, nums[i]^2, ..., nums[i]^m

---
**<span style="color:red">STEP 4</span>**

**Line 5**

**Taking it apart:**

1. `(long)pow[i][cnt-1]` — take the **previous** (cnt-1) degree and convert it to long
   **Why:** To avoid int overflow during multiplication

2. `* nums[i]` — multiply the previous power by the number
   **Example:** If `pow[3][1] = nums[3]` and we want `pow[3][2]`, then multiply by nums[3]

3. `%MOD` — we take the remainder of the division by MOD
   **Why:** So that the numbers do not exceed the limits and the answer is modulo

4. `(int)` — convert back to int
   **Why:** Since our pow table is of type int[][]

---

**WHY IS THIS THE CASE FROM THE TASK CONDITION?**

The problem has a **sequence product**:
`nums[seq[0]] * nums[seq[1]] * ... * nums[seq[m-1]]`

If the index `i` occurs in the sequence `cnt` once, then its contribution to the product = `nums[i]^cnt`

**Example from the condition:** For the sequence `[0,1]`:
- Index 0 occurs 1 time → contribution = `nums[0]^1 = 5^1 = 5`
- Index 1 occurs 1 time → contribution = `nums[1]^1 = 4^1 = 4`
- Total product = `5 × 4 = 20`

---

**WHY PRECOMPUTE DEGREES?**

In order not to calculate `nums[i]^cnt` every time for O(cnt), but to take the finished value for O(1).

**Without precomputation:** I would have to multiply nums[i] cnt times → very slowly each time.

**With precomputation:** All degrees are calculated in advance, we use them instantly.

---

**<span style="color:green">PART 3</span>**

**<span style="color:red">STEP 1</span>**

**What does:** Creating a 4-dimensional array for dynamic programming

**Dimensions:**
1. `n + 1` — processed indexes from 0 to n (inclusive)
2. `k + 1` — number of single bits from 0 to k
3. `m + 1` — carry from 0 to m
4. `m + 1` — selected elements from 0 to m

**Why such dimensions:**
- `n+1` — because we are processing n indexes, and we need the "after processing all" state
- `k+1` — because we need exactly k units
- `m+1` for carry — because carry cannot exceed m (the maximum number of identical indexes)
- `m+1` for chosen — because we can choose from 0 to m elements

---

**<span style="color:red">STEP 2</span>**

**What does:** Initialization of the initial state

**Status Parameters:**
- `0` — not a single index from nums has been processed
- `0` — 0 single bits in a number
- `0` — carry = 0
- `0` — 0 sequence elements are selected

**Value = 1** is the base from which we will make the transitions

---

**WHAT DOES dp[pos][bits][carry][chosen] MEAN?**

This is **the sum of the products** for all partial sequences, where:
- Processed the first `pos` indexes of the nums array
- There are already `bits` of single bits in the current number
- There is a `carry' (transfer) to the next digit
- `chosen` sequence elements from m have already been selected

---

**AN EXAMPLE OF THE INITIAL STATE**

`dp[0][0][0][0] = 1` means:
- We haven't looked at any of the nums indexes yet (pos=0)
- There are 0 single bits in our number (bits=0)
- No carry (carry=0)
- Not a single element of the sequence was selected (chosen=0)
- Sum of products = 1 (neutral element for multiplication)

---

**ANALOGY**

Imagine that we are building a number, and:
- `pos` — which "digit" are we currently processing
- `bits` — how many units have already been delivered
- `carry` — what is "in mind" when adding
- `chosen` — how many digits have already been used

We start with an empty state (all zeros) and a value of 1.

---
**<span style="color:green">PART 4</span>**

**<span style="color:red">STEP 1</span>**

**Iterating through all states**

**What does:** We go through ALL possible DP states
**Why:** Find all non-empty states from which transitions can be made
**Optimization:** `if (dp[...] == 0) continue` — skip zero-sum states (there are no such sequences)

---
**<span style="color:red">STEP 2</span>**

**What does:** Calculate how many more items you need to select
**Why:** To know the maximum `cnt` for the current index
**Example:** If `m=5` and already `chosen=2', then `remaining=3` — we can take the current index from 0 to 3 times

---
**<span style="color:red">STEP 3</span>**

**Line 7**

**What does:** Iterate over how many times we will take the current `pos` index
**Why:** Consider all frequency options for this index
**Example:** `cnt` can be 0, 1, 2, 3 — from "do not take at all" to "take all remaining positions"

---

**Lines 8-9: Bit handling and carry**

**What does:** We model binary addition
**Why:** Take into account the contribution of the current index to the bit representation

**Explanation:**
- `total = carry + cnt` — adding the carry with the amount of the current index
- `(total & 1)` — the least significant bit of the sum (0 or 1)
- `new_bits = bits + (total & 1)` — increment the counter of single bits
- `new_carry = total >> 1` — new carry (division by 2)

**Example:** If `carry=1`, `cnt=2`:
- `total = 1 + 2 = 3` (binary `11`)
- `new_bits = bits + (3 & 1) = bits + 1` (added one unit)
- `new_carry = 3 >> 1 = 1` (moving a unit to the next digit)

---

**Line 10: Checking boundaries**

**What does:** Check that the new values are within acceptable limits
**Why:** Cut off impossible states
- `new_bits <= k` — if you have already exceeded k units, then it is useless
- `new_carry <= m` — the transfer cannot be more than m

---

**Lines 11-13: Calculating the new contribution**

**What does:** Calculate how many new sequences are added

**Analysis:**
- `dp[pos][bits][carry][chosen]` — the current sum of the products
- `* C[remaining][cnt]` — multiplied by the number of ways to place the `cnt` elements
- `* pow[pos][cnt]` — multiply by the contribution of the current index to the product (`nums[pos]^cnt`)
- `%MOD` — take modulo at each step
- `(long)` — convert to long to avoid overflow

---

**Lines 14-16: DP Update**

**What does:** Add the calculated contribution to the new state
**Why:** Accumulate the sum of the products for all sequences

**New condition:**
- `pos+1` — moved to the next index
- `new_bits` — the updated number of units
- `new_carry` — new transfer
- `chosen+cnt` — the total number of selected items

---

**A SIMPLE EXAMPLE**

Let's say the current state is: `dp[1][1][0][2] = 10` ( there are already some sequences)

We process index 1 (`pos=1`), `remaining=3`, take `cnt=2`:

1. `total = 0 + 2 = 2` → `new_bits = 1 + 0 = 1`, `new_carry = 1`
2. `C[3][2] = 3` ( a way to place 2 items in 3 positions)
3. `pow[1][2] = nums[1]^2` (contribution to the work)
4. `add = 10 * 3 * nums[1]^2`
5. Add to `dp[2][1][1][4]`

---

**<span style="color:green">PART 5</span>**

**<span style="color:red">STEP 1</span>**

**What does:** We go through all possible end hyphenations
**Why:** After processing all the indexes, we may still have a carry, which also gives single bits.

---
**<span style="color:red">STEP 2</span>**

**What does:** Just to be clear, we need exactly k units in the end.

---
**<span style="color:red">STEP 3</span>**

**Lines 4-7: The most important part!**

**EXPLANATION BY EXAMPLE**

Let's say we have **m=2, k=1, nums=[63]** (the same test where there was 0):

**What happens in DP:**
- We take the index 0 two times: `cnt=2`
- `carry=0, cnt=2` → `total=2`
- `new_bits = 0 + (2 & 1) = 0 + 0 = 0`
- `new_carry = 2 >> 1 = 1`

At the end of DP, we have the condition: `dp[1][0][1][2]` ( value = 3969)

**Now in the final cycle:**
- `carry=1`, `carry_bits = Integer.bitCount(1) = 1`
- `carry_bits <= k` (1 <= 1) ✅
- We appeal to: `dp[1][1 - 1][1][2] = dp[1][0][1][2] = 3969`
- Add to the result!

---

**WHY DOES IT WORK THIS WAY?**

In the state of `dp[n][bits][carry][m]`:
- `bits` is the number of units **already counted** in the DP process
- `carry` is the remaining carry, which ** also contains single bits**

**Total number of units = bits + bitCount(carry)**

We need to: `bits + bitCount(carry) = k`

Means: `bits = k - bitCount(carry)`

So we take `dp[n][k - carry_bits][carry][m]`

---

**ANOTHER EXAMPLE**

If `k=3`, and at the end:
- `bits=2` (already counted in DP)
- `carry=5` (binary `101` → 2 units)

Total number of units = 2 + 2 = 4 ❌ (not suitable)

What if:
- `bits=1` (already counted in DP)
- `carry=3` (binary `11` → 2 units)

Total number of units = 1 + 2 = 3 ✅ (fits!)

We take `dp[n][3-2=1][3][m]`

---

---
**💡 *Want to go deeper?**

**In my LinkedIn, I cover**

 • System architecture and low-level concepts
 • Principles of security and cryptography
 • How to apply algorithms in real-world projects
 • Documenting the journey of creating a social network from scratch

**♦️ I am writing DETAILED guides on various topics.**

**🔗 [LinkedIn](https://linkedin.com/in/dima853) | 🔗 [Telegram](https://t.me/dima853_code) |**

_Explanation source: [original post](https://leetcode.com/problems/find-sum-of-array-product-of-magical-sequences/solutions/7269067/)_

```java
import java.util.*;

public class Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach2 {
    public int magicalSum(int m, int k, int[] nums) {
        int MOD = (int) (1e9 + 7);
        int n = nums.length;

        int[][] C = new int[m + 1][m + 1];
        for (int i = 0; i <= m; i++) {
            C[i][0] = C[i][i] = 1;
            for (int j = 1; j < i; j++) {
                C[i][j] = (C[i-1][j-1] + C[i-1][j]) % MOD;
            }
        }

        int[][] pow = new int[n][m + 1];
        for (int i = 0; i < n; i++) {
            pow[i][0] = 1;
            for (int cnt = 1; cnt <= m; cnt++) {
                pow[i][cnt] = (int)((long)pow[i][cnt-1] * nums[i] % MOD);
            }
        }

        int[][][][] dp = new int[n + 1][k + 1][m + 1][m + 1];
        dp[0][0][0][0] = 1;

        for (int pos = 0; pos < n; pos++) {
            for (int bits = 0; bits <= k; bits++) {
                for (int carry = 0; carry <= m; carry++) {
                    for (int chosen = 0; chosen <= m; chosen++) {
                        if (dp[pos][bits][carry][chosen] == 0) continue;
                        
                        int remaining = m - chosen;
                        for (int cnt = 0; cnt <= remaining; cnt++) {
                            int total = carry + cnt;
                            int new_bits = bits + (total & 1);
                            int new_carry = total >> 1;
                            
                            if (new_bits <= k && new_carry <= m) {
                                long add = (long)dp[pos][bits][carry][chosen] 
                                    * C[remaining][cnt] % MOD 
                                    * pow[pos][cnt] % MOD;
                                
                                dp[pos+1][new_bits][new_carry][chosen+cnt] = 
                                    (dp[pos+1][new_bits][new_carry][chosen+cnt] + (int)add) % MOD;
                            }
                        }
                    }
                }
            }
        }


        int res = 0;
        for (int carry = 0; carry <= m; carry++) {
            int final_bits = k;

            int carry_bits = Integer.bitCount(carry);
            if (carry_bits <= k) {
                res = (res + dp[n][k - carry_bits][carry][m]) % MOD;
            }
        }

        return res;
    }
}
```

### 💡 Approach 3: From Brute force to Optimal DP Solution | C++ | Java | JavaScript | Python ✅ — [`Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach3.java`](./Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach3.java)

#### 📝 Explanation

<!-- # Magical Sum Problem - Editorial -->

**What's the problem asking?**

We need to find sequences of length `m` where each element is an index from the `nums` array. The twist? When we treat these indices as powers of 2 and sum them up (like $$2^{seq[0]} + 2^{seq[1]} + ...$$), the resulting binary number should have exactly `k` set bits (1s).

We must compute the sum of products:
<div align="center">

$$
\large
\sum\limits_{\text{magical seq}}
\prod_{i=0}^{m-1} nums[seq[i]]
\;\bmod\; (10^9 + 7)
$$

</div>

For each valid "magical" sequence, we calculate the product of the corresponding numbers from `nums`, and sum all these products together.

---

**Intuition**

The key insight is realizing this is about **binary addition with repetition allowed**!

Instead of enumerating every sequence (which explodes combinatorially), we notice something subtle:

*Each sequence corresponds to a **multiset of indices**. What matters is **how many times each index appears**, not the order.*

Here's how we think of it :
- Instead of "sequence of indices", think "how many times do we pick each index?"
- When we add powers of 2, we're literally doing binary addition!

So this becomes a **digit DP problem** where we process each index (bit position) and track:
1. How many indices we've used so far
2. The carry from previous additions
3. How many 1s we've accumulated in our result

---

**Approach**

**Brute Force**

The naive approach would be:
1. Generate **all possible sequences** of length `m` (with repetition allowed)
2. For each sequence, calculate $$2^{seq[0]} + 2^{seq[1]} + ...$$
3. Count set bits in the result
4. If count equals `k`, add the product to our answer

**Why this fails:** With `n=50` and `m=30`, we'd have $$50^{30}$$ sequences to check. That's astronomically large!

**Optimal Solution**

Instead of generating sequences, we use **multiset counting with binary simulation**:

**Key Observations:**
1. Order doesn't matter for bit counting! `[0,1,2]` and `[2,0,1]` give the same binary sum
2. We only care about **how many times** each index appears
3. We can simulate binary addition bit by bit, tracking the carry

**The DP State:**

**Transition Logic:**

**Visual DP Transition:**

**The Magic of Combinatorics:**

When we choose to pick index `i` exactly `cnt` times out of `m` positions, and we've already used `used` positions:
- Remaining positions: `m - used`
- Ways to place `cnt` copies: $$\binom{m-used}{cnt}$$
- Product contribution: $$nums[i]^{cnt}$$

**Complexity**

- **Time complexity:** $$O(n \cdot m^3 \cdot k)$$
  - States: `n` positions × `m` carry values × `m` used count × `k` ones count
  - Each state tries `m` transitions
  - With memoization, each state computed once

- **Space complexity:** $$O(n \cdot m^2 \cdot k)$$
  - DP table size: `55 × 35 × 35 × 35` (using static arrays with max constraints)
  - Precomputed tables: $$O(n \cdot m)$$ for powers, $$O(m^2)$$ for combinations

**Test Cases Walkthrough**

**Test Case 1: Simple Example**

**Test Case 2: With Repetition**

**Test Case 3: Understanding Carry**

<!-- # Code

 -->

**Key Takeaways**

1. **Transform the problem**: From "sequences" to "multisets with counts"
2. **Binary addition insight**: Process bit-by-bit with carry simulation
3. **Combinatorics matter**: Use $$\binom{n}{k}$$ to count arrangements without generating them
4. **Memoization is crucial**: The same state can be reached via different paths
5. **Handle edge cases**: Don't forget the final carry bits at the end!

The beauty of this solution is how it elegantly combines DP, combinatorics, and bit manipulation to solve what initially seems like an intractable counting problem.

_Explanation source: [original post](https://leetcode.com/problems/find-sum-of-array-product-of-magical-sequences/solutions/7268878/)_

```java
import java.util.*;

public class Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach3 {
    private static final int MOD = 1000000007;
    private long[][][][] dp;
    private boolean[][][][] vis;
    private long[][] powNum;
    private long[][] C;
    private int n, m, k;
    
    public int magicalSum(int m, int k, int[] nums) {
        this.n = nums.length;
        this.m = m;
        this.k = k;
        
        // cache all powers so we don't recalculate them a million times
        powNum = new long[n][m + 1];
        for (int i = 0; i < n; i++) {
            powNum[i][0] = 1;
            for (int j = 1; j <= m; j++) {
                powNum[i][j] = (powNum[i][j - 1] * nums[i]) % MOD;
            }
        }
        
        // Pascal's triangle - tells us how many ways to arrange stuff
        C = new long[m + 1][m + 1];
        for (int i = 0; i <= m; i++) {
            C[i][0] = C[i][i] = 1;
            for (int j = 1; j < i; j++) {
                C[i][j] = (C[i - 1][j - 1] + C[i - 1][j]) % MOD;
            }
        }
        
        // memo table for our recursion
        dp = new long[n + 1][m + 1][m + 1][k + 1];
        vis = new boolean[n + 1][m + 1][m + 1][k + 1];
        
        return (int)dfs(0, 0, 0, 0);
    }
    
    private long dfs(int pos, int carry, int used, int ones) {
        if (pos == n) {
            // handle any leftover carry bits at the end
            int extra = 0;
            int c = carry;
            while (c > 0) {
                if ((c & 1) == 1) extra++;
                c >>= 1;
            }
            return (used == m && ones + extra == k) ? 1 : 0;
        }
        
        if (ones > k) return 0; // early exit if we already have too many ones
        
        if (vis[pos][carry][used][ones]) return dp[pos][carry][used][ones];
        vis[pos][carry][used][ones] = true;
        
        long ans = 0;
        
        // try picking this index anywhere from 0 to (m-used) times
        for (int cnt = 0; cnt + used <= m; cnt++) {
            int total = carry + cnt; // binary addition: carry + new picks
            int bit = total & 1; // the bit we get at this position
            int nextCarry = total >> 1; // what carries forward
            int nextOnes = ones + bit;
            
            if (nextOnes > k) continue; // don't waste time on hopeless paths
            
            long subResult = dfs(pos + 1, nextCarry, used + cnt, nextOnes);
            if (subResult == 0) continue;
            
            // multiply by: ways to arrange × product contribution
            long ways = C[m - used][cnt];
            long prod = powNum[pos][cnt];
            ans = (ans + subResult % MOD * ways % MOD * prod % MOD) % MOD;
        }
        
        dp[pos][carry][used][ones] = ans;
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3539_find_sum_of_array_product_of_magical_sequences/java/Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach1Test.java)
- [`Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3539_find_sum_of_array_product_of_magical_sequences/java/Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach2Test.java)
- [`Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3539_find_sum_of_array_product_of_magical_sequences/java/Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
