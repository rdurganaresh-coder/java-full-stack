<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2561 — Rearranging Fruits

### *Arrays, Hashing & Greedy · Array, Hash Table, Greedy, Sort*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2561** | 🔴 Hard | Array, Hash Table, Greedy, Sort | [`Solution2561_RearrangingFruits_Approach1.java`](./Solution2561_RearrangingFruits_Approach1.java) · [`Solution2561_RearrangingFruits_Approach2.java`](./Solution2561_RearrangingFruits_Approach2.java) · [`Solution2561_RearrangingFruits_Approach3.java`](./Solution2561_RearrangingFruits_Approach3.java) | [Open Problem](https://leetcode.com/problems/rearranging-fruits/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have two fruit baskets containing `n` fruits each. You are given two **0-indexed** integer arrays `basket1` and `basket2` representing the cost of fruit in each basket. You want to make both baskets **equal**. To do so, you can use the following operation as many times as you want:

  * Choose two indices `i` and `j`, and swap the `i^th` fruit of `basket1` with the `j^th` fruit of `basket2`.
  * The cost of the swap is `min(basket1[i], basket2[j])`.



Two baskets are considered equal if sorting them according to the fruit cost makes them exactly the same baskets.

Return _the minimum cost to make both the baskets equal or_`-1` _if impossible._

**Example 1:**
    
    
    **Input:** basket1 = [4,2,2,2], basket2 = [1,4,1,2]
    **Output:** 1
    **Explanation:** Swap index 1 of basket1 with index 0 of basket2, which has cost 1. Now basket1 = [4,1,2,2] and basket2 = [2,4,1,2]. Rearranging both the arrays makes them equal.
    

**Example 2:**
    
    
    **Input:** basket1 = [2,3,4,1], basket2 = [3,2,5,1]
    **Output:** -1
    **Explanation:** It can be shown that it is impossible to make both the baskets equal.
    

**Constraints:**

  * `basket1.length == basket2.length`
  * `1 <= basket1.length <= 10^5`
  * `1 <= basket1[i], basket2[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2561_RearrangingFruits_Approach1.java`](./Solution2561_RearrangingFruits_Approach1.java)

```java
import java.util.*;

public class Solution2561_RearrangingFruits_Approach1 {

    public long minCost(int[] basket1, int[] basket2) {
        TreeMap<Integer, Integer> freq = new TreeMap<>();
        int m = Integer.MAX_VALUE;
        for (int b1 : basket1) {
            freq.put(b1, freq.getOrDefault(b1, 0) + 1);
            m = Math.min(m, b1);
        }
        for (int b2 : basket2) {
            freq.put(b2, freq.getOrDefault(b2, 0) - 1);
            m = Math.min(m, b2);
        }

        List<Integer> merge = new ArrayList<>();
        for (var entry : freq.entrySet()) {
            int count = entry.getValue();
            if (count % 2 != 0) return -1;
            for (int i = 0; i < Math.abs(count) / 2; i++) {
                merge.add(entry.getKey());
            }
        }

        Collections.sort(merge);
        long res = 0;
        for (int i = 0; i < merge.size() / 2; i++) {
            res += Math.min(2 * m, merge.get(i));
        }
        return res;
    }
}
```

### 💡 Approach 2: The Greedy Fruit Swap: A Simple Trick for a Hard Problem [Python/C++/Java] — [`Solution2561_RearrangingFruits_Approach2.java`](./Solution2561_RearrangingFruits_Approach2.java)

#### 📝 Explanation

**The Greedy Fruit Swap: A Simple Trick for a Hard Problem [Python/C++/Java]**

---
**Intuition**

The first step is a quick sanity check: for the baskets to become identical, the combined total for every fruit type must be an even number. If any fruit has an odd total count, it's impossible to split them evenly, so we can stop right there.

Assuming it's possible, our goal is to fix the imbalance. We identify all the "surplus" fruits—the ones a basket has too many of compared to its final, ideal share. These are the fruits that need to be moved.

The core of the problem is finding the cheapest way to swap these surplus fruits. For any cheap fruit `x` that we need to move, we have two plays:
1.  A **direct swap** with a more expensive surplus fruit, which costs `x`.
2.  An **indirect swap** using the absolute cheapest fruit available (`min_val`) as a helper. This costs `2 * min_val`.

The final strategy is greedy: for every fruit we need to move, we simply pick the cheaper of these two options.

---
**Approach**

**Step 1: The Feasibility Check (Are Equal Baskets Possible?)**

Before we calculate any costs, we must be sure the task is possible.
-   Combine all fruits from `basket1` and `basket2` to get a `total_counts` map.
-   For each fruit, if its total count is **odd**, we can never split it evenly between two baskets. It's like trying to split 3 apples between 2 people—someone's getting short-changed.
-   If we find any fruit with an odd count, we immediately know it's **impossible**, so we return `-1`.

**Step 2: Defining the Goal (What Should the Baskets Look Like?)**

If all counts are even, we can proceed. The ideal, final state for each basket is what we'll call the **target**.
-   The target count for any fruit `x` is simply `total_counts[x] / 2`.
-   For example, if we have 6 apples and 4 bananas in total, the target for each basket is to have 3 apples and 2 bananas.

**Step 3: Finding the Surplus (Which Fruits are in the Wrong Place?)**

"Surplus" is just a fancy word for "extra". A fruit is in surplus if a basket has *more* of it than the target amount.
-   Compare `basket1`'s current fruit counts to the target counts. If `basket1` has 5 apples but the target is 3, it has a surplus of 2 apples.
-   Crucially, if `basket1` has a surplus of a fruit, `basket2` must have a deficit of that same fruit and thus a surplus of something else.
-   We create a single list, let's call it `fruits_to_swap`, and put *all* the surplus fruits from *both* baskets into it. This list represents every single fruit that needs to be moved out of its current basket.

**Step 4: The Swap Strategy (How to Move Fruits Cheaply?)**

This is the most important part. We have our list of `fruits_to_swap` and we need to perform swaps to fix the imbalance. To keep the cost minimal, we should always focus on moving the **cheapest** fruits from our `fruits_to_swap` list.

For any cheap fruit `x` we need to move, we have two distinct strategies:

* **Strategy A: The Direct Swap**
    * To move a cheap fruit `x` out of its current basket, we must swap it with an expensive fruit `y` that also needs to be moved (from the other basket).
    * The cost of this operation is `min(x, y)`. Since `x` is the cheaper fruit, the cost is simply `x`.

* **Strategy B: The "Helper" Swap**
    * Is there a sneakier way? Yes. Let's find the absolute cheapest fruit available in the entire problem. We'll call its cost `min_val`. We can use this fruit as a helper.
    * **Move 1:** Swap our fruit `x` with the helper `min_val`. The cost is `min(x, min_val)`. Since `min_val` is the absolute minimum, this cost is just `min_val`.
    * **Move 2:** This leaves an unwanted `min_val` in our basket. We can now swap this `min_val` with the expensive fruit `y` from the other basket. The cost is `min(y, min_val)`, which is again `min_val`.
    * The total cost for this two-step helper strategy is `min_val + min_val = 2 * min_val`.

For every fruit we need to move, we can choose the cheaper of these two strategies. The cost will be `min(cost_of_the_fruit, 2 * min_val)`.

**Step 5: The Final Calculation (Putting it all Together)**

1.  **Sort `fruits_to_swap`**: To execute our greedy strategy, we sort this list to easily access the cheapest fruits.
2.  **Count Swaps**: If our list has `k` fruits, we need to perform `k / 2` swaps. This means we only need to calculate the cost for moving the cheapest `k / 2` fruits.
3.  **Sum the Costs**: Iterate through the first half (the cheapest fruits) of our sorted list. For each fruit `x`, calculate its minimum swap cost using `min(x, 2 * min_val)` and add it to our `total_cost`.
4.  Return `total_cost`.

---
**Example**

Let's use the example: `basket1 = [8, 8, 2, 2]`, `basket2 = [1, 1, 8, 8]`

| Step | Action & Details | Result |
| :--- | :--- | :--- |
| **1. Feasibility** | Combined counts are `{8:4, 2:2, 1:2}`. All are even. ✅ | **Possible** |
| **2. Find Min** | The minimum fruit value in all baskets is `1`. | `min_val = 1` |
| **3. Surplus** | `basket1` has one extra `2`. `basket2` has one extra `1`. | `fruits_to_swap = [1, 2]` |
| **4. Sort** | Sort the surplus list. | `fruits_to_swap = [1, 2]` |
| **5. Cost** | Swaps needed: `2 / 2 = 1`. Consider the first half of the list (just the `1`). Cost is `min(fruit, 2 * min_val)`. | `cost = min(1, 2 * 1) = 1` |

The final minimum cost is **1**.

---
**TC SC**

* **Time Complexity (TC)**: $O(N \log N)$
    * Dominated by sorting the `fruits_to_swap` list, where `$N$` is the number of fruits in a basket.

* **Space Complexity (SC)**: $O(N)$
    * Required for the frequency maps and the `fruits_to_swap` list.

---
**Codes**

---

I hope this explanation made the solution clear! If it did, please consider upvoting this post to help other developers find it. Thank you and happy coding! 🚀

_Explanation source: [original post](https://leetcode.com/problems/rearranging-fruits/solutions/7034081/)_

```java
import java.util.*;

public class Solution2561_RearrangingFruits_Approach2 {
    public long minCost(int[] basket1, int[] basket2) {
        Map<Integer, Integer> totalCounts = new HashMap<>();
        for (int fruit : basket1) totalCounts.put(fruit, totalCounts.getOrDefault(fruit, 0) + 1);
        for (int fruit : basket2) totalCounts.put(fruit, totalCounts.getOrDefault(fruit, 0) + 1);

        long minVal = Long.MAX_VALUE;
        for (Map.Entry<Integer, Integer> entry : totalCounts.entrySet()) {
            if (entry.getValue() % 2 != 0) return -1;
            minVal = Math.min(minVal, entry.getKey());
        }

        List<Long> fruits_to_swap = new ArrayList<>();
        Map<Integer, Integer> count1 = new HashMap<>();
        for (int fruit : basket1) count1.put(fruit, count1.getOrDefault(fruit, 0) + 1);

        for (Map.Entry<Integer, Integer> entry : totalCounts.entrySet()) {
            int fruit = entry.getKey();
            int diff = count1.getOrDefault(fruit, 0) - (entry.getValue() / 2);
            for (int i = 0; i < Math.abs(diff); i++) {
                fruits_to_swap.add((long)fruit);
            }
        }
        
        Collections.sort(fruits_to_swap);

        long totalCost = 0;
        int swapsToMake = fruits_to_swap.size() / 2;
        for (int i = 0; i < swapsToMake; i++) {
            totalCost += Math.min(fruits_to_swap.get(i), 2 * minVal);
        }
        
        return totalCost;
    }
}
```

### 💡 Approach 3: ✅ You don't understand? You'll understand now! ✅ — [`Solution2561_RearrangingFruits_Approach3.java`](./Solution2561_RearrangingFruits_Approach3.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.
**Approach**

**1. The Gist of the Problem**

Okay, imagine you and your friend have two baskets of fruit. 🍎 🍌 🍇 The goal is to make sure you both have the *exact* same amount of each type of fruit. But, you can only swap fruits between the baskets. Each swap costs you something (kinda like a trading card game). The mission? Figure out the *cheapest* way to balance the fruit baskets! If it's impossible to balance them (like, you have an odd number of a particular fruit *total*), then you're out of luck and have to return -1.

**2. Code with Explanations (Line by Line)**

**3. Step-by-Step Example**

Let's say:

*   `basket1 = [1, 2, 3, 4, 5, 1]`
*   `basket2 = [2, 3, 4, 5, 6, 6]`

Here's how the code would execute (simplified):

| Variable            | Step 1 (After Maps) | Step 2 (After 'all' Set) | Step 3 (Inside Main Loop - fruit 1) | Step 4 (Inside Main Loop - fruit 6) | Step 5 (After Sorting) | Step 6 (Cost Calculation) |
| ------------------- | ---------------------- | --------------------------- | ----------------------------------- | ----------------------------------- | ------------------------- | --------------------------- |
| `m1`                | `{1=2, 2=1, ...}`      | `{1=2, 2=1, ...}`           | `{1=2, 2=1, ...}`                   | `{1=2, 2=1, ...}`                   | `{1=2, 2=1, ...}`        | `{1=2, 2=1, ...}`           |
| `m2`                | `{2=1, 3=1, ...}`      | `{2=1, 3=1, ...}`           | `{2=1, 3=1, ...}`                   | `{2=1, 3=1, ...}`                   | `{2=1, 3=1, ...}`        | `{2=1, 3=1, ...}`           |
| `all`               | N/A                   | `{1, 2, 3, 4, 5, 6}`         | `{1, 2, 3, 4, 5, 6}`                 | `{1, 2, 3, 4, 5, 6}`                 | `{1, 2, 3, 4, 5, 6}`       | `{1, 2, 3, 4, 5, 6}`       |
| `min`               | `MAX_INT`             | `MAX_INT`                  | `1`                                 | `1`                                 | `1`                      | `1`                      |
| `l1`                | `[]`                | `[]`                      | `[1]`                                 | `[1]`                                 | `[1]`                       | `[1]`                      |
| `l2`                | `[]`                | `[]`                      | `[]`                                 | `[6]`                                 | `[6]`                        | `[6]`                      |
| Intermediate Calc | N/A                   | N/A                        | d = 2 - 0 = 2, l1.add(1)              | d = 0 - 2 = -2, l2.add(6)              | l1 = [1], l2 = [6]           | N/A                        |
| `res`               | `0`                   | `0`                        | `0`                                 | `0`                                 | `0`                      | `min(min(1,6), 2*1) = 2`  |
| **FINAL RESULT**    |                       |                            |                                     |                                     |                             | **2**                      |

**4. Time and Space Complexity (Simplified)**

*   **Time Complexity:**  O(N log N).  Think of it like sorting a pile of books.  Putting them in order takes a little bit of time for each book, and if you have a *lot* of books, it's going to take longer. The `log N` comes from the sorting (`Collections.sort`).  The other parts of the code (loops, etc.) are O(N), but sorting dominates.
*   **Space Complexity:** O(N). Imagine you have to store those books somewhere. You'll need space for each book. The HashMaps and ArrayLists store information about each fruit, so the space needed grows linearly with the number of *different* types of fruits (not the total number of fruits).

**5. Architecture (Overall Steps)**

1.  **Count the Fruits:** Use HashMaps to count the quantity of each fruit in each basket. 🍎🍌
2.  **Find the Cheapest Fruit:** Identify the fruit with the lowest "cost". 🤑
3.  **Identify the Imbalance:** Determine which fruits need to be moved from which basket to balance things out.  Create two lists: fruits to move from basket 1 to basket 2, and vice versa. 🚚
4.  **Sort the Movement Lists:** Sort the lists to optimize the swapping strategy (expensive fruits with cheap ones). 🗂️
5.  **Calculate the Minimum Cost:** Iterate through the lists, calculating the cost of each swap, and summing them up.  Use the cheapest fruit to make swaps cheaper! 💰
6.  **Return the Total Cost:** Give back the minimum possible cost to balance the baskets. 🎉
---

💡 *Want to go deeper?*
In my LinkedIn, I cover:
• System architecture and low-level concepts
• Principles of security and cryptography
• How to apply algorithms in real-world projects
• Documenting the journey of creating a social network from scratch

♦️ I am writing DETAILED guides on various topics.

🔗 [LinkedIn](https://linkedin.com/in/dima853) | 🔗 [Telegram](https://t.me/dima853_code) |

_Explanation source: [original post](https://leetcode.com/problems/rearranging-fruits/solutions/7035116/)_

```java
import java.util.*;

public class Solution2561_RearrangingFruits_Approach3 {
    public long minCost(int[] b1, int[] b2) {
        // 1. Create two "counters" (Maps) to see how many of each fruit are in each basket. 🍎🍌🍇
        Map<Integer, Integer> m1 = new HashMap<>(), m2 = new HashMap<>();

        // 2. Count the fruits in basket 1 (b1).  "x" is each fruit, and we're keeping track of the count.
        //    If we see a fruit for the first time, it's count is 1.  Otherwise, we add 1 to the existing count.
        for (int x : b1) m1.put(x, m1.getOrDefault(x, 0) + 1);

        // 3. Do the same counting for basket 2 (b2).
        for (int x : b2) m2.put(x, m2.getOrDefault(x, 0) + 1);

        // 4. Create a set "all" that contains ALL the *different* types of fruit in either basket. 🍉🍓🍍
        //    It's like merging your fruit list with your friend's to see ALL the available options.
        Set<Integer> all = new HashSet<>(m1.keySet());
        all.addAll(m2.keySet());

        // 5. Find the *cheapest* fruit (the fruit with the lowest "cost"). We'll use this for sneaky cheap swaps later! 🤑
        int min = Integer.MAX_VALUE;

        // 6. Create two lists to store the fruits we need to *move* from one basket to the other. 🚚
        List<Integer> l1 = new ArrayList<>(), l2 = new ArrayList<>();

        // 7. Check each type of fruit in the combined list "all".
        for (int x : all) {
            // 8. Update the "min" to find the cheapest fruit price. 
            min = Math.min(min, x);

            // 9. Calculate the difference in the number of fruits "x" between the two baskets.
            int d = m1.getOrDefault(x, 0) - m2.getOrDefault(x, 0);

            // 10. If the total number of fruits "x" is *odd*, we can't balance the baskets. Return -1. 🙅‍♀️
            if (d % 2 != 0) return -1;

            // 11. If we have *more* of fruit "x" in basket 1 (d > 0), add it to list "l1".
            if (d > 0) for (int i = 0; i < d/2; i++) l1.add(x);

            // 12. If we have *more* of fruit "x" in basket 2 (d < 0), add it to list "l2".
            else if (d < 0) for (int i = 0; i < -d/2; i++) l2.add(x);
/*


Okay, why `i < d/2` and `i < -d/2`:

These lines tell **how many fruits to move from one basket to another**.

* `d = m1.getOrDefault(x, 0) - m2.getOrDefault(x, 0)`: The difference in the number of fruits `x` between the baskets.

* `i < d/2`: If `d` is positive (the first basket has more fruit `x`), move `d/2` pieces from the first to the second.

* `i < -d/2`: If `d` is negative (the second basket has more fruit `x`), move `-d/2` pieces from the second to the first.

**That's it! 🚀**

*/        
}

        // 13. Sort the lists of fruits we need to move.  "l1" in ascending order, "l2" in descending order. 🗂️
        //     Why? We want to match the *expensive* fruits in one basket with the *cheapest* ones in the other.
        Collections.sort(l1);
        Collections.sort(l2, Collections.reverseOrder());
/*
**Why sort `l1` and `l2` differently?**

To **profitably** change fruits.

* `l1` (to give from basket 1): Sort by **ascending** (from cheap to expensive).
* `l2` (to give from basket 2): Sort by **descending** (from expensive to cheap).

** Why is this so?**

We want to:
1. The most expensive fruit to be given from basket 1 collided with the most expensive fruit to be given from basket 2.
2. Then we compare:
    * The cost of direct exchange of these two fruits.
    * The cost of exchanging through the cheapest fruit ('2 * min`).

**Thus, we ensure that we always choose the most profitable option for each exchange.**

why colections?

`Collections.sort()` is used to sort `ArrayList`. And `Arrays.sort()` is for regular arrays (like `int[]`).
*/

        // 14. Calculate the *minimum cost* to balance the baskets by swapping the fruits. 💰
        long res = 0;
        for (int i = 0; i < l1.size(); i++)
            // 15. For each pair of fruits, find the cheaper option:
            //     - Swapping them directly (min of l1.get(i) and l2.get(i)).
            //     - Swapping them using the *cheapest* fruit as an intermediary (2 * min).
            res += Math.min((long)Math.min(l1.get(i), l2.get(i)), 2L * min);

/*
why 2L * min?
Imagine you have two coins that need to be exchanged: 5 rubles and 10 rubles.

And there is also a "magic" coin of 2 rubles.

`res += Math.min((long)Math.min(l1.get(i), l2.get(i)), 2L * min);` – this is like a choice:

1. **Direct exchange:** Exchange coins of 5 and 10 rubles. Cost = the smallest coin (5 rubles). `Math.min(l1.get(i), l2.get(i))`
2. **Through the "magic":** Exchange 5 rubles for the magic one (2 rubles), then the magic one for 10 rubles. Cost = 2 + 2 = 4 rubles. `2L * min`

This line decides:

*What is cheaper: to exchange coins directly, or through "magic"?* And adds this cost to the total.
*/

        // 16. Return the total minimum cost. 🎉
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2561_RearrangingFruits_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2561_rearranging_fruits/java/Solution2561_RearrangingFruits_Approach1Test.java)
- [`Solution2561_RearrangingFruits_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2561_rearranging_fruits/java/Solution2561_RearrangingFruits_Approach2Test.java)
- [`Solution2561_RearrangingFruits_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2561_rearranging_fruits/java/Solution2561_RearrangingFruits_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
