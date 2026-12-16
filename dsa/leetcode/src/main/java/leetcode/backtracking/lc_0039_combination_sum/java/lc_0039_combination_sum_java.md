<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #39 — Combination Sum

### *Backtracking · Array, Backtracking*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#39** | 🟡 Medium | Array, Backtracking | [`Solution0039_CombinationSum_Approach1.java`](./Solution0039_CombinationSum_Approach1.java) · [`Solution0039_CombinationSum_Approach2.java`](./Solution0039_CombinationSum_Approach2.java) | [Open Problem](https://leetcode.com/problems/combination-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of **distinct** integers `candidates` and a target integer `target`, return _a list of all**unique combinations** of _`candidates` _where the chosen numbers sum to_`target` _._ You may return the combinations in **any order**.

The **same** number may be chosen from `candidates` an **unlimited number of times**. Two combinations are unique if the frequency of at least one of the chosen numbers is different.

The test cases are generated such that the number of unique combinations that sum up to `target` is less than `150` combinations for the given input.

**Example 1:**
    
    
    **Input:** candidates = [2,3,6,7], target = 7
    **Output:** [[2,2,3],[7]]
    **Explanation:**
    2 and 3 are candidates, and 2 + 2 + 3 = 7. Note that 2 can be used multiple times.
    7 is a candidate, and 7 = 7.
    These are the only two combinations.
    

**Example 2:**
    
    
    **Input:** candidates = [2,3,5], target = 8
    **Output:** [[2,2,2,2],[2,3,3],[3,5]]
    

**Example 3:**
    
    
    **Input:** candidates = [2], target = 1
    **Output:** []
    

**Constraints:**

  * `1 <= candidates.length <= 30`
  * `2 <= candidates[i] <= 40`
  * All elements of `candidates` are **distinct**.
  * `1 <= target <= 40`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Simple Solution — [`Solution0039_CombinationSum_Approach1.java`](./Solution0039_CombinationSum_Approach1.java)

#### 📝 Explanation

**Solving the Combination Sum Problem**

In this article, we’ll explore a classic problem in algorithmic problem-solving: finding all unique combinations of numbers that sum up to a target value. This is a common problem in technical interviews and dynamic programming challenges. Let’s break it down step by step.

---

**Solution Video**

**[⭐️ 39. Combination Sum video is available from here](https://youtu.be/inKd43aUqF0)**

Thank you for your support!

---

**Problem Statement**

Given an array of distinct integers `candidates` and an integer `target`, return all unique combinations of `candidates` where the chosen numbers sum up to `target`. You may use the same number multiple times. The numbers in each combination should be in non-decreasing order.

**Key Constraints**

- All numbers (including `target`) are positive integers.
- You can use each candidate number as many times as needed.
- The solution set must not contain duplicate combinations.

**Example**

**Input**

**Output**

**Approach**

This problem is best solved using **backtracking**. The idea is to explore all possible combinations of numbers and add only valid ones to the result.

**Steps**

1. Start with an empty combination and a total sum of 0.
2. For each candidate, decide whether to include it in the current combination.
3. If the current total matches the target, store the combination.
4. If the total exceeds the target, backtrack to explore other possibilities.

**Step-by-Step Execution**

Let’s walk through the process using the input `candidates = [2, 3, 6, 7]` and `target = 7`:

1. Start with an empty combination `[]` and total `0`.
2. At index 0, try adding `2`. The combination becomes `[2]` with a total of `2`.
3. Recur with `[2, 2]` (total = 4), then `[2, 2, 2]` (total = 6), and finally `[2, 2, 3]` (total = 7). Store this result.
4. Backtrack to explore other combinations, trying `3` and `7` in turn.
5. The process continues until all valid combinations are found.

**Visualization**

**Decision Tree** for `candidates = [2, 3, 6, 7]` and `target = 7`:

Valid combinations: `[2, 2, 3]`, `[7]`

**Complexity Analysis**

- **Time Complexity**: $$O(2^n)$$ in the worst case, as we explore all subsets of `candidates`.
- **Space Complexity**: $$O(t/d)$$, where `t` is the target and `d` is the smallest candidate, representing the depth of the recursion.

**Conclusion**

This backtracking approach effectively generates all valid combinations while avoiding duplicates. It’s a powerful technique that can be applied to many similar problems in combinatorics.

Feel free to leave questions or suggestions in the comments below. Happy coding!

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

_Explanation source: [original post](https://leetcode.com/problems/combination-sum/solutions/8509837/)_

```java
import java.util.*;

public class Solution0039_CombinationSum_Approach1 {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();

        makeCombination(candidates, target, 0, new ArrayList<>(), 0, res);
        return res;        
    }

    private void makeCombination(int[] candidates, int target, int idx, List<Integer> comb, int total, List<List<Integer>> res) {
        if (total == target) {
            res.add(new ArrayList<>(comb));
            return;
        }

        if (total > target || idx >= candidates.length) {
            return;
        }

        comb.add(candidates[idx]);
        makeCombination(candidates, target, idx, comb, total + candidates[idx], res);
        comb.remove(comb.size() - 1);
        makeCombination(candidates, target, idx + 1, comb, total, res);
    }    
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0039_CombinationSum_Approach2.java`](./Solution0039_CombinationSum_Approach2.java)

```java
import java.util.*;

public class Solution0039_CombinationSum_Approach2 {

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<List<Integer>>();
        List<Integer> cur = new ArrayList();
        backtrack(candidates, target, ans, cur, 0);
        return ans;
    }

    public void backtrack(
        int[] candidates,
        int target,
        List<List<Integer>> ans,
        List<Integer> cur,
        int index
    ) {
        if (target == 0) {
            ans.add(new ArrayList(cur));
        } else if (target < 0 || index >= candidates.length) {
            return;
        } else {
            cur.add(candidates[index]);
            backtrack(candidates, target - candidates[index], ans, cur, index);

            cur.remove(cur.get(cur.size() - 1));
            backtrack(candidates, target, ans, cur, index + 1);
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0039_CombinationSum_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0039_combination_sum/java/Solution0039_CombinationSum_Approach1Test.java)
- [`Solution0039_CombinationSum_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0039_combination_sum/java/Solution0039_CombinationSum_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
