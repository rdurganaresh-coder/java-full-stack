<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2483 — Minimum Penalty for a Shop

### *Strings · String, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2483** | 🟡 Medium | String, Prefix Sum | [`Solution2483_MinimumPenaltyForAShop_Approach1.java`](./Solution2483_MinimumPenaltyForAShop_Approach1.java) · [`Solution2483_MinimumPenaltyForAShop_Approach2.java`](./Solution2483_MinimumPenaltyForAShop_Approach2.java) · [`Solution2483_MinimumPenaltyForAShop_Approach3.java`](./Solution2483_MinimumPenaltyForAShop_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-penalty-for-a-shop/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given the customer visit log of a shop represented by a **0-indexed** string `customers` consisting only of characters `'N'` and `'Y'`:

  * if the `i^th` character is `'Y'`, it means that customers come at the `i^th` hour
  * whereas `'N'` indicates that no customers come at the `i^th` hour.



If the shop closes at the `j^th` hour (`0 <= j <= n`), the **penalty** is calculated as follows:

  * For every hour when the shop is open and no customers come, the penalty increases by `1`.
  * For every hour when the shop is closed and customers come, the penalty increases by `1`.



Return _the**earliest** hour at which the shop must be closed to incur a **minimum** penalty._

**Note** that if a shop closes at the `j^th` hour, it means the shop is closed at the hour `j`.

**Example 1:**
    
    
    **Input:** customers = "YYNY"
    **Output:** 2
    **Explanation:** 
    - Closing the shop at the 0^th hour incurs in 1+1+0+1 = 3 penalty.
    - Closing the shop at the 1^st hour incurs in 0+1+0+1 = 2 penalty.
    - Closing the shop at the 2^nd hour incurs in 0+0+0+1 = 1 penalty.
    - Closing the shop at the 3^rd hour incurs in 0+0+1+1 = 2 penalty.
    - Closing the shop at the 4^th hour incurs in 0+0+1+0 = 1 penalty.
    Closing the shop at 2^nd or 4^th hour gives a minimum penalty. Since 2 is earlier, the optimal closing time is 2.
    

**Example 2:**
    
    
    **Input:** customers = "NNNNN"
    **Output:** 0
    **Explanation:** It is best to close the shop at the 0^th hour as no customers arrive.

**Example 3:**
    
    
    **Input:** customers = "YYYY"
    **Output:** 4
    **Explanation:** It is best to close the shop at the 4^th hour as customers arrive at each hour.
    

**Constraints:**

  * `1 <= customers.length <= 10^5`
  * `customers` consists only of characters `'Y'` and `'N'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2483_MinimumPenaltyForAShop_Approach1.java`](./Solution2483_MinimumPenaltyForAShop_Approach1.java)

```java
import java.util.*;

public class Solution2483_MinimumPenaltyForAShop_Approach1 {

    public int bestClosingTime(String customers) {
        int curPenalty = 0;
        for (int i = 0; i < customers.length(); i++) {
            if (customers.charAt(i) == 'Y') {
                curPenalty++;
            }
        }

        // Start with closing at hour 0, the penalty equals all 'Y' in closed hours.
        int minPenalty = curPenalty;
        int earliestHour = 0;

        for (int i = 0; i < customers.length(); i++) {
            char ch = customers.charAt(i);

            // If status in hour i is 'Y', moving it to open hours decrement
            // penalty by 1. Otherwise, moving 'N' to open hours increment
            // penatly by 1.
            if (ch == 'Y') {
                curPenalty--;
            } else {
                curPenalty++;
            }

            // Update earliestHour if a smaller penatly is encountered.
            if (curPenalty < minPenalty) {
                earliestHour = i + 1;
                minPenalty = curPenalty;
            }
        }

        return earliestHour;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2483_MinimumPenaltyForAShop_Approach2.java`](./Solution2483_MinimumPenaltyForAShop_Approach2.java)

```java
import java.util.*;

public class Solution2483_MinimumPenaltyForAShop_Approach2 {

    public int bestClosingTime(String customers) {
        // Start with closing at hour 0 and assume the current penalty is 0.
        int minPenalty = 0, curPenalty = 0;
        int earliestHour = 0;

        for (int i = 0; i < customers.length(); i++) {
            char ch = customers.charAt(i);

            // If status in hour i is 'Y', moving it to open hours decrement
            // penalty by 1. Otherwise, moving 'N' to open hours increment
            // penatly by 1.
            if (ch == 'Y') {
                curPenalty--;
            } else {
                curPenalty++;
            }

            // Update earliestHour if a smaller penatly is encountered.
            if (curPenalty < minPenalty) {
                earliestHour = i + 1;
                minPenalty = curPenalty;
            }
        }

        return earliestHour;
    }
}
```

### 💡 Approach 3: Most Opt🔥3Approach(Prefix,Greedy&DP) Beats100%🔥🔥(O(n),O(1))const.space🔥 — [`Solution2483_MinimumPenaltyForAShop_Approach3.java`](./Solution2483_MinimumPenaltyForAShop_Approach3.java)

#### 📝 Explanation

**Problem Restated Clearly**

You are given a string customers of length n:

- 'Y' → customers came at that hour

- 'N' → no customers came

If the shop closes at hour j:

- Hours [0 … j-1] → shop is open

- Hours [j … n-1] → shop is closed

Penalty Rules

- Open + 'N' → +1

- Closed + 'Y' → +1

Return the earliest hour j that gives the minimum total penalty
**Key Observation**

For a closing hour j:

- penalty(j) =
    `(# of 'N' in [0 … j-1]) +
    (# of 'Y' in [j … n-1])`

So the problem is just about balancing wasted open hours vs missed customers.
**APPROACH 1 — Brute Force (Baseline, Not Optimal)**

Idea

Try every closing hour j and compute penalty directly.

Complexity

- Time: O(n²) ❌

- Space: O(1)

Useful only to understand the problem — not interview-worthy.

**APPROACH 2 — Prefix & Suffix Count (O(n), Clean)**

Idea

Precompute:

- prefixN[i] → number of 'N' in [0 … i-1]

- suffixY[i] → number of 'Y' in [i … n-1]

Then:

- penalty(j) = prefixN[j] + suffixY[j]

Complexity

- Time: O(n)

- Space: O(n)

**APPROACH 3 — Greedy / Running Penalty (BEST)**

🔑 Key Insight

- Start with shop closed all day.

- Initial penalty = total 'Y' (all customers missed)

- Move closing time hour by hour:

- 'Y' → penalty decreases

- 'N' → penalty increases

- Track the minimum penalty and earliest hour.

Complexity

- Time: O(n)

- Space: O(1)

✅ Interview-optimal

✅ Simplest implementation

Code

**Final Takeaways**

- Brute force → understanding only

- Prefix/suffix → clean but extra space

- Greedy running penalty → best possible solution

This problem is a classic greedy prefix optimization pattern — very common in interviews.

**Can this be solved using DP?**

✅ Yes — but it’s overkill

Define:

`dp[j] = minimum penalty if shop closes at hour j`

Then:

`dp[j] = dp[j-1]
        + (customers[j-1] == 'N' ? 1 : 0)   // newly open wasted hour
        - (customers[j-1] == 'Y' ? 1 : 0)   // customer now served`

Base case:

`dp[0] = total number of 'Y'   // shop closed all day`

- You compute dp left → right and pick the minimum.

Why DP is unnecessary

- Only depends on previous state

- No branching decisions

- No overlapping subproblems

- No optimal substructure in the DP sense

- This is 1D DP that collapses into a greedy running sum.

**Can this be solved using Two Pointers?**

 Not meaningfully

Two pointers are useful when:

- you shrink/expand a window

- both ends move based on constraints

- decisions depend on relative positions

Here:

- Closing hour j is a single cut point

- Left side = open, right side = closed

- There is no dynamic window or interaction between ends

You can force a two-pointer style by:

- one pointer counting 'N' from left

- one pointer counting 'Y' from right

But:

- both pointers only move monotonically once

- they never interact

- it collapses into prefix + suffix counting

```

_Explanation source: [original post](https://leetcode.com/problems/minimum-penalty-for-a-shop/solutions/7439548/)_

```java
import java.util.*;

public class Solution2483_MinimumPenaltyForAShop_Approach3 {
    public int bestClosingTime(String s) {
        int n = s.length(), best = Integer.MAX_VALUE, ans = 0;
        for (int j = 0; j <= n; j++) {
            int pen = 0;
            for (int i = 0; i < j; i++) if (s.charAt(i) == 'N') pen++;
            for (int i = j; i < n; i++) if (s.charAt(i) == 'Y') pen++;
            if (pen < best) { best = pen; ans = j; }
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2483_MinimumPenaltyForAShop_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_2483_minimum_penalty_for_a_shop/java/Solution2483_MinimumPenaltyForAShop_Approach1Test.java)
- [`Solution2483_MinimumPenaltyForAShop_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_2483_minimum_penalty_for_a_shop/java/Solution2483_MinimumPenaltyForAShop_Approach2Test.java)
- [`Solution2483_MinimumPenaltyForAShop_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_2483_minimum_penalty_for_a_shop/java/Solution2483_MinimumPenaltyForAShop_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
