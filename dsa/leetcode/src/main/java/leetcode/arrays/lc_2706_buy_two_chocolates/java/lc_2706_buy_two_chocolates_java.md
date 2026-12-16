<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2706 — Buy Two Chocolates

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2706** | 🟢 Easy | Array, Greedy, Sorting | [`Solution2706_BuyTwoChocolates_Approach1.java`](./Solution2706_BuyTwoChocolates_Approach1.java) · [`Solution2706_BuyTwoChocolates_Approach2.java`](./Solution2706_BuyTwoChocolates_Approach2.java) · [`Solution2706_BuyTwoChocolates_Approach3.java`](./Solution2706_BuyTwoChocolates_Approach3.java) | [Open Problem](https://leetcode.com/problems/buy-two-chocolates/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `prices` representing the prices of various chocolates in a store. You are also given a single integer `money`, which represents your initial amount of money.

You must buy **exactly** two chocolates in such a way that you still have some **non-negative** leftover money. You would like to minimize the sum of the prices of the two chocolates you buy.

Return _the amount of money you will have leftover after buying the two chocolates_. If there is no way for you to buy two chocolates without ending up in debt, return `money`. Note that the leftover must be non-negative.

**Example 1:**
    
    
    **Input:** prices = [1,2,2], money = 3
    **Output:** 0
    **Explanation:** Purchase the chocolates priced at 1 and 2 units respectively. You will have 3 - 3 = 0 units of money afterwards. Thus, we return 0.
    

**Example 2:**
    
    
    **Input:** prices = [3,2,3], money = 3
    **Output:** 3
    **Explanation:** You cannot buy 2 chocolates without going in debt, so we return 3.
    

**Constraints:**

  * `2 <= prices.length <= 50`
  * `1 <= prices[i] <= 100`
  * `1 <= money <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2706_BuyTwoChocolates_Approach1.java`](./Solution2706_BuyTwoChocolates_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Find the two minimum costs

---

**Solution Video**

\u25A0 Timeline of the video

`0:03` Explain key points
`2:40` coding
`4:49` Time Complexity and Space Complexity
`5:02` Step by step algorithm of my solution code

**\u2B50\uFE0F\u2B50\uFE0F Don\'t forget to subscribe to my channel! \u2B50\uFE0F\u2B50\uFE0F**

My first goal is 10,000 (It\'s far from done \uD83D\uDE05)
Thank you for your support!

---

**Approach**

**How we think about a solution**

We know that we need to find the two minimum cost in the input array.

Basically, we iterate through all numbers one by one. If current cost is lower than current minimum cost,

---

\u2B50\uFE0F Points

the current cost will be the minimum cost.
the current minimum cost will be the second minimum cost.

---

If not that case, there is possiblity that current cost may be the second minimum cost, so compare

---

\u2B50\uFE0F Points

Let\'s say

first_min_cost = 3
second_min_cost = 5
current_cost = 4

In this case, `current_cost` will not be `first_min_cost` but will be `second_min_cost`.

In the end,

first_min_cost = 3
second_min_cost = 4

---

We repeat this process one by one. After that we will get two minimum costs, then simply

if `leftover` is greater than or equal to 0

If not,

Easy!\uD83D\uDE04
Let\'s see a real algorithm!

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by step algorithm**

**Step 1: Initialization**

Initialize two variables `first_min_cost` and `second_min_cost` to positive infinity. These variables will be used to keep track of the two smallest prices encountered during the iteration.

**Step 2: Iterate Through Prices**

Iterate through the list of prices.

**Step 3: Update Minimum Costs**

Check if the current price (`p`) is smaller than the current smallest (`first_min_cost`). If yes, update both `first_min_cost` and `second_min_cost`. If not, update only `second_min_cost` if the current price is smaller than the current second smallest.

**Step 4: Calculate Leftover Money**

Calculate the amount of money left after buying chocolates with the two smallest prices.

**Step 5: Return Result**

Return the calculated leftover money if it is non-negative; otherwise, return the original amount of money.

---

**Bonus**

Here are other ways to retrieve the smallest and second smallest numbers from an array in Python

**min + remove**

**sorted**

**heapq**

Please leave your comments if you have another idea!

---

Thank you for reading my post.

\u25A0 Twitter
https://twitter.com/CodingNinjaAZ

**My next daily coding challenge post and video.**

post
https://leetcode.com/problems/widest-vertical-area-between-two-points-containing-no-points/solutions/4432934/video-give-me-5-minutes-how-we-think-about-a-solution-bonus-code-in-python/

video

\u25A0 Timeline of the video

`0:06` Explain key points
`3:16` Coding
`4:38` Time Complexity and Space Complexity
`4:57` Step by step algorithm of my solution code
`5:08` Bonus coding in Python
`6:19` Time Complexity and Space Complexity for Bonus

**My previous daily coding challenge post and video.**

post
https://leetcode.com/problems/image-smoother/solutions/4423391/video-give-me-10-minutes-how-we-think-about-a-solution/

video

\u25A0 Timeline of the video

`0:03` Explain how we solve Image Smoother
`1:13` Check Top side
`2:18` Check Bottom side
`4:11` Check left and right side
`3:32` Talk about the first biggest and the second biggest
`6:26` coding
`9:24` Time Complexity and Space Complexity
`9:45` Step by step algorithm of my solution code

_Explanation source: [original post](https://leetcode.com/problems/buy-two-chocolates/solutions/4427319/)_

```java
import java.util.*;

public class Solution2706_BuyTwoChocolates_Approach1 {
    public int buyChoco(int[] prices, int money) {
        // Assume Minimum Cost to be Infinity
        int minCost = Integer.MAX_VALUE;

        // Number of Chocolates
        int n = prices.length;

        // Check Every Pair of Chocolates
        for (int firstChoco = 0; firstChoco < n; firstChoco++) {
            for (int secondChoco = firstChoco + 1; secondChoco < n; secondChoco++) {
                // Sum of Prices of the Two Chocolates
                int cost = prices[firstChoco] + prices[secondChoco];

                // If the Sum of Prices is Less than the Minimum Cost
                if (cost < minCost) {
                    // Update the Minimum Cost
                    minCost = cost;
                }
            }
        }

        // We can buy chocolates only if we have enough money
        if (minCost <= money) {
            // Return the Amount of Money Left
            return money - minCost;
        } else {
            // We cannot buy chocolates. Return the initial amount of money
            return money;
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2706_BuyTwoChocolates_Approach2.java`](./Solution2706_BuyTwoChocolates_Approach2.java)

```java
import java.util.*;

public class Solution2706_BuyTwoChocolates_Approach2 {
    public int buyChoco(int[] prices, int money) {
        // Sort the Array in Increasing Order
        Arrays.sort(prices);

        // Minimum Cost
        int minCost = prices[0] + prices[1];

        // We can buy chocolates only if we have enough money
        if (minCost <= money) {
            // Return the Amount of Money Left
            return money - minCost;
        } else {
            // We cannot buy chocolates. Return the initial amount of money
            return money;
        }
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2706_BuyTwoChocolates_Approach3.java`](./Solution2706_BuyTwoChocolates_Approach3.java)

```java
import java.util.*;

public class Solution2706_BuyTwoChocolates_Approach3 {
    public int buyChoco(int[] prices, int money) {
        Arrays.sort(prices);
        int minCost = prices[0] + prices[1];

        if (minCost <= money) {
            return money - minCost;
        }
        return money;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2706_BuyTwoChocolates_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2706_buy_two_chocolates/java/Solution2706_BuyTwoChocolates_Approach1Test.java)
- [`Solution2706_BuyTwoChocolates_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2706_buy_two_chocolates/java/Solution2706_BuyTwoChocolates_Approach2Test.java)
- [`Solution2706_BuyTwoChocolates_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2706_buy_two_chocolates/java/Solution2706_BuyTwoChocolates_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
