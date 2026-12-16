<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2110 — Number of Smooth Descent Periods of a Stock

### *Dynamic Programming · Array, Math, Two Pointers, Dynamic Programming, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2110** | 🟡 Medium | Array, Math, Two Pointers, Dynamic Programming, Sliding Window | [`Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach1.java`](./Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach1.java) · [`Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach2.java`](./Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach2.java) · [`Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach3.java`](./Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-smooth-descent-periods-of-a-stock/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `prices` representing the daily price history of a stock, where `prices[i]` is the stock price on the `i^th` day.

A **smooth descent period** of a stock consists of **one or more contiguous** days such that the price on each day is **lower** than the price on the **preceding day** by **exactly** `1`. The first day of the period is exempted from this rule.

Return _the number of**smooth descent periods**_.

**Example 1:**
    
    
    **Input:** prices = [3,2,1,4]
    **Output:** 7
    **Explanation:** There are 7 smooth descent periods:
    [3], [2], [1], [4], [3,2], [2,1], and [3,2,1]
    Note that a period with one day is a smooth descent period by the definition.
    

**Example 2:**
    
    
    **Input:** prices = [8,6,7,7]
    **Output:** 4
    **Explanation:** There are 4 smooth descent periods: [8], [6], [7], and [7]
    Note that [8,6] is not a smooth descent period as 8 - 6 ≠ 1.
    

**Example 3:**
    
    
    **Input:** prices = [1]
    **Output:** 1
    **Explanation:** There is 1 smooth descent period: [1]
    

**Constraints:**

  * `1 <= prices.length <= 10^5`
  * `1 <= prices[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach1.java`](./Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach1.java)

```java
import java.util.*;

public class Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach1 {

    public long getDescentPeriods(int[] prices) {
        int n = prices.length;
        long res = 1; // total number of smooth descending periods, initial value is dp[0]
        int prev = 1; // total number of smooth descending periods ending with the previous element, initial value is dp[0]
        // traverse the array starting from 1, and update prev and the total res according to the recurrence relation
        for (int i = 1; i < n; ++i) {
            if (prices[i] == prices[i - 1] - 1) {
                ++prev;
            } else {
                prev = 1;
            }
            res += prev;
        }
        return res;
    }
}
```

### 💡 Approach 2: B K's Solution (100% Beats🚀|| O(n) Solution🎯|| Easy to understand☠️) — [`Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach2.java`](./Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
**O(n)**

- Space complexity:
**O(1)**
**Check with Next Element**

**Check with Previous Element**

_Explanation source: [original post](https://leetcode.com/problems/number-of-smooth-descent-periods-of-a-stock/solutions/7414545/)_

```java
import java.util.*;

public class Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach2 {
    public long getDescentPeriods(int[] prices) {
        long ans = 1, count = 1;
        for(int i = 0; i < prices.length - 1; i++) {
            if(prices[i] == prices[i + 1] + 1) count++;
            else count = 1;
            ans += count;
        }
        return ans;
    }
}
```

### 💡 Approach 3: 💤 You don't understand? You'll understand NOW! 💤 — [`Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach3.java`](./Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach3.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**<span style="color:#1E90FF">THE ESSENCE OF THE PROBLEM</span>**

We're given daily stock prices and need to count all the "smooth descent" periods. A period is smooth if each day's price is exactly 1 less than the previous day's price. The first day of any period gets a free pass — it can be anything.

**Key Insight:** Instead of checking every possible subarray (which would be way too slow), we can just scan through the array once. As we go, we keep track of how many consecutive days have been in a smooth descent, and each new day in that sequence adds that many new periods to our count.

---

Think of it like building with blocks: each time you add a new block that fits perfectly (price is exactly 1 less), you can make more combinations with it. If the block doesn't fit, you start a new pile. The number of new combinations you can make equals the current height of your pile.

The trick is realizing that for a smooth descent of length `k`, there are exactly `1 + 2 + 3 + ... + k` possible periods within it. But the real magic is that we don't need to calculate this formula separately — we can just add the current length to our total as we go along.

---

**EXAMPLES OF WORK**

**💠 **Example 1**

**Step-by-step:**
- Day 0 (3): Start with length=1, total=1 (period [3])
- Day 1 (2): 3→2 = -1 ✓, length=2, total=1+2=3 (adds [2] and [3,2])
- Day 2 (1): 2→1 = -1 ✓, length=3, total=3+3=6 (adds [1], [2,1], [3,2,1])
- Day 3 (4): 1→4 = +3 ✗, length=1, total=6+1=7 (adds [4])

**Total periods:** 7 ✓

**💠 **Example 2**

**Step-by-step:**
- Day 0 (8): length=1, total=1 (period [8])
- Day 1 (6): 8→6 = -2 ✗, length=1, total=1+1=2 (adds [6])
- Day 2 (7): 6→7 = +1 ✗, length=1, total=2+1=3 (adds [7])
- Day 3 (7): 7→7 = 0 ✗, length=1, total=3+1=4 (adds [7])

**Total periods:** 4 ✓

**💠 **Example 3**

**Simple case:**
- Only one day: length=1, total=1 (period [1])

**Total periods:** 1 ✓

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:#1E90FF">STEP 1: INITIALIZATION</span>**

**What's happening here:**
- `total = 1`: We begin counting periods with the first day alone. Every array has at least one period (the first day by itself).
- `current_length = 1`: We start our first "smooth descent streak" with just the first day. This tracks how many consecutive days are in the current descending sequence.

**Why start with total=1?** Because even if the array has only one price, that's still one valid period. And in a longer array, we know for sure the first day forms at least one period.

---

**<span style="color:#1E90FF">STEP 2: THE MAIN LOOP</span>**

**What's happening here:**
- `i = 1`: We begin with the second element (index 1) because we need to compare each day with the previous one.
- `prices.length`: We go through all remaining days in the array.

**The loop logic:** For each day, we check if it continues the smooth descent from the previous day. If yes, we extend our current streak. If no, we start a fresh streak.

---

**<span style="color:#1E90FF">STEP 3: CHECKING FOR SMOOTH DESCENT</span>**

**What's happening here:**
- `prices[i] == prices[i - 1] - 1`: This checks if today's price is exactly 1 less than yesterday's price.
  - If true: The smooth descent continues, so we increase `current_length` by 1.
  - If false: The descent is broken, so we reset `current_length` to 1 (starting a new streak with just today).

**The analogy:** Imagine you're stacking blocks where each block must be exactly 1 unit smaller than the one below. If you find a block that fits, you add it to your tower. If not, you start building a new tower with just that block.

---

**<span style="color:#1E90FF">STEP 4: COUNTING NEW PERIODS</span>**

**What's happening here:**
- Every time we process a day, we add `current_length` to our total count.
- Why `current_length`? Because if we have a smooth descent streak of length `k`, then there are exactly `k` periods that end at the current day:
  - The period containing just today (length 1)
  - The period containing today and yesterday (length 2)
  - The period containing today, yesterday, and the day before (length 3)
  - ...
  - The period containing all `k` days of the current streak

**The beauty:** We don't need to calculate `k*(k+1)/2` at the end of each streak. By adding `current_length` at each step, we automatically accumulate `1 + 2 + 3 + ... + k` for each streak of length `k`.

---

**<span style="color:#1E90FF">STEP 5: RETURNING THE RESULT</span>**

**What's happening here:**
- After processing all days, `total` contains the count of all smooth descent periods.
- The return type is `long` because for large arrays (up to 100,000 days), the count could exceed 2.1 billion (the maximum `int` value).

**Why `long` matters:** For an array of 100,000 days that's perfectly descending, the count would be 100,000 * 100,001 / 2 ≈ 5 billion, which needs a 64-bit integer.

---

---

**🌐 Building a self-contained ecosystem from scratch, and also creating new algorithms/ideas.**

**Currently laying the **foundation**

- Writing the social **network core** in **C/Assembly**
  - my own **transcendent bridge at L2-L7 levels**
  - my own **onion router**, **firewall**, **cam_table (virtual)**, **lsm-tree** and etc.
- Writing secure **memset**, **malloc/calloc**, **msgid_cache**.

**...and much more**

**The channel will feature**

- Deep **breakdowns** of topics from **books/articles** etc.
- **Details** of **security/cryptography** implementation
- **Algorithm** explanations (**CLRS** in practice)
- **IEEE/RFC** and standards breakdowns
- Regular progress reports

**🔗 [Telegram (RUS)](https://t.me/dima853_code) | 🔗 [Telegram (ENG)](https://t.me/dima853_eng)**

*Currently also working on my own algorithms: data integrity verification, complex-unpredictable PRG, etc.*

_Explanation source: [original post](https://leetcode.com/problems/number-of-smooth-descent-periods-of-a-stock/solutions/7414901/)_

```java
import java.util.*;

public class Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach3 {
    public long getDescentPeriods(int[] prices) {
        long total = 1;
        int current_length = 1;

        for (int i = 1; i < prices.length; i++) {
            if (prices[i] == prices[i - 1] - 1) {
                current_length++;
            } else {
                current_length = 1;
            }
            total += current_length;
        }

        return total;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2110_number_of_smooth_descent_periods_of_a_stock/java/Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach1Test.java)
- [`Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2110_number_of_smooth_descent_periods_of_a_stock/java/Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach2Test.java)
- [`Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_2110_number_of_smooth_descent_periods_of_a_stock/java/Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
