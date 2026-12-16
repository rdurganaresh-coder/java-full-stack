<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2551 — Put Marbles in Bags

### *Heaps & Priority Queues · Array, Greedy, Sorting, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2551** | 🔴 Hard | Array, Greedy, Sorting, Heap (Priority Queue) | [`Solution2551_PutMarblesInBags_Approach1.java`](./Solution2551_PutMarblesInBags_Approach1.java) · [`Solution2551_PutMarblesInBags_Approach2.java`](./Solution2551_PutMarblesInBags_Approach2.java) · [`Solution2551_PutMarblesInBags_Approach3.java`](./Solution2551_PutMarblesInBags_Approach3.java) | [Open Problem](https://leetcode.com/problems/put-marbles-in-bags/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have `k` bags. You are given a **0-indexed** integer array `weights` where `weights[i]` is the weight of the `i^th` marble. You are also given the integer `k.`

Divide the marbles into the `k` bags according to the following rules:

  * No bag is empty.
  * If the `i^th` marble and `j^th` marble are in a bag, then all marbles with an index between the `i^th` and `j^th` indices should also be in that same bag.
  * If a bag consists of all the marbles with an index from `i` to `j` inclusively, then the cost of the bag is `weights[i] + weights[j]`.



The **score** after distributing the marbles is the sum of the costs of all the `k` bags.

Return _the**difference** between the **maximum** and **minimum** scores among marble distributions_.

**Example 1:**
    
    
    **Input:** weights = [1,3,5,1], k = 2
    **Output:** 4
    **Explanation:** 
    The distribution [1],[3,5,1] results in the minimal score of (1+1) + (3+1) = 6. 
    The distribution [1,3],[5,1], results in the maximal score of (1+3) + (5+1) = 10. 
    Thus, we return their difference 10 - 6 = 4.
    

**Example 2:**
    
    
    **Input:** weights = [1, 3], k = 2
    **Output:** 0
    **Explanation:** The only distribution possible is [1],[3]. 
    Since both the maximal and minimal score are the same, we return 0.
    

**Constraints:**

  * `1 <= k <= weights.length <= 10^5`
  * `1 <= weights[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2551_PutMarblesInBags_Approach1.java`](./Solution2551_PutMarblesInBags_Approach1.java)

```java
import java.util.*;

public class Solution2551_PutMarblesInBags_Approach1 {

    public long putMarbles(int[] weights, int k) {
        // We collect and sort the value of all n - 1 pairs.
        int n = weights.length;
        int[] pairWeights = new int[n - 1];
        for (int i = 0; i < n - 1; ++i) {
            pairWeights[i] = weights[i] + weights[i + 1];
        }
        // We will sort only the first (n - 1) elements of the array.
        Arrays.sort(pairWeights, 0, n - 1);

        // Get the difference between the largest k - 1 values and the
        // smallest k - 1 values.
        long answer = 0l;
        for (int i = 0; i < k - 1; ++i) {
            answer += pairWeights[n - 2 - i] - pairWeights[i];
        }

        return answer;
    }
}
```

### 💡 Approach 2: ✔️ Easy | Sorting | Python | C++ | Java | JS |C# |Go |Rust |Swift |Kotlin |Ruby |PHP |Scala |Dart... — [`Solution2551_PutMarblesInBags_Approach2.java`](./Solution2551_PutMarblesInBags_Approach2.java)

#### 📝 Explanation

**SUPPORT BY UPVOTING THE POST ⬆️**

**Intuition**

The key insight is to understand what happens when we divide the marbles into different bags. When we split the array between indices `i` and `i+1`, we create a boundary where `weights[i]` and `weights[i+1]` will be at the ends of their respective bags, contributing to the cost.
For k bags, we need `(k-1)` cutting points. To maximize the score, we want to cut at positions that result in the highest boundary costs, and to minimize the score, we want to cut at positions with the lowest boundary costs.

**Approach**

1. First, handle the edge case where `k=1` (only one possible distribution).
2. For each potential cutting point between adjacent elements, calculate the pair sum `(weights[i] + weights[i+1])`.
3. Sort these pair sums.
4. For minimum score: use the `(k-1)` smallest pair sums.
5. For maximum score: use the `(k-1)` largest pair sums.
6. Return their difference.

**Complexity**

- Time complexity: `O(n log n)`

- Space complexity: `O(n)`

_Explanation source: [original post](https://leetcode.com/problems/put-marbles-in-bags/solutions/6598045/)_

```java
import java.util.*;

public class Solution2551_PutMarblesInBags_Approach2 {
    public long putMarbles(int[] weights, int k) {
        if (k == 1) {
            return 0;
        }

        List<Integer> pairSums = new ArrayList<>();
        for (int i = 0; i < weights.length - 1; i++) {
            pairSums.add(weights[i] + weights[i + 1]);
        }

        Collections.sort(pairSums);

        long minScore = 0, maxScore = 0;
        for (int i = 0; i < k - 1; i++) {
            minScore += pairSums.get(i);
            maxScore += pairSums.get(pairSums.size() - 1 - i);
        }

        return maxScore - minScore;
    }
}
```

### 💡 Approach 3: Hints That Will Guide You to the Solution Yourself — [`Solution2551_PutMarblesInBags_Approach3.java`](./Solution2551_PutMarblesInBags_Approach3.java)

#### 📝 Explanation

**😇 Actually Good Hints**

<details>
  <summary><span style="font-size:20px;"><strong>Hint 1.</strong></span></summary>
  <span style="font-size:18px;">Notice that regardless of how you partition the marbles, the cost contribution of the <strong>first marble in the first bag</strong> and the <strong>last marble in the last bag</strong> (i.e., <code>weights[0]</code> and <code>weights[n-1]</code>) is always fixed. So you only need to focus on the internal cuts to change the score.</span>
</details>
<br>

<details>
  <summary><span style="font-size:20px;"><strong>Hint 2.</strong></span></summary>
  <span style="font-size:18px;">A cut between indices <code>i</code> and <code>i+1</code> creates two new endpoints. The added cost from such a cut is <code>weights[i] + weights[i+1]</code>. Compute these sums →
  <br>
  ∑<span style="display: inline-block; vertical-align: middle;">
    <sub>i=0</sub>
    <sup>n-1</sup>
  </span> weights[i] = weights[i] + weights[i + 1]

  </span>
</details>
<br>

<details>
  <summary><span style="font-size:20px;"><strong>Hint 3.</strong></span></summary>
  <span style="font-size:18px;">The <strong>maximal total score</strong> is obtained by choosing the <code>k - 1</code> cuts with the <strong>largest pair sums</strong>, while the <strong>minimal total score</strong> comes from the <code>k - 1</code> cuts with the <strong>smallest pair sums</strong>.</span>
</details>
<br>

<details>
  <summary><span style="font-size:20px;"><strong>Hint 4.</strong></span></summary>
  <span style="font-size:18px;">Compute the array <code>weights</code> where for each <code>i</code> from <code>0</code> to <code>n</code> you set <code>weights[i] = weights[i] + weights[i + 1]</code>. Then, sort this array. The overall difference in scores is the sum of differences between the largest and smallest <code>k - 1</code> pair sums.</span>
</details>
<br>

<details>
  <summary><span style="font-size:20px;"><strong>Hint 5.</strong></span></summary>
  <span style="font-size:18px;">After sorting <code>weights</code>, you can use a loop or pointer technique to sum the differences: for <code>i = 0</code> to <code>< k - 1</code>, accumulate/add <code>weights[(n - 1) - i] - weights[i]</code>. This total/accumulated sum is the answer →<br>
  ∑<span style="display: inline-block; vertical-align: middle;">
    <sub>i=0</sub>
    <sup>k-2</sup>
  </span> (weights[n-1-i] - weights[i])
</span>
</details>
<br>

<details>
  <summary><span style="font-size:20px;"><strong>Disclaimer [This is the solution]</strong></span></summary>
  <span style="font-size:18px;"></span>

</details><br>

_Explanation source: [original post](https://leetcode.com/problems/put-marbles-in-bags/solutions/6598048/)_

```java
import java.util.*;

public class Solution2551_PutMarblesInBags_Approach3 {
    public long putMarbles(int[] weights, int k) {
           int n = weights.length - 1;
           int[] wgt = new int[n];
           for (int i = 0; i < n; i++) 
               wgt[i] = weights[i] + weights[i+1];
           Arrays.sort(wgt);
           long res = 0;
           for (int i = 0; i < k - 1; i++) 
               res += (long) wgt[n-1-i] - wgt[i];
           return res;
       }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2551_PutMarblesInBags_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_2551_put_marbles_in_bags/java/Solution2551_PutMarblesInBags_Approach1Test.java)
- [`Solution2551_PutMarblesInBags_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_2551_put_marbles_in_bags/java/Solution2551_PutMarblesInBags_Approach2Test.java)
- [`Solution2551_PutMarblesInBags_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_2551_put_marbles_in_bags/java/Solution2551_PutMarblesInBags_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
