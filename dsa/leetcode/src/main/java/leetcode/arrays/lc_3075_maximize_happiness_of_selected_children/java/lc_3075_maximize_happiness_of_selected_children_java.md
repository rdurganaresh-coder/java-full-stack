<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3075 — Maximize Happiness of Selected Children

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3075** | 🟡 Medium | Array, Greedy, Sorting | [`Solution3075_MaximizeHappinessOfSelectedChildren_Approach1.java`](./Solution3075_MaximizeHappinessOfSelectedChildren_Approach1.java) · [`Solution3075_MaximizeHappinessOfSelectedChildren_Approach2.java`](./Solution3075_MaximizeHappinessOfSelectedChildren_Approach2.java) · [`Solution3075_MaximizeHappinessOfSelectedChildren_Approach3.java`](./Solution3075_MaximizeHappinessOfSelectedChildren_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximize-happiness-of-selected-children/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `happiness` of length `n`, and a **positive** integer `k`.

There are `n` children standing in a queue, where the `i^th` child has **happiness value** `happiness[i]`. You want to select `k` children from these `n` children in `k` turns.

In each turn, when you select a child, the **happiness value** of all the children that have **not** been selected till now decreases by `1`. Note that the happiness value **cannot** become negative and gets decremented **only** if it is positive.

Return _the**maximum** sum of the happiness values of the selected children you can achieve by selecting _`k` _children_.

**Example 1:**
    
    
    **Input:** happiness = [1,2,3], k = 2
    **Output:** 4
    **Explanation:** We can pick 2 children in the following way:
    - Pick the child with the happiness value == 3. The happiness value of the remaining children becomes [0,1].
    - Pick the child with the happiness value == 1. The happiness value of the remaining child becomes [0]. Note that the happiness value cannot become less than 0.
    The sum of the happiness values of the selected children is 3 + 1 = 4.
    

**Example 2:**
    
    
    **Input:** happiness = [1,1,1,1], k = 2
    **Output:** 1
    **Explanation:** We can pick 2 children in the following way:
    - Pick any child with the happiness value == 1. The happiness value of the remaining children becomes [0,0,0].
    - Pick the child with the happiness value == 0. The happiness value of the remaining child becomes [0,0].
    The sum of the happiness values of the selected children is 1 + 0 = 1.
    

**Example 3:**
    
    
    **Input:** happiness = [2,3,4,5], k = 1
    **Output:** 5
    **Explanation:** We can pick 1 child in the following way:
    - Pick the child with the happiness value == 5. The happiness value of the remaining children becomes [1,2,3].
    The sum of the happiness values of the selected children is 5.
    

**Constraints:**

  * `1 <= n == happiness.length <= 2 * 10^5`
  * `1 <= happiness[i] <= 10^8`
  * `1 <= k <= n`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3075_MaximizeHappinessOfSelectedChildren_Approach1.java`](./Solution3075_MaximizeHappinessOfSelectedChildren_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

It\'s like picking the tastiest ramen bowls from a buffet, starting with the yummiest, within a limit, ensuring each bowl adds to your overall satisfaction!

**Approach**

So, the problem aims to maximize the total happiness gained by selecting the happiest bowls of ramen within the given budget (`k`). It\'s all about enjoying the most happiness while savoring some tasty ramen! Let\'s break down the approach used in the code with Yuji Itadori\'s style:

1. **Sorting the Happiness Bowls**: Just like picking the most delicious ramen bowls, we sort the bowls of happiness in descending order. This way, we can start with the happiest ones first!

2. **Eating the Yummiest Bowls**: With a limited number of bowls we can eat (`k`), we start devouring the yummiest ones! Each time we eat a bowl, we check if it makes us even happier. If it does, we enjoy it; otherwise, we skip it.

3. **Adjusting Happiness Levels**: As we eat the bowls, we also adjust the happiness levels of the remaining bowls. We subtract 1 from their happiness, but only if they were initially positive.

4. **Summing Up the Joy**: After finishing our ramen feast, we sum up all the happiness from the bowls we\'ve eaten. That\'s our total joy!

So, it\'s all about picking the most happiness-packed bowls within our limit and making sure each bowl we eat adds to our overall joy. Just like enjoying a hearty ramen meal!

**Dry - Run :**
Let\'s go through the dry run for the given example:

**Step 1:** Sort the `happiness` array in descending order.

**Step 2:** Initialize variables.

**Step 3:** Enter the loop toselect `k` children.

Since `k` is now 0, the loop terminates.

**Step 4:** Return the result.

So, the maximum sum of happiness values by selecting 2 children is 4, which is achieved by:

1. Selecting the child with the maximum happiness value of 3. The remaining happiness values become `[0, 1]`.
2. Selecting the child with the happiness value of 1. The remaining happiness value becomes `[0]`.

The sum of the happiness values of the selected children is 3 + 1 = 4, as mentioned in the explanation.

**Complexity**

- Time complexity: O(nlogn + min(k, n))

- Space complexity: O(1)

_Explanation source: [original post](https://leetcode.com/problems/maximize-happiness-of-selected-children/solutions/5132388/)_

```java
import java.util.*;

public class Solution3075_MaximizeHappinessOfSelectedChildren_Approach1 {
    public long maximumHappinessSum(int[] happiness, int k) {
        int happinessSize = happiness.length;
        
        // Convert the array to an Integer array for sorting in descending order
        Integer[] happinessArray = new Integer[happinessSize];
        for(int i = 0; i < happinessSize; i++) {
            happinessArray[i] = happiness[i];
        }
        
        Arrays.sort(happinessArray, Collections.reverseOrder());

        long totalHappinessSum = 0;
        int turns = 0;
        
        // Calculate the maximum happiness sum
        for(int i = 0; i < k; i++) {
            // Adjust happiness and ensure it's not negative
            totalHappinessSum += Math.max(happinessArray[i] - turns, 0);  

             // Increment turns for the next iteration
            turns++; 
        }
        
        return totalHappinessSum;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3075_MaximizeHappinessOfSelectedChildren_Approach2.java`](./Solution3075_MaximizeHappinessOfSelectedChildren_Approach2.java)

```java
import java.util.*;

public class Solution3075_MaximizeHappinessOfSelectedChildren_Approach2 {
    public long maximumHappinessSum(int[] happiness, int k) {
        // Create a max heap using PriorityQueue with a custom comparator
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());

        // Add all elements to the priority queue
        for (int h : happiness) {
            pq.add(h);
        }

        long totalHappinessSum = 0;
        int turns = 0;

        for (int i = 0; i < k; i++) {
            // Add the current highest value to the total happiness sum and remove it from the max heap 
            totalHappinessSum += Math.max(pq.poll() - turns, 0);

            // Increment turns for the next iteration
            turns++;
        }

        return totalHappinessSum;
    }
}
```

### 💡 Approach 3:  ✅ SIMPLY KEEP COUNTING 💯 ✅  — [`Solution3075_MaximizeHappinessOfSelectedChildren_Approach3.java`](./Solution3075_MaximizeHappinessOfSelectedChildren_Approach3.java)

```java
import java.util.*;

public class Solution3075_MaximizeHappinessOfSelectedChildren_Approach3 {
    public long maximumHappinessSum(int[] happiness, int k) {
        Arrays.sort(happiness);
        int count = 0;
        long res = 0;
        for(int i=happiness.length-1;i>=happiness.length-k;i--){
            if(happiness[i] + count > 0){
                res+=(long)(happiness[i] + count);
            }
            count--;
        }

        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3075_MaximizeHappinessOfSelectedChildren_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3075_maximize_happiness_of_selected_children/java/Solution3075_MaximizeHappinessOfSelectedChildren_Approach1Test.java)
- [`Solution3075_MaximizeHappinessOfSelectedChildren_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3075_maximize_happiness_of_selected_children/java/Solution3075_MaximizeHappinessOfSelectedChildren_Approach2Test.java)
- [`Solution3075_MaximizeHappinessOfSelectedChildren_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3075_maximize_happiness_of_selected_children/java/Solution3075_MaximizeHappinessOfSelectedChildren_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
