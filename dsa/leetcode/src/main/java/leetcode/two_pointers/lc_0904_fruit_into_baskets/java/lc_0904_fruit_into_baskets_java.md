<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #904 — Fruit Into Baskets

### *Sliding Window & Two Pointers · Array, Hash Table, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#904** | 🟡 Medium | Array, Hash Table, Sliding Window | [`Solution0904_FruitIntoBaskets_Approach1.java`](./Solution0904_FruitIntoBaskets_Approach1.java) · [`Solution0904_FruitIntoBaskets_Approach2.java`](./Solution0904_FruitIntoBaskets_Approach2.java) · [`Solution0904_FruitIntoBaskets_Approach3.java`](./Solution0904_FruitIntoBaskets_Approach3.java) | [Open Problem](https://leetcode.com/problems/fruit-into-baskets/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are visiting a farm that has a single row of fruit trees arranged from left to right. The trees are represented by an integer array `fruits` where `fruits[i]` is the **type** of fruit the `i^th` tree produces.

You want to collect as much fruit as possible. However, the owner has some strict rules that you must follow:

  * You only have **two** baskets, and each basket can only hold a **single type** of fruit. There is no limit on the amount of fruit each basket can hold.
  * Starting from any tree of your choice, you must pick **exactly one fruit** from **every** tree (including the start tree) while moving to the right. The picked fruits must fit in one of your baskets.
  * Once you reach a tree with fruit that cannot fit in your baskets, you must stop.



Given the integer array `fruits`, return _the**maximum** number of fruits you can pick_.

**Example 1:**
    
    
    **Input:** fruits = [_1,2,1_]
    **Output:** 3
    **Explanation:** We can pick from all 3 trees.
    

**Example 2:**
    
    
    **Input:** fruits = [0,_1,2,2_]
    **Output:** 3
    **Explanation:** We can pick from trees [1,2,2].
    If we had started at the first tree, we would only pick from trees [0,1].
    

**Example 3:**
    
    
    **Input:** fruits = [1,_2,3,2,2_]
    **Output:** 4
    **Explanation:** We can pick from trees [2,3,2,2].
    If we had started at the first tree, we would only pick from trees [1,2].
    

**Constraints:**

  * `1 <= fruits.length <= 10^5`
  * `0 <= fruits[i] < fruits.length`

---

## ☕ Java Solutions

### 💡 Approach 1: ✅Two Pointer + Sliding Window || Detailed Explanation ||100% Beats || Java || C++ || Python✨ — [`Solution0904_FruitIntoBaskets_Approach1.java`](./Solution0904_FruitIntoBaskets_Approach1.java)

#### 📝 Explanation

**🍇 Problem Description**

- You're walking along a row of fruit trees 🍎🍌🍐... and can pick fruits with only two baskets 🧺🧺.
- Each basket can only carry one type of fruit, but unlimited quantity of that type.

- Starting from any tree, you must pick exactly one fruit per tree, moving only to the right 👉.
- You stop picking when a tree has a fruit type that doesn't fit in your two baskets.

**Your task?**
Return the maximum number of fruits you can collect under these rules.
**💡Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
This problem is a variation of the Longest Subarray with at most Two Distinct Elements problem.
We can use the sliding window technique to keep track of the current window of fruit types we can collect, and update the answer accordingly.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. We initialize two pointers: start and end to define our sliding window.

2. A HashMap stores the count of each fruit type in the current window.

3. Expand the window by moving end ➡️ and adding fruits to the map.

4. If the map has more than 2 fruit types, shrink the window from start until we're back to only two types 🍎🍌.

5. Keep updating the maximum length (maxLen) at each valid window.

**🧮 Complexity**

Time complexity: O(n)
👉 Each fruit is added and removed from the map at most once.

Space complexity: O(1)
👉 The map stores at most 3 keys at any point (though 2 is the limit, temporarily it might hold 3 during adjustment).

**🎉 Example**

👉 Input:

_Explanation source: [original post](https://leetcode.com/problems/fruit-into-baskets/solutions/7041237/)_

```java
import java.util.*;

public class Solution0904_FruitIntoBaskets_Approach1 {
    public int totalFruit(int[] fruits) {
        int start = 0,end = 0;
        int n = fruits.length,maxLen = 0;
        Map<Integer,Integer> map = new HashMap<>();
        while(end<n)
        {
            map.put(fruits[end],map.getOrDefault(fruits[end],0)+1);
            while(map.size()>=3)
            {
                map.put(fruits[start],map.get(fruits[start])-1);
                if(map.get(fruits[start]) == 0) map.remove(fruits[start]);
                start++;
            }
            int currLen = end-start+1;
            maxLen = Math.max(maxLen,currLen);
            end++;
        }
        return maxLen;
    }
}
```

### 💡 Approach 2: 🔥🚀100% Runtime Beat |🧩🚀 Fastest Solution | 💡No Map Needed!  | Optimal Fruit Collector 🍇🍎 — [`Solution0904_FruitIntoBaskets_Approach2.java`](./Solution0904_FruitIntoBaskets_Approach2.java)

#### 📝 Explanation

**🍇🥭 100% Runtime | Sliding Window Without Map 🍃**

**💡 Intuition**

We are allowed to collect fruits from at most **2 different types of trees**.
Instead of using a map to track counts (which adds overhead), we only need to **track the last two types of fruits** we picked and the number of times the most recent fruit was seen at the end.

That way, we can always calculate the length of the current valid window in **O(1)** time as we iterate.

---

**🧠 Approach**

We keep these variables:
- `last`: the last fruit type seen
- `secondLast`: the previous fruit type
- `lastCount`: how many times in a row we've seen the `last` fruit
- `curr`: the length of current valid window
- `max`: the maximum window length found

**🔁 Step-by-step**

1. Loop through the array.
2. If current fruit is same as `last` or `secondLast`, extend window (`curr++`).
3. Else, we have a third fruit → reset window to `lastCount + 1`.
4. Update `last`, `secondLast`, and `lastCount` accordingly.
5. Track the maximum window length in `max`.

---

**🍌 Example**

**Input:** `[1, 2, 3, 2, 2]`

We walk through the array:
- `1` → valid
- `2` → new fruit → window = `[1,2]`
- `3` → third type → reset window to `[2,3]`
- `2` → allowed → extend
- `2` → extend → max = 4

**Result:** 4 (we collect fruits from trees at indices `[2, 3, 4, 5]`)

---

**⏱️ Complexity**

- **Time Complexity:** `O(n)`
  We process each element of the `fruits` array exactly once in a single pass.

- **Space Complexity:** `O(1)`
  We use only a constant number of variables (`last`, `secondLast`, `lastCount`, etc.), regardless of input size.

---

_Explanation source: [original post](https://leetcode.com/problems/fruit-into-baskets/solutions/7041191/)_

```java
import java.util.*;

public class Solution0904_FruitIntoBaskets_Approach2 {
    public int totalFruit(int[] fruits) {
        int n = fruits.length;
        int lastFruit = -1, secondLastFruit = -1;
        int lastCount = 0, currMax = 0, max = 0;

        for (int i = 0; i < n; i++) {
            int fruit = fruits[i];

            if (fruit == lastFruit || fruit == secondLastFruit) {
                currMax++;
            } else {
                currMax = lastCount + 1;
            }

            if (fruit == lastFruit) {
                lastCount++;
            } else {
                lastCount = 1;
                secondLastFruit = lastFruit;
                lastFruit = fruit;
            }

            max = Math.max(max, currMax);
        }

        return max;
    }
}
```

### 💡 Approach 3: 🔥SIMPLE 💯 % 🎯✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART — [`Solution0904_FruitIntoBaskets_Approach3.java`](./Solution0904_FruitIntoBaskets_Approach3.java)

#### 📝 Explanation

--------

__________

**🧠 Intuition**

The first intuition is to recognize this as a **longest subarray with at most 2 distinct elements** problem. This directly translates to a classic **sliding window** approach, where we keep expanding the window until it violates the constraint (more than two fruit types), and then shrink it from the left until it's valid again.

---

**🧩 Approach**

* Use a **sliding window** with two pointers: `windowStart` and `windowEnd`.
* Maintain a **map (dictionary)** to count the frequency of each fruit type in the current window.
* When the map size exceeds 2, **shrink the window** from the start (`windowStart`) until the map becomes valid (only 2 types).
* Track the **maximum window length** during this process.

---

**⏱️ Complexity**

* **Time complexity**: $O(n)$

  * Each fruit is added and removed from the map at most once.
  * Hence, the entire array is traversed once.
* **Space complexity**: $O(1)$

  * Since there are at most 2 types of fruits in the map, the space used is constant.

---

**✅ Code**

----
----

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/fruit-into-baskets/solutions/7042619/)_

```java
import java.util.*;

import java.util.HashMap;

public class Solution0904_FruitIntoBaskets_Approach3 {
    public int totalFruit(int[] fruits) {
        int n = fruits.length;
        HashMap<Integer, Integer> fruitCounts = new HashMap<>();
        int windowStart = 0, maxLength = 0;

        for (int windowEnd = 0; windowEnd < n; windowEnd++) {
            fruitCounts.put(fruits[windowEnd], fruitCounts.getOrDefault(fruits[windowEnd], 0) + 1);

            while (fruitCounts.size() > 2) {
                fruitCounts.put(fruits[windowStart], fruitCounts.get(fruits[windowStart]) - 1);
                if (fruitCounts.get(fruits[windowStart]) == 0) {
                    fruitCounts.remove(fruits[windowStart]);
                }
                windowStart++;
            }

            maxLength = Math.max(maxLength, windowEnd - windowStart + 1);
        }

        return maxLength;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0904_FruitIntoBaskets_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0904_fruit_into_baskets/java/Solution0904_FruitIntoBaskets_Approach1Test.java)
- [`Solution0904_FruitIntoBaskets_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0904_fruit_into_baskets/java/Solution0904_FruitIntoBaskets_Approach2Test.java)
- [`Solution0904_FruitIntoBaskets_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0904_fruit_into_baskets/java/Solution0904_FruitIntoBaskets_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
