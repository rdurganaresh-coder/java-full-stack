<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3477 — Fruits Into Baskets II

### *Trees & Tries · Array, Binary Search, Segment Tree, Simulation, Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3477** | 🟢 Easy | Array, Binary Search, Segment Tree, Simulation, Ordered Set | [`Solution3477_FruitsIntoBasketsIi_Approach1.java`](./Solution3477_FruitsIntoBasketsIi_Approach1.java) · [`Solution3477_FruitsIntoBasketsIi_Approach2.java`](./Solution3477_FruitsIntoBasketsIi_Approach2.java) · [`Solution3477_FruitsIntoBasketsIi_Approach3.java`](./Solution3477_FruitsIntoBasketsIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/fruits-into-baskets-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two arrays of integers, `fruits` and `baskets`, each of length `n`, where `fruits[i]` represents the **quantity** of the `i^th` type of fruit, and `baskets[j]` represents the **capacity** of the `j^th` basket.

From left to right, place the fruits according to these rules:

  * Each fruit type must be placed in the **leftmost available basket** with a capacity **greater than or equal** to the quantity of that fruit type.
  * Each basket can hold **only one** type of fruit.
  * If a fruit type **cannot be placed** in any basket, it remains **unplaced**.



Return the number of fruit types that remain unplaced after all possible allocations are made.

**Example 1:**

**Input:** fruits = [4,2,5], baskets = [3,5,4]

**Output:** 1

**Explanation:**

  * `fruits[0] = 4` is placed in `baskets[1] = 5`.
  * `fruits[1] = 2` is placed in `baskets[0] = 3`.
  * `fruits[2] = 5` cannot be placed in `baskets[2] = 4`.



Since one fruit type remains unplaced, we return 1.

**Example 2:**

**Input:** fruits = [3,6,1], baskets = [6,4,7]

**Output:** 0

**Explanation:**

  * `fruits[0] = 3` is placed in `baskets[0] = 6`.
  * `fruits[1] = 6` cannot be placed in `baskets[1] = 4` (insufficient capacity) but can be placed in the next available basket, `baskets[2] = 7`.
  * `fruits[2] = 1` is placed in `baskets[1] = 4`.



Since all fruits are successfully placed, we return 0.

**Constraints:**

  * `n == fruits.length == baskets.length`
  * `1 <= n <= 100`
  * `1 <= fruits[i], baskets[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3477_FruitsIntoBasketsIi_Approach1.java`](./Solution3477_FruitsIntoBasketsIi_Approach1.java)

```java
import java.util.*;

public class Solution3477_FruitsIntoBasketsIi_Approach1 {

    public int numOfUnplacedFruits(int[] fruits, int[] baskets) {
        int count = 0;
        int n = baskets.length;
        for (int fruit : fruits) {
            int unset = 1;
            for (int i = 0; i < n; i++) {
                if (fruit <= baskets[i]) {
                    baskets[i] = 0;
                    unset = 0;
                    break;
                }
            }
            count += unset;
        }
        return count;
    }
}
```

### 💡 Approach 2: First-Fit Greedy Approach | Example Walkthrough | 🔥Beats 100% | C++ | Py | Java — [`Solution3477_FruitsIntoBasketsIi_Approach2.java`](./Solution3477_FruitsIntoBasketsIi_Approach2.java)

#### 📝 Explanation

**💡 Problem Breakdown**

* For each fruit quantity, you must place it into the leftmost basket that has enough capacity.
* Each basket can hold only one fruit type.
* Once a basket is used, it’s no longer available.
* If no suitable basket is found for a fruit, that fruit remains unplaced.

**✅ Strategy**

1. Traverse the `fruits` array from left to right.
2. For each fruit, look from **left to right** in `baskets` to find the **first unused** basket that can fit the fruit.
3. If found, mark the basket as used.
4. If not found, increment the `unplaced` counter.

**🪜Example Walkthrough**

**▶ Step-by-step Walkthrough**

We initialize:

**Fruit 0 : quantity = 4**

* Check basket 0: capacity = 5 → ✅ enough → place fruit → mark used[0] = true
* used = [true, false, false, false]

**Fruit 1: quantity = 2**

* Check basket 0: used
* Check basket 1: capacity = 3 → ✅ → place fruit → used[1] = true
* used = [true, true, false, false]

**Fruit 2: quantity = 7**

* Basket 0: used
* Basket 1: used
* Basket 2: capacity = 4 → ❌ too small
* Basket 3: capacity = 8 → ✅ → place → used[3] = true
* used = [true, true, false, true]

**Fruit 3: quantity = 1**

* Basket 0: used
* Basket 1: used
* Basket 2: capacity = 4 → ✅ → place → used[2] = true
* used = [true, true, true, true]

**Complexity**

- Time complexity: O(n^2)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Important NOTE**

* Instead of using an extra array used[], you directly modify the baskets array (`baskets[j]= -1` if its used)
* A value of -1 indicates that the basket has already been used.
* Hence, the condition inside the loop would look like this:

* This removes the need for O(n) extra space.

**SMALL REQUEST : If you found this post even remotely helpful, be kind enough to smash a upvote. I will be grateful.I will be motivated😊😊**

_Explanation source: [original post](https://leetcode.com/problems/fruits-into-baskets-ii/solutions/7045288/)_

```java
import java.util.*;

public class Solution3477_FruitsIntoBasketsIi_Approach2 {
    public int numOfUnplacedFruits(int[] fruits, int[] baskets) {
        int n = fruits.length;
        boolean[] used = new boolean[n];
        int unplaced = 0;

        for (int i = 0; i < n; i++) {
            boolean placed = false;
            for (int j = 0; j < n; j++) {
                if (!used[j] && baskets[j] >= fruits[i]) {
                    used[j] = true;
                    placed = true;
                    break;
                }
            }
            if (!placed) {
                unplaced++;
            }
        }
        return unplaced;
    }
}
```

### 💡 Approach 3: 💡🏅100% Runtime Beat 🚀 | 🧩🚀 Greedy Basket Fill | 🧠 Beginner-Friendly | Fruits Into Baskets I✅✅✅ — [`Solution3477_FruitsIntoBasketsIi_Approach3.java`](./Solution3477_FruitsIntoBasketsIi_Approach3.java)

#### 📝 Explanation

**🍓 3477. Fruits Into Baskets II**

**🔍 Intuition**

Imagine you’re placing fruits into baskets one by one. Each fruit has a size (quantity), and each basket has a fixed capacity.

The rule is simple:
- Place the fruit in the **first basket (from left to right)** that can hold it.
- Each basket can only be used **once**.
- If no basket can fit the fruit, it remains **unplaced**.

This naturally leads us to a **greedy** approach — always try to place each fruit in the earliest basket that fits.

---

**🧠 Approach**

1. Loop through each fruit in the given order.
2. For every fruit, scan from left to right through all baskets.
3. If you find a basket that hasn't been used and its capacity is **greater than or equal to** the fruit:
   - Place the fruit there.
   - Mark the basket as used (set its capacity to `-1`).
   - Move to the next fruit.
4. Keep a count of how many fruits got placed.
5. Finally, return `total fruits - placed fruits` → this gives the number of **unplaced** fruits.

---

**📦 Example**

**🍇 Example 1**

fruits  = [4, 2, 5]
baskets = [3, 5, 4]

Step 1: fruit 4 → basket 5 ✅
Step 2: fruit 2 → basket 3 ✅
Step 3: fruit 5 → basket 4 ❌ (not enough)

Result: 1 fruit unplaced

fruits  = [3, 6, 1]
baskets = [6, 4, 7]

Step 1: fruit 3 → basket 6 ✅
Step 2: fruit 6 → basket 4 ❌ → basket 7 ✅
Step 3: fruit 1 → basket 4 ✅

Result: 0 fruits unplaced

**⏱️ Complexity**

- **Time Complexity:**
  $$O(n^2)$$
  We use a nested loop: for each of the `n` fruits, we potentially scan up to `n` baskets to find a suitable one. Since `n ≤ 100`, this is acceptable and fast in practice.

- **Space Complexity:**
  $$O(1)$$
  We do not use any extra data structures. We modify the `baskets` array in-place to mark used baskets, so the space usage stays constant regardless of input size.

_Explanation source: [original post](https://leetcode.com/problems/fruits-into-baskets-ii/solutions/7045170/)_

```java
import java.util.*;

public class Solution3477_FruitsIntoBasketsIi_Approach3 {
    public int numOfUnplacedFruits(int[] fruits, int[] baskets) {
        int n = fruits.length,alloted=0;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(fruits[i]<=baskets[j])
                {
                    alloted++;
                    baskets[j] = -1;
                    break;
                }
            }
        }
        return n - alloted;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3477_FruitsIntoBasketsIi_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_3477_fruits_into_baskets_ii/java/Solution3477_FruitsIntoBasketsIi_Approach1Test.java)
- [`Solution3477_FruitsIntoBasketsIi_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_3477_fruits_into_baskets_ii/java/Solution3477_FruitsIntoBasketsIi_Approach2Test.java)
- [`Solution3477_FruitsIntoBasketsIi_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_3477_fruits_into_baskets_ii/java/Solution3477_FruitsIntoBasketsIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
