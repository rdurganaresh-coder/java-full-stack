<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #77 — Combinations

### *Backtracking · Backtracking*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#77** | 🟡 Medium | Backtracking | [`Solution0077_Combinations_Approach1.java`](./Solution0077_Combinations_Approach1.java) · [`Solution0077_Combinations_Approach2.java`](./Solution0077_Combinations_Approach2.java) | [Open Problem](https://leetcode.com/problems/combinations/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two integers `n` and `k`, return _all possible combinations of_ `k` _numbers chosen from the range_ `[1, n]`.

You may return the answer in **any order**.

**Example 1:**
    
    
    **Input:** n = 4, k = 2
    **Output:** [[1,2],[1,3],[1,4],[2,3],[2,4],[3,4]]
    **Explanation:** There are 4 choose 2 = 6 total combinations.
    Note that combinations are unordered, i.e., [1,2] and [2,1] are considered to be the same combination.
    

**Example 2:**
    
    
    **Input:** n = 1, k = 1
    **Output:** [[1]]
    **Explanation:** There is 1 choose 1 = 1 total combination.
    

**Constraints:**

  * `1 <= n <= 20`
  * `1 <= k <= n`

---

## ☕ Java Solutions

### 💡 Approach 1: [Backtracking🔥] | Most Easy to Understand Solution🚀 | Java, Python, C++, JavaScript — [`Solution0077_Combinations_Approach1.java`](./Solution0077_Combinations_Approach1.java)

#### 📝 Explanation

**🧠 Intuition**

We need to generate all possible combinations of size `k` from the range `1` to `n`. This is a classic **backtracking problem** where we explore every potential sequence and backtrack if we exceed the size `k`. Backtracking ensures we explore every possibility without unnecessary computations.

---

**🚀 Approach**

We use recursion to build combinations:

* Maintain a temporary list to track the current combination.
* Start from the current number and recursively try adding the next valid number.
* If the size of the list becomes `k`, we add it to the result.
* We backtrack by removing the last added element before exploring the next option.
* We use the index `num` to ensure we only consider increasing sequences, avoiding duplicates.

---

**📊 Complexity**

* **Time complexity:**
  $O(C(n, k))$
  Since we generate all combinations of `k` out of `n`, the number of combinations is **n choose k**.

* **Space complexity:**
  $O(k)$
  For the recursion stack and the current combination list.

---

**🙏 Please Upvote ⬆️ if it helped!**

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/combinations/solutions/7040589/)_

```java
import java.util.*;

public class Solution0077_Combinations_Approach1 {
    List<List<Integer>> ans = new ArrayList<>();
    
    public List<List<Integer>> combine(int n, int k) {
        List<Integer> list = new ArrayList<>();
        helper(n, k, 0, list);
        return ans;
    }

    void helper(int n, int k, int num, List<Integer> list) {
        if (k == 0) {
            // If we've picked k numbers, add the combination to answer
            ans.add(new ArrayList<>(list));
            return;
        }
        
        for (int i = num + 1; i <= n; i++) {
            list.add(i);                       // Choose the number
            helper(n, k - 1, i, list);         // Explore further
            list.remove(list.size() - 1);      // Backtrack
        }
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0077_Combinations_Approach2.java`](./Solution0077_Combinations_Approach2.java)

```java
import java.util.*;

public class Solution0077_Combinations_Approach2 {
    List<List<Integer>> res;
    public List<List<Integer>> combine(int n, int k) {
        res = new ArrayList<>();
        backtrack(1, new ArrayList<Integer>(), n, k);
        return res;
    }

    private void backtrack(int start, ArrayList<Integer> comb, int n, int k) {
        if (comb.size() == k){
            res.add(new ArrayList<>(comb));
            return;
        }

        for (int i = start; i <= n; i++) {
            comb.add(i);
            backtrack(i+1, comb, n, k);
            comb.remove((Integer) i);
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0077_Combinations_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0077_combinations/java/Solution0077_Combinations_Approach1Test.java)
- [`Solution0077_Combinations_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0077_combinations/java/Solution0077_Combinations_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
