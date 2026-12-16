<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #638 — Shopping Offers

### *Dynamic Programming · Array, Dynamic Programming, Backtracking, Bit Manipulation, Memoization, Bitmask, Knapsack Problem, Complete Knapsack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#638** | 🟡 Medium | Array, Dynamic Programming, Backtracking, Bit Manipulation, Memoization, Bitmask, Knapsack Problem, Complete Knapsack | [`Solution0638_ShoppingOffers.java`](./Solution0638_ShoppingOffers.java) | [Open Problem](https://leetcode.com/problems/shopping-offers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

In LeetCode Store, there are `n` items to sell. Each item has a price. However, there are some special offers, and a special offer consists of one or more different kinds of items with a sale price.

You are given an integer array `price` where `price[i]` is the price of the `i^th` item, and an integer array `needs` where `needs[i]` is the number of pieces of the `i^th` item you want to buy.

You are also given an array `special` where `special[i]` is of size `n + 1` where `special[i][j]` is the number of pieces of the `j^th` item in the `i^th` offer and `special[i][n]` (i.e., the last integer in the array) is the price of the `i^th` offer.

Return _the lowest price you have to pay for exactly certain items as given, where you could make optimal use of the special offers_. You are not allowed to buy more items than you want, even if that would lower the overall price. You could use any of the special offers as many times as you want.

**Example 1:**
    
    
    **Input:** price = [2,5], special = [[3,0,5],[1,2,10]], needs = [3,2]
    **Output:** 14
    **Explanation:** There are two kinds of items, A and B. Their prices are $2 and $5 respectively. 
    In special offer 1, you can pay $5 for 3A and 0B
    In special offer 2, you can pay $10 for 1A and 2B. 
    You need to buy 3A and 2B, so you may pay $10 for 1A and 2B (special offer #2), and $4 for 2A.
    

**Example 2:**
    
    
    **Input:** price = [2,3,4], special = [[1,1,0,4],[2,2,1,9]], needs = [1,2,1]
    **Output:** 11
    **Explanation:** The price of A is $2, and $3 for B, $4 for C. 
    You may pay $4 for 1A and 1B, and $9 for 2A ,2B and 1C. 
    You need to buy 1A ,2B and 1C, so you may pay $4 for 1A and 1B (special offer #1), and $3 for 1B, $4 for 1C. 
    You cannot add more items, though only $9 for 2A ,2B and 1C.
    

**Constraints:**

  * `n == price.length == needs.length`
  * `1 <= n <= 6`
  * `0 <= price[i], needs[i] <= 10`
  * `1 <= special.length <= 100`
  * `special[i].length == n + 1`
  * `0 <= special[i][j] <= 50`
  * The input is generated that at least one of `special[i][j]` is non-zero for `0 <= j <= n - 1`.

---

## ☕ Java Solutions

### 💡 Approach 1: Java Solution : knapsack problem — [`Solution0638_ShoppingOffers.java`](./Solution0638_ShoppingOffers.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
I\'ve written this solution primarily to showcase the use of memoization with bitmasking. While there are other recursive solutions that explain the idea well, most of them lack the correct way to memoize the data, leading to unnecessary recomputation.

Since maximum value of n is 6, and each value of needs arraylist can be  maximum 10, i.e. we need atmax 4 bits to represent each of needs item. In total we need atmax 24 bits to represent all of the needs. So, we create an integer(32 bit), and use the last 4 bits store needs[0], next 4 bis to store needs[1] and so on. In this way represent a needs arraylist state in the form of an integer, and this will be used in memoization.

        32 bit integer:
        31 30.......23 22 21 20 19 18 17 16..............7 6 5 4 3 2 1 0
                    |_________| |_________|              |_____| |_____|
                         |           |                      |       |
                       needs[5]   needs[4]               needs[1]  needs[0]

_Explanation source: [original post](https://leetcode.com/problems/shopping-offers/solutions/4606913/)_

```java
import java.util.*;

public class Solution0638_ShoppingOffers {
    public int shoppingOffers(List<Integer> price, List<List<Integer>> special, List<Integer> needs) {
        return solve(price, special, needs, 0);
    }

    public int solve(List<Integer> price, List<List<Integer>> special, List<Integer> needs, int index) {
        if (index >= special.size()) {
            int ans = 0;

            for (int i = 0; i < needs.size(); i++) {
                ans += needs.get(i) * price.get(i);
            }

            return ans;
        }

        if (canBuy(needs, special.get(index))) {
            List<Integer> updatedNeeds = new ArrayList<>();

            for (int i = 0; i < needs.size(); i++) {
                updatedNeeds.add(needs.get(i) - special.get(index).get(i));
            }

            // it is allowing to multiple buy from same offer so not needed (i+1)
            int take = special.get(index).get(special.get(index).size()-1) + solve(price, special, updatedNeeds, index);
            int notTake = solve(price, special, needs, index + 1);

            return Math.min(take,notTake);
        } else {
            return solve(price, special, needs, index + 1);
        }
    }

    public boolean canBuy(List<Integer> needs, List<Integer> offer) {
        for (int i = 0; i < needs.size(); i++) {
            if (needs.get(i) < offer.get(i)) {
                return false;
            }
        }

        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0638_ShoppingOffersTest.java`](../../../../../../test/java/leetcode/dp/lc_0638_shopping_offers/java/Solution0638_ShoppingOffersTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
