<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3387 — Maximize Amount After Two Days of Conversions

### *Strings · Array, String, Depth-First Search, Breadth-First Search, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3387** | 🟡 Medium | Array, String, Depth-First Search, Breadth-First Search, Graph Theory | [`Solution3387_MaximizeAmountAfterTwoDaysOfConversions.java`](./Solution3387_MaximizeAmountAfterTwoDaysOfConversions.java) | [Open Problem](https://leetcode.com/problems/maximize-amount-after-two-days-of-conversions/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `initialCurrency`, and you start with `1.0` of `initialCurrency`.

You are also given four arrays with currency pairs (strings) and rates (real numbers):

  * `pairs1[i] = [startCurrency_i, targetCurrency_i]` denotes that you can convert from `startCurrency_i` to `targetCurrency_i` at a rate of `rates1[i]` on **day 1**.
  * `pairs2[i] = [startCurrency_i, targetCurrency_i]` denotes that you can convert from `startCurrency_i` to `targetCurrency_i` at a rate of `rates2[i]` on **day 2**.
  * Also, each `targetCurrency` can be converted back to its corresponding `startCurrency` at a rate of `1 / rate`.



You can perform **any** number of conversions, **including zero** , using `rates1` on day 1, **followed** by any number of additional conversions, **including zero** , using `rates2` on day 2.

Return the **maximum** amount of `initialCurrency` you can have after performing any number of conversions on both days **in order**.

**Note:** Conversion rates are valid, and there will be no contradictions in the rates for either day. The rates for the days are independent of each other.

**Example 1:**

**Input:** initialCurrency = "EUR", pairs1 = [["EUR","USD"],["USD","JPY"]], rates1 = [2.0,3.0], pairs2 = [["JPY","USD"],["USD","CHF"],["CHF","EUR"]], rates2 = [4.0,5.0,6.0]

**Output:** 720.00000

**Explanation:**

To get the maximum amount of **EUR** , starting with 1.0 **EUR** :

  * On Day 1: 
    * Convert **EUR** to **USD** to get 2.0 **USD**.
    * Convert **USD** to **JPY** to get 6.0 **JPY**.
  * On Day 2: 
    * Convert **JPY** to **USD** to get 24.0 **USD**.
    * Convert **USD** to **CHF** to get 120.0 **CHF**.
    * Finally, convert **CHF** to **EUR** to get 720.0 **EUR**.



**Example 2:**

**Input:** initialCurrency = "NGN", pairs1 = [["NGN","EUR"]], rates1 = [9.0], pairs2 = [["NGN","EUR"]], rates2 = [6.0]

**Output:** 1.50000

**Explanation:**

Converting **NGN** to **EUR** on day 1 and **EUR** to **NGN** using the inverse rate on day 2 gives the maximum amount.

**Example 3:**

**Input:** initialCurrency = "USD", pairs1 = [["USD","EUR"]], rates1 = [1.0], pairs2 = [["EUR","JPY"]], rates2 = [10.0]

**Output:** 1.00000

**Explanation:**

In this example, there is no need to make any conversions on either day.

**Constraints:**

  * `1 <= initialCurrency.length <= 3`
  * `initialCurrency` consists only of uppercase English letters.
  * `1 <= n == pairs1.length <= 10`
  * `1 <= m == pairs2.length <= 10`
  * `pairs1[i] == [startCurrency_i, targetCurrency_i]`
  * `pairs2[i] == [startCurrency_i, targetCurrency_i]`
  * `1 <= startCurrency_i.length, targetCurrency_i.length <= 3`
  * `startCurrency_i` and `targetCurrency_i` consist only of uppercase English letters.
  * `rates1.length == n`
  * `rates2.length == m`
  * `1.0 <= rates1[i], rates2[i] <= 10.0`
  * The input is generated such that there are no contradictions or cycles in the conversion graphs for either day.
  * The input is generated such that the output is **at most** `5 * 10^10`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3387_MaximizeAmountAfterTwoDaysOfConversions.java`](./Solution3387_MaximizeAmountAfterTwoDaysOfConversions.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Model currencies as a `graph` where each currency is a `node`, and exchange rates are edges between `nodes`.Use **BFS** to explore the maximum amount of each currency by traversing the `graph`, adjusting the values with each exchange rate.Perform the process twice : once for **Day 1** and then use the `results` from **Day 1** to explore **Day 2** exchanges.

**Approach**

`Step 1` **Build the Graph** :
- Create an `adjacency list` where each currency has `edges` representing possible conversions with `rates`.

`Step 2` **Day 1 BFS :**
- Start from initial currency and explore reachable currencies using `BFS`, storing the maximum possible amount for each **currency**.

`Step 3` **Day 2 BFS :**
- Using **Day 1** results, perform `BFS` again to calculate the
`maximum amounts` after **Day 2** exchanges.

`Step 4` **Return Result :**
- Output **maximum value** of the `initial currency` after two days.

**Complexity**

- Time complexity : $$O(V + E)$$
- Space complexity : $$O(V + E)$$

_Explanation source: [original post](https://leetcode.com/problems/maximize-amount-after-two-days-of-conversions/solutions/6147854/)_

```java
import java.util.*;

public class Solution3387_MaximizeAmountAfterTwoDaysOfConversions {
    public double maxAmount(String initialCurrency, List<List<String>> pairs1, double[] rates1, List<List<String>> pairs2, double[] rates2) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3387_MaximizeAmountAfterTwoDaysOfConversionsTest.java`](../../../../../../test/java/leetcode/strings/lc_3387_maximize_amount_after_two_days_of_conversions/java/Solution3387_MaximizeAmountAfterTwoDaysOfConversionsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
