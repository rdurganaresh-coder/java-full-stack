<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2144 — Minimum Cost of Buying Candies With Discount

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2144** | 🟢 Easy | Array, Greedy, Sorting | [`Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach1.java`](./Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach1.java) · [`Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach2.java`](./Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach2.java) · [`Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach3.java`](./Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-cost-of-buying-candies-with-discount/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A shop is selling candies at a discount. For **every two** candies sold, the shop gives a **third** candy for **free**.

The customer can choose **any** candy to take away for free as long as the cost of the chosen candy is less than or equal to the **minimum** cost of the two candies bought.

  * For example, if there are `4` candies with costs `1`, `2`, `3`, and `4`, and the customer buys candies with costs `2` and `3`, they can take the candy with cost `1` for free, but not the candy with cost `4`.



Given a **0-indexed** integer array `cost`, where `cost[i]` denotes the cost of the `i^th` candy, return _the**minimum cost** of buying **all** the candies_.

**Example 1:**
    
    
    **Input:** cost = [1,2,3]
    **Output:** 5
    **Explanation:** We buy the candies with costs 2 and 3, and take the candy with cost 1 for free.
    The total cost of buying all candies is 2 + 3 = 5. This is the **only** way we can buy the candies.
    Note that we cannot buy candies with costs 1 and 3, and then take the candy with cost 2 for free.
    The cost of the free candy has to be less than or equal to the minimum cost of the purchased candies.
    

**Example 2:**
    
    
    **Input:** cost = [6,5,7,9,2,2]
    **Output:** 23
    **Explanation:** The way in which we can get the minimum cost is described below:
    - Buy candies with costs 9 and 7
    - Take the candy with cost 6 for free
    - We buy candies with costs 5 and 2
    - Take the last remaining candy with cost 2 for free
    Hence, the minimum cost to buy all candies is 9 + 7 + 5 + 2 = 23.
    

**Example 3:**
    
    
    **Input:** cost = [5,5]
    **Output:** 10
    **Explanation:** Since there are only 2 candies, we buy both of them. There is not a third candy we can take for free.
    Hence, the minimum cost to buy all candies is 5 + 5 = 10.
    

**Constraints:**

  * `1 <= cost.length <= 100`
  * `1 <= cost[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach1.java`](./Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach1.java)

```java
import java.util.*;

public class Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach1 {

    public int minimumCost(int[] cost) {
        Arrays.sort(cost);
        int res = 0;
        int n = cost.length;
        for (int i = n - 1; i >= 0; --i) {
            if ((n - 1 - i) % 3 != 2) {
                res += cost[i];
            }
        }
        return res;
    }
}
```

### 💡 Approach 2: greedy + sorting | video solution available — [`Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach2.java`](./Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach2.java)

#### 📝 Explanation

**Intuition**

steps:
1. suppose we have 3 candies then we cannot get the largest and second largest candy for free but when we buy largest and 2nd largest candy then we can get the 3rd largest candy for free
2. so we sort the array
3. divide the array into triplets from last
4. then buy the largest, 2nd largest candy from the triplet and get the 3rd largest for free.

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-of-buying-candies-with-discount/solutions/8305265/)_

```java
import java.util.*;

public class Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach2 {
    public int minimumCost(int[] cost) {
        Arrays.sort(cost);
        int total = 0;

        for (int i = cost.length - 1; i >= 0; i -= 3) {
            total += cost[i];
            if (i - 1 >= 0)
                total += cost[i - 1];
        }

        return total;
    }
}
```

### 💡 Approach 3: 🔥Counting Sort | O(nlogn) -> O(n) — [`Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach3.java`](./Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach3.java)

#### 📝 Explanation

**Approach 1: Greedy + Sorting**

🔥 [Jump to Optimized Approach](#approach-2-counting-sort)

1. Sort descending so the most expensive items come first.
2. In every group of 3, the 3rd (cheapest) is free — so greedily skip every index where (i+2) to maximize savings.
3. Step through with i += 3, paying for index i and i+1, skipping i+2.

**Complexity**

- Time: $O(n log n)$ - sorting dominates
- Space: $O(1)$ - no extra space

---

**Approach 2: Counting Sort**

1. Since `cost[i] <= 100`, use a frequency array of size `101`.
2. We iterate backward from index `100` down to `1`. This ensures we are always looking at the most expensive candies currently available. The `while` loop processes all items that share that same price.
3. We track our position using the `count` variable:
    - `count = 0`: We buy the item. `total` increases, `count` becomes 1.
    - `count = 1`: We buy the item. `total` increases, `count` becomes 2.
    - `count = 2`: This is our 3rd item! Since it's the 3rd most expensive item remaining, it is guaranteed to be less than or equal to the two we just paid for. We skip adding it to `total` and reset `count` back to 0.

**Complexity**

- Time: $O(n + w)$ where w = 100 -> effectively $O(n)$
- Space: $O(W)$ = $O(1)$ - fixed-size array
---

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-of-buying-candies-with-discount/solutions/8305682/)_

```java
import java.util.*;

public class Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach3 {
    public int minimumcost(int[] cost) {
        Arrays.sort(cost);
        int total = 0;
        int len = cost.length;
        
        for (int i = 0; i < len; i += 3) {
            total += cost[len - 1 - i];
            if (i + 1 < len) {
                total += cost[len - 1 - (i + 1)];
            }
        }
        return total;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2144_minimum_cost_of_buying_candies_with_discount/java/Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach1Test.java)
- [`Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2144_minimum_cost_of_buying_candies_with_discount/java/Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach2Test.java)
- [`Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2144_minimum_cost_of_buying_candies_with_discount/java/Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
