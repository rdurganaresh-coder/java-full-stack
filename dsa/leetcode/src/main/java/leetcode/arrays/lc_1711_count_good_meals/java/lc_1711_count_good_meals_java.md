<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1711 — Count Good Meals

### *Arrays, Hashing & Greedy · Array, Hash Table*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1711** | 🟡 Medium | Array, Hash Table | [`Solution1711_CountGoodMeals_Approach1.java`](./Solution1711_CountGoodMeals_Approach1.java) · [`Solution1711_CountGoodMeals_Approach2.java`](./Solution1711_CountGoodMeals_Approach2.java) · [`Solution1711_CountGoodMeals_Approach3.java`](./Solution1711_CountGoodMeals_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-good-meals/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A **good meal** is a meal that contains **exactly two different food items** with a sum of deliciousness equal to a power of two.

You can pick **any** two different foods to make a good meal.

Given an array of integers `deliciousness` where `deliciousness[i]` is the deliciousness of the `i^​​​​​​th​​​​`​​​​ item of food, return _the number of different**good meals** you can make from this list modulo_ `10^9 + 7`.

Note that items with different indices are considered different even if they have the same deliciousness value.

**Example 1:**
    
    
    **Input:** deliciousness = [1,3,5,7,9]
    **Output:** 4
    **Explanation:** The good meals are (1,3), (1,7), (3,5) and, (7,9).
    Their respective sums are 4, 8, 8, and 16, all of which are powers of 2.
    

**Example 2:**
    
    
    **Input:** deliciousness = [1,1,1,3,3,3,7]
    **Output:** 15
    **Explanation:** The good meals are (1,1) with 3 ways, (1,3) with 9 ways, and (1,7) with 3 ways.

**Constraints:**

  * `1 <= deliciousness.length <= 10^5`
  * `0 <= deliciousness[i] <= 2^20`

---

## ☕ Java Solutions

### 💡 Approach 1: simple java solution — [`Solution1711_CountGoodMeals_Approach1.java`](./Solution1711_CountGoodMeals_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(n*21)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: o(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-good-meals/solutions/7554527/)_

```java
import java.util.*;

public class Solution1711_CountGoodMeals_Approach1 {
    int mod = 1000000007;
    public int countPairs(int[] deliciousness) {
        HashMap<Integer,Integer> map = new HashMap<>();
        long ans = 0;
        for(int el : deliciousness){
            int power = 1;
            for(int i = 0; i<=21; i++){
                int y = power - el;
                if(map.containsKey(y)){
                    ans += (map.get(y)) % mod;
                }
                power <<= 1;
            }
            map.put(el,map.getOrDefault(el,0)+1);
        }
        return (int)(ans%mod);
    }
}
```

### 💡 Approach 2: count-good-meals — [`Solution1711_CountGoodMeals_Approach2.java`](./Solution1711_CountGoodMeals_Approach2.java)

```java
import java.util.*;

public class Solution1711_CountGoodMeals_Approach2 {
    public int countPairs(int[] deliciousness) {
        // Define the modulo as per the problem statement
        final int MOD = 1_000_000_007;
        
        // Use a HashMap to store the frequency of each deliciousness value
        Map<Integer, Integer> map = new HashMap<>();
        int count = 0;
        
        // Iterate over the array
        for (int num : deliciousness) {
            // Check for all powers of 2 up to the maximum possible sum (2^21 > 2 * 10^5)
            for (int power = 1; power <= (1 << 21); power <<= 1) {
                // Calculate the complement value needed to form a power of 2
                int complement = power - num;
                // Add the frequency of the complement to the count if it exists in the map
                count = (count + map.getOrDefault(complement, 0)) % MOD;
            }
            // Update the frequency of the current deliciousness value in the map
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        
        return count;
    }

    public static void main(String[] args) {
        Solution solution = new Solution1711_CountGoodMeals_Approach2();

        // Test case 1
        int[] deliciousness1 = {1, 3, 5, 7, 9};
        System.out.println(solution.countPairs(deliciousness1)); // Output: 4

        // Test case 2
        int[] deliciousness2 = {1, 1, 1, 3, 3, 3, 7};
        System.out.println(solution.countPairs(deliciousness2)); // Output: 15
    }
}
```

### 💡 Approach 3: Checking All Powers of 2 is Unnecessary | Easy O(n) Mathematical HashMap Java Solution — [`Solution1711_CountGoodMeals_Approach3.java`](./Solution1711_CountGoodMeals_Approach3.java)

#### 📝 Explanation

**Intuition**

A common approach is to check every power of `2` for every element. However, this turns out to be unnecessary.

Consider a positive number `n`.

If `n` is not itself a power of `2`, let its next power of `2` be `P`.

The only valid partner `x` such that `x <= n` is:

Suppose we try to form a larger power of `2`, say `2P`.

Then the required partner becomes:

Since `n < P`, we have:

This means the partner is strictly larger than `n`. Hence, that pair will naturally be counted later when we process the larger element.

Therefore, for every positive non power of `2` number, checking only its immediate next power of `2` is sufficient.

**The only exception is `0`!**

For example:

Unlike every other positive number, `0` can form a valid pair with every power of `2`. Hence, the previous argument no longer holds.

Moreover, our helper method returns:

since `1` is the smallest power of `2` greater than or equal to `0`. This would make us search for a partner `1` while processing `0`, causing pairs such as `(0, 1)` to be counted once when processing `0` and again when processing `1`.

There is another issue. Since `0` is not a power of `2`, the pair `(0, 0)` is invalid because:

However, the generic frequency based logic for powers of `2` would incorrectly count these pairs.

To avoid both problems, we completely skip processing `0`. Every valid pair involving `0` is instead counted exactly once while processing the corresponding power of `2` element.
**Approach**

1. Store the frequency of every value in a hashmap.
2. Count the number of zeros separately.
3. Iterate through every distinct number.
4. Skip `0` because all valid pairs involving `0` will be counted when processing powers of `2`.
5. If the current number is itself a power of `2`:

   * Count all pairs formed by identical values using `freq * (freq - 1) / 2`.
   * Count all pairs formed with `0` using `freq * zeroCount`.
6. Otherwise:

   * Find the immediate next power of `2`.
   * The required partner is `nextPower - currentNumber`.
   * Add `freq(current) * freq(partner)` to the answer.
7. Return the answer modulo `10^9 + 7`.

**Complexity**

* Time complexity: $$O(n)$$
* Space complexity: $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/count-good-meals/solutions/8353204/)_

```java
import java.util.*;

public class Solution1711_CountGoodMeals_Approach3 {
    int MOD = (int) 1e9 + 7;

    public int countPairs(int[] deliciousness) {
        long ans = 0;
        Map<Integer, Integer> map = new HashMap<>();

        for (int d : deliciousness)
            map.merge(d, 1, Integer::sum);

        int zero = map.getOrDefault(0, 0);

        for (Integer key : map.keySet()) {
            if (key == 0)
                continue;

            int freq = map.get(key);
            int ceil = ceilPowerOf2(key);

            if (key == ceil) {
                ans = (ans + (long) freq * (freq - 1) / 2) % MOD;
                ans = (ans + (long) freq * zero) % MOD;
            } else
                ans = (ans + (long) freq * map.getOrDefault(ceil - key, 0)) % MOD;
        }

        return (int) ans;
    }

    public int ceilPowerOf2(int n) {
        if (n <= 1)
            return 1;

        if ((n & (n - 1)) == 0)
            return n;

        return 1 << (32 - Integer.numberOfLeadingZeros(n));
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1711_CountGoodMeals_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1711_count_good_meals/java/Solution1711_CountGoodMeals_Approach1Test.java)
- [`Solution1711_CountGoodMeals_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1711_count_good_meals/java/Solution1711_CountGoodMeals_Approach2Test.java)
- [`Solution1711_CountGoodMeals_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1711_count_good_meals/java/Solution1711_CountGoodMeals_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
