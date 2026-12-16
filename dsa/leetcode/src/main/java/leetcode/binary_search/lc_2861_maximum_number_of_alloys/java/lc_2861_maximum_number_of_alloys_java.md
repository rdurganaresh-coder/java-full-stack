<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2861 — Maximum Number of Alloys

### *Binary Search · Array, Binary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2861** | 🟡 Medium | Array, Binary Search | [`Solution2861_MaximumNumberOfAlloys_Approach1.java`](./Solution2861_MaximumNumberOfAlloys_Approach1.java) · [`Solution2861_MaximumNumberOfAlloys_Approach2.java`](./Solution2861_MaximumNumberOfAlloys_Approach2.java) | [Open Problem](https://leetcode.com/problems/maximum-number-of-alloys/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are the owner of a company that creates alloys using various types of metals. There are `n` different types of metals available, and you have access to `k` machines that can be used to create alloys. Each machine requires a specific amount of each metal type to create an alloy.

For the `i^th` machine to create an alloy, it needs `composition[i][j]` units of metal of type `j`. Initially, you have `stock[i]` units of metal type `i`, and purchasing one unit of metal type `i` costs `cost[i]` coins.

Given integers `n`, `k`, `budget`, a **1-indexed** 2D array `composition`, and **1-indexed** arrays `stock` and `cost`, your goal is to **maximize** the number of alloys the company can create while staying within the budget of `budget` coins.

**All alloys must be created with the same machine.**

Return _the maximum number of alloys that the company can create_.

**Example 1:**
    
    
    **Input:** n = 3, k = 2, budget = 15, composition = [[1,1,1],[1,1,10]], stock = [0,0,0], cost = [1,2,3]
    **Output:** 2
    **Explanation:** It is optimal to use the 1^st machine to create alloys.
    To create 2 alloys we need to buy the:
    - 2 units of metal of the 1^st type.
    - 2 units of metal of the 2^nd type.
    - 2 units of metal of the 3^rd type.
    In total, we need 2 * 1 + 2 * 2 + 2 * 3 = 12 coins, which is smaller than or equal to budget = 15.
    Notice that we have 0 units of metal of each type and we have to buy all the required units of metal.
    It can be proven that we can create at most 2 alloys.
    

**Example 2:**
    
    
    **Input:** n = 3, k = 2, budget = 15, composition = [[1,1,1],[1,1,10]], stock = [0,0,100], cost = [1,2,3]
    **Output:** 5
    **Explanation:** It is optimal to use the 2^nd machine to create alloys.
    To create 5 alloys we need to buy:
    - 5 units of metal of the 1^st type.
    - 5 units of metal of the 2^nd type.
    - 0 units of metal of the 3^rd type.
    In total, we need 5 * 1 + 5 * 2 + 0 * 3 = 15 coins, which is smaller than or equal to budget = 15.
    It can be proven that we can create at most 5 alloys.
    

**Example 3:**
    
    
    **Input:** n = 2, k = 3, budget = 10, composition = [[2,1],[1,2],[1,1]], stock = [1,1], cost = [5,5]
    **Output:** 2
    **Explanation:** It is optimal to use the 3^rd machine to create alloys.
    To create 2 alloys we need to buy the:
    - 1 unit of metal of the 1^st type.
    - 1 unit of metal of the 2^nd type.
    In total, we need 1 * 5 + 1 * 5 = 10 coins, which is smaller than or equal to budget = 10.
    It can be proven that we can create at most 2 alloys.
    

**Constraints:**

  * `1 <= n, k <= 100`
  * `0 <= budget <= 10^8`
  * `composition.length == k`
  * `composition[i].length == n`
  * `1 <= composition[i][j] <= 100`
  * `stock.length == cost.length == n`
  * `0 <= stock[i] <= 10^8`
  * `1 <= cost[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Solution using Binary Search || JAVA — [`Solution2861_MaximumNumberOfAlloys_Approach1.java`](./Solution2861_MaximumNumberOfAlloys_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: k*(n + logn*n) ~= k*n*logn
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: n (you can do it in O(1)).
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-alloys/solutions/8096133/)_

```java
import java.util.*;

public class Solution2861_MaximumNumberOfAlloys_Approach1 {
    long reduceExtra(List<Integer> stock ,List<Integer> cost ,List<Integer> list, int mid){
        long sum = 0;
        for(int i=0;i<stock.size();i++){
            if(stock.get(i) <= list.get(i)* mid){
                sum += (long)stock.get(i)*cost.get(i);
            }else{
                sum += (long)(list.get(i)* mid)*cost.get(i);
            }
        }
        return sum;
    }
    int binarysearch(long totalcost , int budget ,List<Integer> stock , List<Integer> cost , List<Integer> list){
        int l = 0;
        int r = Integer.MAX_VALUE;
        while(r>=l){
            int mid = l + (r-l)/2;
            
            if((long)totalcost * mid - reduceExtra(stock , cost ,list , mid) > budget){
                r = mid - 1;
            }else{
                l = mid + 1;
            }
        }
        return r;
    }
    public int maxNumberOfAlloys(int n, int k, int budget, List<List<Integer>> composition, List<Integer> stock, List<Integer> cost) {
        int maxAlloy = 0;
        for(int i=0;i<k;i++){
            List<Integer> list = composition.get(i);
            long totalcost = 0;
            for(int j=0;j<n;j++){
                totalcost += list.get(j)*cost.get(j);
            }
            maxAlloy = Math.max(maxAlloy , binarysearch(totalcost , budget , stock , cost , list));
        }
        return maxAlloy;
    }
}
```

### 💡 Approach 2: OccurrencBS: Last Valid #Alloys — [`Solution2861_MaximumNumberOfAlloys_Approach2.java`](./Solution2861_MaximumNumberOfAlloys_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-alloys/solutions/7914903/)_

```java
import java.util.*;

public class Solution2861_MaximumNumberOfAlloys_Approach2 {
    public int maxNumberOfAlloys(int n, int k, int budget, List<List<Integer>> composition, List<Integer> stock, List<Integer> cost) {
        int left = 0;
        int right = getMaxSearchRange(budget, composition, stock, cost);

        while (left < right - 1) {
            int mid = left + (right - left) / 2;
            if (isValid(mid, budget, composition, stock, cost))
                left = mid;
            else right = mid - 1;
        }

        if (isValid(right, budget, composition, stock, cost))
            return right;
        else if (isValid(left, budget, composition, stock, cost))
            return left;
        else return 0;
    }

    private boolean isValid(
        int numAlloys, int budget,
        List<List<Integer>> composition, 
        List<Integer> stock, List<Integer> cost
    ) {
        for (List<Integer> metalsNeeded: composition) {
            int spending = 0;

            for (int j = 0; j < cost.size(); j++) {
                int numMetalJToBuy = numAlloys * metalsNeeded.get(j) - stock.get(j);
                if (numMetalJToBuy > 0) spending += numMetalJToBuy * cost.get(j);
                // Prune if possible
                if (spending > budget) break;
            }

            // Check result for machine_i
            if (spending <= budget) return true;
        }

        return false; // No machine can produce #alloys we want
    }


    private int getMaxSearchRange(
        int budget,
        List<List<Integer>> composition, 
        List<Integer> stock, List<Integer> cost
    ) {
        int maxRange = 0;

        // pre-calculate: stock[j] + budget / cost[j]
        int[] maxAlloys = new int[cost.size()];
        for (int j = 0; j < maxAlloys.length; j++) {
            maxAlloys[j] = stock.get(j) + budget / cost.get(j);
        }

        // for i in #machines
        for (List<Integer> metalsNeeded: composition) {
            int numAlloys = Integer.MAX_VALUE;

            for (int j = 0; j < cost.size(); j++) {
                if (metalsNeeded.get(j) > 0)
                    numAlloys = Math.min(
                        numAlloys,
                        maxAlloys[j] / metalsNeeded.get(j)
                    );
            }

            // update maxRange
            maxRange = Math.max(maxRange, numAlloys);
        }

        return maxRange;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2861_MaximumNumberOfAlloys_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2861_maximum_number_of_alloys/java/Solution2861_MaximumNumberOfAlloys_Approach1Test.java)
- [`Solution2861_MaximumNumberOfAlloys_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2861_maximum_number_of_alloys/java/Solution2861_MaximumNumberOfAlloys_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
