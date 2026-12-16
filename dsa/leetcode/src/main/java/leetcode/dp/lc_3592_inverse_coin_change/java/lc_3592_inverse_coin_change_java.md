<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3592 — Inverse Coin Change

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3592** | 🟡 Medium | Array, Dynamic Programming | [`Solution3592_InverseCoinChange_Approach1.java`](./Solution3592_InverseCoinChange_Approach1.java) · [`Solution3592_InverseCoinChange_Approach2.java`](./Solution3592_InverseCoinChange_Approach2.java) · [`Solution3592_InverseCoinChange_Approach3.java`](./Solution3592_InverseCoinChange_Approach3.java) | [Open Problem](https://leetcode.com/problems/inverse-coin-change/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **1-indexed** integer array `numWays`, where `numWays[i]` represents the number of ways to select a total amount `i` using an **infinite** supply of some _fixed_ coin denominations. Each denomination is a **positive** integer with value **at most** `numWays.length`.

However, the exact coin denominations have been _lost_. Your task is to recover the set of denominations that could have resulted in the given `numWays` array.

Return a **sorted** array containing **unique** integers which represents this set of denominations.

If no such set exists, return an **empty** array.

**Example 1:**

**Input:** numWays = [0,1,0,2,0,3,0,4,0,5]

**Output:** [2,4,6]

**Explanation:**

Amount | Number of ways | Explanation  
---|---|---  
1 | 0 | There is no way to select coins with total value 1.  
2 | 1 | The only way is `[2]`.  
3 | 0 | There is no way to select coins with total value 3.  
4 | 2 | The ways are `[2, 2]` and `[4]`.  
5 | 0 | There is no way to select coins with total value 5.  
6 | 3 | The ways are `[2, 2, 2]`, `[2, 4]`, and `[6]`.  
7 | 0 | There is no way to select coins with total value 7.  
8 | 4 | The ways are `[2, 2, 2, 2]`, `[2, 2, 4]`, `[2, 6]`, and `[4, 4]`.  
9 | 0 | There is no way to select coins with total value 9.  
10 | 5 | The ways are `[2, 2, 2, 2, 2]`, `[2, 2, 2, 4]`, `[2, 4, 4]`, `[2, 2, 6]`, and `[4, 6]`.  
  
**Example 2:**

**Input:** numWays = [1,2,2,3,4]

**Output:** [1,2,5]

**Explanation:**

Amount | Number of ways | Explanation  
---|---|---  
1 | 1 | The only way is `[1]`.  
2 | 2 | The ways are `[1, 1]` and `[2]`.  
3 | 2 | The ways are `[1, 1, 1]` and `[1, 2]`.  
4 | 3 | The ways are `[1, 1, 1, 1]`, `[1, 1, 2]`, and `[2, 2]`.  
5 | 4 | The ways are `[1, 1, 1, 1, 1]`, `[1, 1, 1, 2]`, `[1, 2, 2]`, and `[5]`.  
  
**Example 3:**

**Input:** numWays = [1,2,3,4,15]

**Output:** []

**Explanation:**

No set of denomination satisfies this array.

**Constraints:**

  * `1 <= numWays.length <= 100`
  * `0 <= numWays[i] <= 2 * 10^8`

---

## ☕ Java Solutions

### 💡 Approach 1: [Understanding Guaranteed] Greedy: Step by Step Solution Guide | Python | Java | C++ — [`Solution3592_InverseCoinChange_Approach1.java`](./Solution3592_InverseCoinChange_Approach1.java)

#### 📝 Explanation

**Hint**

Theorem 1: There can be at most one final set of denominations. In other words, the final solution is unique. _Why?_
Theorem 2: Say you have a set of denominations, resulting in `myWays` ways to get specific totals, matching `numWays[1...x]`. i.e., `myWays[i] = numWays[i] for 1 ... x`. But in `numWays[x + 1]`, you see that `numWays[x + 1] = 4`, but `myWays[x + 1] = 2`, then there is no solution. _Why?_

Unique to this solution, we explain the "why" behind every detail. Read on!

**Approach**

**Detailed "why" later, for those who want to understand deeper.*

Scan totals from 1 to n.

Start with an empty basket.

Add coins to the basket as we go (criteria for picking up a coin below).

Maintain `myWays`, where `myWays[x]` = ways we can reach total `x` using the coins in the basket so far (after scanning through `1...x`).

If `myWays[x] == numWays[x]`, move on.

If `myWays[x] + 1 == numWays[x]` → add `x` as a coin in our basket and update `myWays`, so `myWays[x...n]` accounts for ways with the new coin `x`.

If `myWays[x] + 1 < numWays[x]` → no solution. (*_see below for why_).

The final coin set is the unique answer (*_Theorem 1 below_).

**From Comment: How to update `myWays` after accounting coin `x`?**

If `myWays[x] + 1 == numWays[x]`, we are updating `myWays` after we decide to account for a new coin of value `x`, as the new coin will create new ways to form "piles" for totals from x to n.

Let `j` be a value between `x` and `n`. i.e., `x <= j <= n`. With the new coin of value `x`, the number of ways to form total `j` is incremented by the number of ways to form `j - x`, because, remember, `x` is the new coin.

_Follow Up:_ It's important that we loop from `x` to `n`, not in a random order. _Why?_

**Before We Dive In**

**Building Blocks**

**Theorem 1: There can be at most one final set of denominations.**

Intuition:
Assume two denomination sets, A and B, both fit every count.

Let `t` be the smallest value where the two sets differ.

Up to `t − 1`, both sets give the same results (number of ways to build totals from 1 to `t - 1`).

At total `t`, one set has coin `t` and the other does not.

A set that has coin `t` creates an extra way: the single-coin pile `[t]`.

The set without coin `t` cannot create that pile.

So the two sets give different counts at `t`.

That contradicts the starting claim that both fit every count.

Therefore only one coin set can fit the data.

Conclusion: **if any solution exists, it is unique.**

**Definitions**

Since the solution is unique,

* Let `myWays[x]` = ways we can reach total `x` using the coins we've chosen so far, after we scanning through `1...x`.
* At the start, the list is all zeros except myWays[0] = 1 (there is 1 way to build an empty pile).

**Theorem 2: At total t + 1, "Gap" = 1 => Add coin t + 1**

Suppose counts match for all totals up to `t`.

Then at `t + 1`, our comparison shows

We define this as "gap is 1".

Any new coin smaller than `t + 1` was already considered earlier. It cannot create an extra pile for total `t + 1`.

Our only option left to create another way for the total `t + 1` is the pile `[t + 1]`.

So we must add coin `t + 1` to our set.

Conclusion: **whenever the gap is exactly one, the next value itself is a coin.**

_Explanation source: [original post](https://leetcode.com/problems/inverse-coin-change/solutions/6870935/)_

```java
import java.util.*;

public class Solution3592_InverseCoinChange_Approach1 {
    public List<Integer> findCoins(int[] numWays) {
        int n = numWays.length;
        long[] myWays = new long[n + 1];
        myWays[0] = 1;
    
        List<Integer> res = new ArrayList<>();
    
        for (int i = 1; i <= n; i++) {
            // If `myWays[x] == numWays[x]`, move on.
            if (myWays[i] == numWays[i - 1]) continue;
    
            // If `myWays[x] + 1 == numWays[x]` → add that value as a coin in our basket and update `myWays`, so `myWays[x...n]` accounts for ways with the new coin.
            if (numWays[i - 1] - myWays[i] == 1) {
                res.add(i);
                for (int j = i; j <= n; j++) {
                    myWays[j] += myWays[j - i];
                }
    
            // If `myWays[x] + 1 < numWays[x]` → no solution. (*see below for why)
            } else {
                return Collections.emptyList();
            }
        }
        return res;
    }
}
```

### 💡 Approach 2: 💯 beat 🥇| Unbounded Knapsack 🎒| Reverse 🔄 DP | Example walkthrough 🚶‍♂️| Well explained 💡  — [`Solution3592_InverseCoinChange_Approach2.java`](./Solution3592_InverseCoinChange_Approach2.java)

#### 📝 Explanation

**🪙 Recover Coin Denominations from `numWays`**

---

**1. 📝 Problem Understanding**

You’re given a **1-indexed** array `numWays` of length *N*, where:

* `numWays[i]` = number of ways to make amount *i* using an infinite supply of some unknown coins (denominations ≤ *N*).

**Task:** Recover the sorted list of unique coin values that would produce **exactly** the given `numWays` when you ran the standard “Coin Change II” DP. If no such coin set exists, return an empty list.

---

**2. 💡 Inverse-DP Intuition & Logic**

1. **Forward Coin Change (LeetCode 518)**: Given coins, we build a `dp[]` such that

   After this, `dp[i]` equals the number of combinations to form *i*.

2. **Key Inference for Inverse**:

   * A new coin of value *i* adds **exactly** `dp[i - i] = dp[0] = 1` extra way at index *i* on first introduction.
   * If our simulated `dp[i]` is **one less** than `numWays[i]`, that missing “1 way” must come from a coin of value *i*.
   * If `dp[i]` already equals `numWays[i]`, skip coin *i*.
   * Any other difference (e.g. `dp[i] > numWays[i]` or `dp[i] < numWays[i] - 1`) ⇒ impossible.

3. **Algorithm Steps**:

   1. Initialize `dp[0]=1`, `dp[1..N]=0`, and empty `coins` list.
   2. For `i` from **1** to **N**:

      * Let `target = numWays[i-1]`, `current = dp[i]`.
      * If `current == target - 1`, **add coin** *i* and update:

      * If `dp[i] != target` after possible update, return `[]`.
   3. Return `coins`.

---

**3. 🔗 Relation to LeetCode 518 (Coin Change II)**

We’re essentially **replaying** the Coin Change II DP, but decide **when** to introduce each coin by checking against a provided `dp[]` (“numWays”).

* **Forward**: known coins → compute `dp[]`.
* **Inverse**: known `dp[]` → recover coins.

---

**4🕹️ Forward DP Example (Build `dp[]` from coins)**

**Problem**: Count the number of ways to make up `amount = 5` using coins `[1, 2, 5]`

**Intuition**

We use a 1D DP array where `dp[i]` represents the number of ways to make sum `i`.
Start with `dp[0] = 1` (1 way to make 0, using no coins), rest are 0.

---

**✅ Initialization**

---

**1️⃣ Use coin = 1**

We update all `dp[j]` from `j = 1` to `5` with:

**Step-by-step update**

* j = 1: `dp[1] += dp[0]` → `0 + 1 = 1`
* j = 2: `dp[2] += dp[1]` → `0 + 1 = 1`
* j = 3: `dp[3] += dp[2]` → `0 + 1 = 1`
* j = 4: `dp[4] += dp[3]` → `0 + 1 = 1`
* j = 5: `dp[5] += dp[4]` → `0 + 1 = 1`

➡️ Resulting `dp[]`:

---

**2️⃣ Use coin = 2**

We now update `dp[j]` from `j = 2` to `5` with:

**Step-by-step update**

* j = 2: `dp[2] += dp[0]` → `1 + 1 = 2`
* j = 3: `dp[3] += dp[1]` → `1 + 1 = 2`
* j = 4: `dp[4] += dp[2]` → `1 + 2 = 3`
* j = 5: `dp[5] += dp[3]` → `1 + 2 = 3`

➡️ Resulting `dp[]`:

---

**3️⃣ Use coin = 5**

Now only update `j = 5`:

➡️ Final `dp[]`:

---

**✅ Final Answer**

`dp[5] = 4`
There are 4 ways to make amount 5:

1. `1 + 1 + 1 + 1 + 1`
2. `1 + 1 + 1 + 2`
3. `1 + 2 + 2`
4. `5`

---

**⏱️ Time Complexity**

* **O(n \* amount)** where `n = number of coins`
* Here: `O(3 * 5) = O(15)`

**📦 Space Complexity**

* **O(amount + 1)** for `dp[]` array

---

**5. 🕵️‍♂️ Inverse-DP Example (Recover coins)**

**Given** `numWays = [1,2,2,3,4]` for amounts 1..5, **recover** coins.

**i = 1** (amount=1)

* target = 1, current = dp\[1]=0 → matches `target–1` ⇒ add coin 1
* Update j=1..5 via dp\[j]+=dp\[j-1]:

coins = \[1]

**i = 2** (amount=2)

* target = 2, current = dp\[2]=1 → matches `target–1` ⇒ add coin 2
* Update j=2..5 via dp\[j]+=dp\[j-2]:

coins = \[1,2]

**i = 3** (amount=3)

* target = 2, current = dp\[3]=2 → matches `target` ⇒ skip

**i = 4** (amount=4)

* target = 3, current = dp\[4]=3 → matches `target` ⇒ skip

**i = 5** (amount=5)

* target = 4, current = dp\[5]=3 → matches `target–1` ⇒ add coin 5
* Update j=5 via dp\[5]+=dp\[0]:

coins = \[1,2,5]

**Final** `coins = [1, 2, 5]`
Matches `numWays` exactly.

---

**6. 🛠️ Code Reference**

---

**7. ⏱️ Time & Space Complexity**

* **Time:** O(N²) in the worst case (each coin addition does O(N) updates).
* **Space:** O(N) for the `dp` array and output list.

---

💬 *Comment below with questions!*

_Explanation source: [original post](https://leetcode.com/problems/inverse-coin-change/solutions/6872080/)_

```java
import java.util.*;

public class Solution3592_InverseCoinChange_Approach2 {
   static public List<Integer> findCoins(int[] numWays) {
        int n = numWays.length;
        int[] dp = new int[n + 1];
        ArrayList<Integer> coins = new ArrayList<>();
        dp[0] = 1;

        for (int i = 0; i < n; i++) {
            int amount = i + 1, ways = numWays[i];
            if (ways > 0 && dp[amount] == ways - 1) {
                coins.add(amount);
                for (int coin = amount; coin <= n; coin++) {
                    dp[coin] += dp[coin - amount];
                }
            }

            if (dp[amount] != ways) return new ArrayList<>();
        }
        return coins;
    }
}
```

### 💡 Approach 3: [Java/C++/Python] Reverse DP — [`Solution3592_InverseCoinChange_Approach3.java`](./Solution3592_InverseCoinChange_Approach3.java)

#### 📝 Explanation

**🙌 TLDR**

This is a greedy reverse of the classic coin change DP.
At each step, we assume the first new reachable amount is a coin,
and subtract its influence forward.
If anything breaks, return [].

**💡 Intuition**

We are given the result of a classic unbounded coin change problem — the array numWays where numWays[i] is the number of ways to make amount i using some set of coin denominations.

Our task is to reverse engineer the original set of coin values.

**🧠 Key Idea**

We assume dp[0] = 1 (1 way to make amount 0), so we prepend 1 to the front of numWays.

Then, for each amount a from 1 to n, we check if it's the first time this amount can be made (i.e., dp[a] == 1).
If so, we assume a is a coin denomination.

Once we pick a coin a, we subtract its contribution from all future amounts.
This simulates reversing the dynamic programming build-up.

**✅ Validity Check**

If at any point dp[a] > 1, it means a is already reachable in multiple ways before we add a as a coin — contradiction.

If any dp[v] becomes negative during subtraction, it's an invalid configuration.

Otherwise, we collect all such a values as our answer.

**🕒 Complexity**

Time: `O(n^2)`
Space: `O(1)`

_Explanation source: [original post](https://leetcode.com/problems/inverse-coin-change/solutions/6870900/)_

```java
import java.util.*;

public class Solution3592_InverseCoinChange_Approach3 {
    public List<Integer> findCoins(int[] numWays) {
            int n = numWays.length, dp[] = new int[n + 1];
            dp[0] = 1;
            for (int i = 0; i < n; ++i) {
                dp[i + 1] = numWays[i];
            }
    
            List<Integer> res = new ArrayList<>();
            for (int a = 1; a <= n; ++a) {
                if (dp[a] > 1) return new ArrayList<>();
                if (dp[a] == 0) continue;
                res.add(a);
                for (int v = n; v >= a; --v) {
                    dp[v] -= dp[v - a];
                    if (dp[v] < 0) return new ArrayList<>();
                }
            }
            return res;
        }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3592_InverseCoinChange_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3592_inverse_coin_change/java/Solution3592_InverseCoinChange_Approach1Test.java)
- [`Solution3592_InverseCoinChange_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3592_inverse_coin_change/java/Solution3592_InverseCoinChange_Approach2Test.java)
- [`Solution3592_InverseCoinChange_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3592_inverse_coin_change/java/Solution3592_InverseCoinChange_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
