<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #216 — Combination Sum III

### *Backtracking · Array, Backtracking*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#216** | 🟡 Medium | Array, Backtracking | [`Solution0216_CombinationSumIii_Approach1.java`](./Solution0216_CombinationSumIii_Approach1.java) · [`Solution0216_CombinationSumIii_Approach2.java`](./Solution0216_CombinationSumIii_Approach2.java) | [Open Problem](https://leetcode.com/problems/combination-sum-iii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Find all valid combinations of `k` numbers that sum up to `n` such that the following conditions are true:

  * Only numbers `1` through `9` are used.
  * Each number is used **at most once**.



Return _a list of all possible valid combinations_. The list must not contain the same combination twice, and the combinations may be returned in any order.

**Example 1:**
    
    
    **Input:** k = 3, n = 7
    **Output:** [[1,2,4]]
    **Explanation:**
    1 + 2 + 4 = 7
    There are no other valid combinations.

**Example 2:**
    
    
    **Input:** k = 3, n = 9
    **Output:** [[1,2,6],[1,3,5],[2,3,4]]
    **Explanation:**
    1 + 2 + 6 = 9
    1 + 3 + 5 = 9
    2 + 3 + 4 = 9
    There are no other valid combinations.
    

**Example 3:**
    
    
    **Input:** k = 4, n = 1
    **Output:** []
    **Explanation:** There are no valid combinations.
    Using 4 different numbers in the range [1,9], the smallest sum we can get is 1+2+3+4 = 10 and since 10 > 1, there are no valid combination.
    

**Constraints:**

  * `2 <= k <= 9`
  * `1 <= n <= 60`

---

## ☕ Java Solutions

### 💡 Approach 1: [Beats 100% 🔥] | Easy Backtracking Solution 🚀| Java, Python, C++, JavaScript — [`Solution0216_CombinationSumIii_Approach1.java`](./Solution0216_CombinationSumIii_Approach1.java)

#### 📝 Explanation

**💡 Intuition**

We need to find all combinations of `k` numbers (from 1 to 9) that sum up to `n`. Since the values are limited (1 to 9), we can afford to use backtracking to try all possible combinations. We just need to be careful to not reuse the same number and to prune the recursion early if the sum exceeds `n`.

**🚀 Approach**

* Start from number 1 and go up to 9.
* Use a backtracking function that tries all combinations by picking the next unused number.
* If the sum becomes equal to the target and exactly `k` elements are used, we store the combination.
* If the sum exceeds the target or we use more than `k` numbers, we stop exploring that path.
* Always move forward (i+1) in recursion to avoid reuse and maintain ascending order.

**⏱️ Complexity**

* Time complexity:
  $O(C(9, k))$
  Since we explore combinations of k elements from 9 total numbers.

* Space complexity:
  $O(k)$ for the recursion stack and current combination.

---

**🙏 Please Upvote ⬆️ if it helped!**

---

**✅ Code**

---

_Explanation source: [original post](https://leetcode.com/problems/combination-sum-iii/solutions/7044880/)_

```java
import java.util.*;

public class Solution0216_CombinationSumIii_Approach1 {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans = new ArrayList<>();
        findCombination(k, 1, n, new ArrayList<>(), ans);
        return ans; 
    }

    public static void findCombination(int k, int num, int target, ArrayList<Integer> lst, List<List<Integer>> ans) {
        // If target is reached and k elements are used
        if (target == 0 && k == 0) {
            ans.add(new ArrayList<>(lst));
            return;
        }

        for (int i = num; i < 10; i++) {
            if (i > target || k <= 0) break; // Prune unnecessary calls
            lst.add(i); // Choose the current number
            findCombination(k - 1, i + 1, target - i, lst, ans); // Recurse
            lst.remove(lst.size() - 1); // Backtrack
        }
    }
}
```

### 💡 Approach 2: Easy Backtracking Explanation 🎯 | Java ☕ | Recursion Approach🧠 — [`Solution0216_CombinationSumIii_Approach2.java`](./Solution0216_CombinationSumIii_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem asks us to find all possible combinations of k distinct numbers from 1 to 9 such that their sum equals n.

Since:

    1. Each number can be used only once.

    2. We must explore all possible combinations.

    3. Order does not matter.

This is a classic Backtracking problem, where we:

    1. Try adding a number

    2. Check if it leads to a valid solution

    3. If not, remove it and try another number

This is similar to generating combinations using recursion.

**Approach**

<!-- Describe your approach to solving the problem. -->
We use a backtracking recursive function to explore all possible combinations.

Steps:

1. Create a result list arr to store all valid combinations.

2. Use a recursive function:

3. Base case:

- If current list size becomes k:

    - If remainingSum == 0 → valid combination → add to result

    - Otherwise → discard

4. Loop from current number to 9:

    - Add number to current list

    - Reduce remaining sum

    - Call recursion with next number (i+1) to avoid duplicates

    - Remove last element (backtrack)

5. Backtracking ensures all combinations are explored efficiently.

**Complexity**

- Time complexity: O(C(9,K))
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(k)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
**🙏 Please Upvote ⬆️ if it helped!**

_Explanation source: [original post](https://leetcode.com/problems/combination-sum-iii/solutions/7585704/)_

```java
import java.util.*;

public class Solution0216_CombinationSumIii_Approach2 {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> arr = new ArrayList<>();

        res(1, arr, new ArrayList<>(), k, n);

        return arr;
    }

    void res(int idx, List<List<Integer>> arr, List<Integer> chk, int k, int n){
        if(chk.size()==k){
            if(n==0){
                arr.add(new ArrayList<>(chk));
            }
            return;
        }

        for(int i=idx; i<10; i++){
            chk.add(i);
            res(i+1, arr, chk, k, n-i);
            chk.remove(chk.size()-1);
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0216_CombinationSumIii_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0216_combination_sum_iii/java/Solution0216_CombinationSumIii_Approach1Test.java)
- [`Solution0216_CombinationSumIii_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0216_combination_sum_iii/java/Solution0216_CombinationSumIii_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
