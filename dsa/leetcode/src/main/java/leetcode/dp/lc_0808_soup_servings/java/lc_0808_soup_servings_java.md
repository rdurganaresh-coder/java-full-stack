<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #808 — Soup Servings

### *Dynamic Programming · Math, Dynamic Programming, Probability and Statistics*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#808** | 🟡 Medium | Math, Dynamic Programming, Probability and Statistics | [`Solution0808_SoupServings_Approach1.java`](./Solution0808_SoupServings_Approach1.java) · [`Solution0808_SoupServings_Approach2.java`](./Solution0808_SoupServings_Approach2.java) · [`Solution0808_SoupServings_Approach3.java`](./Solution0808_SoupServings_Approach3.java) | [Open Problem](https://leetcode.com/problems/soup-servings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have two soups, **A** and **B** , each starting with `n` mL. On every turn, one of the following four serving operations is chosen _at random_ , each with probability `0.25` **independent** of all previous turns:

  * pour 100 mL from type A and 0 mL from type B
  * pour 75 mL from type A and 25 mL from type B
  * pour 50 mL from type A and 50 mL from type B
  * pour 25 mL from type A and 75 mL from type B



**Note:**

  * There is no operation that pours 0 mL from A and 100 mL from B.
  * The amounts from A and B are poured _simultaneously_ during the turn.
  * If an operation asks you to pour **more than** you have left of a soup, pour all that remains of that soup.



The process stops immediately after any turn in which _one of the soups_ is used up.

Return the probability that A is used up _before_ B, plus half the probability that both soups are used up in the**same turn**. Answers within `10^-5` of the actual answer will be accepted.

**Example 1:**
    
    
    **Input:** n = 50
    **Output:** 0.62500
    **Explanation:** 
    If we perform either of the first two serving operations, soup A will become empty first.
    If we perform the third operation, A and B will become empty at the same time.
    If we perform the fourth operation, B will become empty first.
    So the total probability of A becoming empty first plus half the probability that A and B become empty at the same time, is 0.25 * (1 + 1 + 0.5 + 0) = 0.625.
    

**Example 2:**
    
    
    **Input:** n = 100
    **Output:** 0.71875
    **Explanation:** 
    If we perform the first serving operation, soup A will become empty first.
    If we perform the second serving operations, A will become empty on performing operation [1, 2, 3], and both A and B become empty on performing operation 4.
    If we perform the third operation, A will become empty on performing operation [1, 2], and both A and B become empty on performing operation 3.
    If we perform the fourth operation, A will become empty on performing operation 1, and both A and B become empty on performing operation 2.
    So the total probability of A becoming empty first plus half the probability that A and B become empty at the same time, is 0.71875.
    

**Constraints:**

  * `0 <= n <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0808_SoupServings_Approach1.java`](./Solution0808_SoupServings_Approach1.java)

```java
import java.util.*;

public class Solution0808_SoupServings_Approach1 {
    public double soupServings(int n) {
        int m = (int)Math.ceil(n / 25.0);
        Map<Integer, Map<Integer, Double>> dp = new HashMap<>();
        dp.put(0, new HashMap<>());
        dp.get(0).put(0, 0.5);

        for (int k = 1; k <= m; k++) {
            dp.put(k, new HashMap<>());
            dp.get(0).put(k, 1.0);
            dp.get(k).put(0, 0.0);
            for (int j = 1; j <= k; j++) {
                dp.get(j).put(k, calculateDP(j, k, dp));
                dp.get(k).put(j, calculateDP(k, j, dp));
            }
            if (dp.get(k).get(k) > 1 - 1e-5) {
                return 1;
            }
        }

        return dp.get(m).get(m);
    }

    private double calculateDP(int i, int j, Map<Integer, Map<Integer, Double>> dp) {
        return (dp.get(Math.max(0, i - 4)).get(j)
                + dp.get(Math.max(0, i - 3)).get(j - 1)
                + dp.get(Math.max(0, i - 2)).get(Math.max(0, j - 2))
                + dp.get(i - 1).get(Math.max(0, j - 3))) / 4;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0808_SoupServings_Approach2.java`](./Solution0808_SoupServings_Approach2.java)

```java
import java.util.*;

public class Solution0808_SoupServings_Approach2 {
    public double soupServings(int n) {
        int m = (int)Math.ceil(n / 25.0);
        Map<Integer, Map<Integer, Double>> dp = new HashMap<>();

        for (int k = 1; k <= m; k++) {
            if (calculateDP(k, k, dp) > 1 - 1e-5) {
                return 1.0;
            }
        }
        return calculateDP(m, m, dp);
    }

    private double calculateDP(int i, int j, Map<Integer, Map<Integer, Double>> dp) {
        if (i <= 0 && j <= 0) {
            return 0.5;
        }
        if (i <= 0) {
            return 1.0;
        }
        if (j <= 0) {
            return 0.0;
        }
        if (dp.containsKey(i) && dp.get(i).containsKey(j)) {
            return dp.get(i).get(j);
        }
        double result = (calculateDP(i - 4, j, dp) + calculateDP(i - 3, j - 1, dp) +
                calculateDP(i - 2, j - 2, dp) + calculateDP(i - 1, j - 3, dp)) / 4.0;
        dp.computeIfAbsent(i, k -> new HashMap<>()).put(j, result);
        return result;
    }
}
```

### 💡 Approach 3: 🔥🚀Easiest💡100% Runtime Beat🏆|🧩Optimal Soup Servings Probability🎯|Smart DP + Large-N Shortcut💡 — [`Solution0808_SoupServings_Approach3.java`](./Solution0808_SoupServings_Approach3.java)

#### 📝 Explanation

**🥣 LeetCode 808 – Soup Servings | 100% Runtime | Java**

---

**💡 Intuition**

We have two soups — A and B — each starting with `n` mL.
At every step, one of four serving operations is chosen at random:

1. Pour **100 mL from A**, **0 mL from B**
2. Pour **75 mL from A**, **25 mL from B**
3. Pour **50 mL from A**, **50 mL from B**
4. Pour **25 mL from A**, **75 mL from B**

The process stops when either soup is empty.
We want:
- Probability that **A finishes first**
- Plus **half** the probability that **A and B finish at the same time**

---

**🧠 Key Observations**

1. **Unit Conversion**
   - All serving amounts are multiples of 25 mL.
   - We can scale down the problem by dividing `n` by 25.
     Example: `n = 50` → `m = 2` units of 25 mL each.

2. **Base Cases**
   - **A ≤ 0 and B ≤ 0** → Both empty → return **0.5**
   - **A ≤ 0 and B > 0** → A empty first → return **1.0**
   - **B ≤ 0 and A > 0** → B empty first → return **0.0**

3. **Large n Optimization**
   - For large `n`, the probability approaches 1.0 quickly.
   - We can safely return **1.0** if `n > 5000` without losing accuracy (`error < 1e-5`).

4. **Memoization**
   - We avoid recalculating states `(a, b)` by storing results in a `Double[][] dp`.

---

**🚀 Approach**

1. **Convert n to units** of 25 mL:  m = ceil(n / 25)
2. **Use DFS with memoization** to recursively compute probabilities.
3. For each state `(a, b)`:
- Explore the four possible serving operations.
- Each operation has **equal probability (0.25)**.
- Recursively compute the probability for the next state.
4. Store the result in `dp[a][b]` to reuse later.

---

**📝 Example**

**Input**

`n = 50` → `m = 2`

**Step-by-step**

Possible **first moves**:
1. `(A=0, B=2)` → A empty first → probability **1.0**
2. `(A=-1, B=1)` → A empty first → probability **1.0**
3. `(A=0, B=0)` → Both empty → probability **0.5**
4. `(A=1, B=-1)` → B empty first → probability **0.0**

Final probability:0.25 × (1.0 + 1.0 + 0.5 + 0.0) = 0.625

---

**⏳ Complexity**

- **Time Complexity:**
  \( O(m^2) \) where \( m = \lceil n / 25 \rceil \)
  (Each state `(a,b)` computed once.)

- **Space Complexity:**
  \( O(m^2) \) for memoization table.

---

_Explanation source: [original post](https://leetcode.com/problems/soup-servings/solutions/7056228/)_

```java
import java.util.*;

public class Solution0808_SoupServings_Approach3 {
    private Double[][] cache; // Memoization storage

    public double soupServings(int n) {
        // Large n behaves like probability 1
        if (n > 5000) return 1.0;

        int units = (int) Math.ceil(n / 25.0); // Convert mL → 25 mL units
        cache = new Double[units + 1][units + 1];

        return calcProb(units, units);
    }

    private double calcProb(int soupA, int soupB) {
        // Both soups empty → half probability
        if (soupA <= 0 && soupB <= 0) return 0.5;
        // A empty first
        if (soupA <= 0) return 1.0;
        // B empty first
        if (soupB <= 0) return 0.0;

        // If already computed, return cached result
        if (cache[soupA][soupB] != null) return cache[soupA][soupB];

        // Calculate and store probability
        double prob = 0.25 * (
            calcProb(soupA - 4, soupB) +
            calcProb(soupA - 3, soupB - 1) +
            calcProb(soupA - 2, soupB - 2) +
            calcProb(soupA - 1, soupB - 3)
        );

        cache[soupA][soupB] = prob;
        return prob;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0808_SoupServings_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0808_soup_servings/java/Solution0808_SoupServings_Approach1Test.java)
- [`Solution0808_SoupServings_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0808_soup_servings/java/Solution0808_SoupServings_Approach2Test.java)
- [`Solution0808_SoupServings_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0808_soup_servings/java/Solution0808_SoupServings_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
