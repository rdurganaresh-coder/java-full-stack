<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #506 — Relative Ranks

### *Heaps & Priority Queues · Array, Sorting, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#506** | 🟢 Easy | Array, Sorting, Heap (Priority Queue) | [`Solution0506_RelativeRanks_Approach1.java`](./Solution0506_RelativeRanks_Approach1.java) · [`Solution0506_RelativeRanks_Approach2.java`](./Solution0506_RelativeRanks_Approach2.java) · [`Solution0506_RelativeRanks_Approach3.java`](./Solution0506_RelativeRanks_Approach3.java) | [Open Problem](https://leetcode.com/problems/relative-ranks/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `score` of size `n`, where `score[i]` is the score of the `i^th` athlete in a competition. All the scores are guaranteed to be **unique**.

The athletes are **placed** based on their scores, where the `1^st` place athlete has the highest score, the `2^nd` place athlete has the `2^nd` highest score, and so on. The placement of each athlete determines their rank:

  * The `1^st` place athlete's rank is `"Gold Medal"`.
  * The `2^nd` place athlete's rank is `"Silver Medal"`.
  * The `3^rd` place athlete's rank is `"Bronze Medal"`.
  * For the `4^th` place to the `n^th` place athlete, their rank is their placement number (i.e., the `x^th` place athlete's rank is `"x"`).



Return an array `answer` of size `n` where `answer[i]` is the **rank** of the `i^th` athlete.

**Example 1:**
    
    
    **Input:** score = [5,4,3,2,1]
    **Output:** ["Gold Medal","Silver Medal","Bronze Medal","4","5"]
    **Explanation:** The placements are [1^st, 2^nd, 3^rd, 4^th, 5^th].

**Example 2:**
    
    
    **Input:** score = [10,3,8,9,4]
    **Output:** ["Gold Medal","5","Bronze Medal","Silver Medal","4"]
    **Explanation:** The placements are [1^st, 5^th, 3^rd, 2^nd, 4^th].
    
    

**Constraints:**

  * `n == score.length`
  * `1 <= n <= 10^4`
  * `0 <= score[i] <= 10^6`
  * All the values in `score` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0506_RelativeRanks_Approach1.java`](./Solution0506_RelativeRanks_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach 1 : Reverse sort**

**Intuition**

Make an array of sorted pair where the first element is the index and the second one is the score value. Now sort the array in decreasing order of score value. Then iterate over all those elements. So now iterate over all those elements one by one from the start of sorted pair array and put the score to the corresponding index of the answer array.

**Complexity**

- Time complexity:
$$O(nlogn)$$, where n is length of the score array.

- Space complexity:
$$O(n)$$, we need two array one for keeping sorted pairs and another is the answer array, both of which are of size n.

**Approach 2 : Priority Queue (Max Heap)**

**Intuition**

Create a max heap with Pair, in the key we will be storing the index and in the value we will store score. Now keep a palce to hold the current rank and untill the max heap is empty fetch the top value and store to corresponding index in the answer.

**Complexity**

n is lenght of the score.

- Time complexity:
$$O(nlogn)$$

- Space complexity:
$$O(n)$$

**Approach 3 : Hashing**

**Intuition**

Find the max score in the score araay, define an array of that size+1. Now store to the score th index the corresponding index + 1 (to maintain 1 based ranking). Then maintain a variable place for ranking and iterate from the last index and check the non zero index and fill out the answer array.

**Complexity**

n be the length of the score array and m be the max value.

- Time complexity:
$$O(n+m)$$

- Space complexity:
$$O(m)$$

_Explanation source: [original post](https://leetcode.com/problems/relative-ranks/solutions/5128328/)_

```java
import java.util.*;

public class Solution0506_RelativeRanks_Approach1 {
    public String[] findRelativeRanks(int[] score) {
        int N = score.length;
        int[] scoreCopy = new int[N];
        System.arraycopy(score, 0, scoreCopy, 0, N);
       
        // Save the index of each athlete
        Map<Integer, Integer> scoreToIndex = new HashMap<>();
        for (int i = 0; i < N; i++) {
            scoreToIndex.put(scoreCopy[i], i);
        }
        
        // Sort scoreCopy in ascending order
        Arrays.sort(scoreCopy);

        // Assign ranks to athletes
        // Traverse scoreCopy in reverse
        String[] rank = new String[N]; 
        for (int i = 0; i < N; i++) {
            if (i == 0) {
                rank[scoreToIndex.get(scoreCopy[N - i - 1])] = "Gold Medal";
            } else if (i == 1) {
                rank[scoreToIndex.get(scoreCopy[N - i - 1])] = "Silver Medal";
            } else if (i == 2) {
                rank[scoreToIndex.get(scoreCopy[N - i - 1])] = "Bronze Medal";
            } else {
                rank[scoreToIndex.get(scoreCopy[N - i - 1])] = Integer.toString(i + 1);
            }
        }
        
        return rank;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0506_RelativeRanks_Approach2.java`](./Solution0506_RelativeRanks_Approach2.java)

```java
import java.util.*;

public class Solution0506_RelativeRanks_Approach2 {
    public String[] findRelativeRanks(int[] score) {
        int N = score.length;

        // Create a max heap of pairs (score, index)
        PriorityQueue<Pair<Integer, Integer>> heap = new PriorityQueue<>(
                (a, b) -> b.getKey() - a.getKey());
        for (int i = 0; i < N; i++) {
            heap.add(new Pair<>(score[i], i));
        }

        // Assign ranks to athletes
        String[] rank = new String[N];
        int place = 1;
        while (!heap.isEmpty()) {
            Pair<Integer, Integer> pair = heap.poll();
            int originalIndex = pair.getValue();
            if (place == 1) {
                rank[originalIndex] = "Gold Medal";
            } else if (place == 2) {
                rank[originalIndex] = "Silver Medal";
            } else if (place == 3) {
                rank[originalIndex] = "Bronze Medal";
            } else {
                rank[originalIndex] = String.valueOf(place);
            }
            place++;
        }
        return rank;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0506_RelativeRanks_Approach3.java`](./Solution0506_RelativeRanks_Approach3.java)

```java
import java.util.*;

public class Solution0506_RelativeRanks_Approach3 {
    private int findMax(int[] score) {
        int maxScore = 0;
        for (int s : score) {
            if (s > maxScore) {
                maxScore = s;
            }
        }
        return maxScore;
    }

    public String[] findRelativeRanks(int[] score) {
        int N = score.length;

        // Add the original index of each score to the array
        // Where the score is the key
        int M = findMax(score);
        int[] scoreToIndex = new int[M + 1];
        for (int i = 0; i < N; i++) {
            scoreToIndex[score[i]] = i + 1;
        }

        final String[] MEDALS = {"Gold Medal", "Silver Medal", "Bronze Medal"};

        // Assign ranks to athletes
        String[] rank = new String[N];
        int place = 1;
        for (int i = M; i >= 0; i--) {
            if (scoreToIndex[i] != 0) {
                int originalIndex = scoreToIndex[i] - 1;
                if (place < 4) {
                    rank[originalIndex] = MEDALS[place - 1];
                } else {
                    rank[originalIndex] = String.valueOf(place);
                }
                place++;
            }
        }
        return rank;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0506_RelativeRanks_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_0506_relative_ranks/java/Solution0506_RelativeRanks_Approach1Test.java)
- [`Solution0506_RelativeRanks_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_0506_relative_ranks/java/Solution0506_RelativeRanks_Approach2Test.java)
- [`Solution0506_RelativeRanks_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_0506_relative_ranks/java/Solution0506_RelativeRanks_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
