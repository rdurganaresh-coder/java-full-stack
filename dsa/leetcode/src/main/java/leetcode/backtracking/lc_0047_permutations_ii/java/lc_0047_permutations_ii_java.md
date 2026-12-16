<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #47 — Permutations II

### *Backtracking · Array, Backtracking, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#47** | 🟡 Medium | Array, Backtracking, Sorting | [`Solution0047_PermutationsIi_Approach1.java`](./Solution0047_PermutationsIi_Approach1.java) · [`Solution0047_PermutationsIi_Approach2.java`](./Solution0047_PermutationsIi_Approach2.java) · [`Solution0047_PermutationsIi_Approach3.java`](./Solution0047_PermutationsIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/permutations-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a collection of numbers, `nums`, that might contain duplicates, return _all possible unique permutations**in any order**._

**Example 1:**
    
    
    **Input:** nums = [1,1,2]
    **Output:**
    [[1,1,2],
     [1,2,1],
     [2,1,1]]
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3]
    **Output:** [[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]
    

**Constraints:**

  * `1 <= nums.length <= 8`
  * `-10 <= nums[i] <= 10`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0047_PermutationsIi_Approach1.java`](./Solution0047_PermutationsIi_Approach1.java)

```java
import java.util.*;

public class Solution0047_PermutationsIi_Approach1 {
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> results = new ArrayList<>();

        // count the occurrence of each number
        HashMap<Integer, Integer> counter = new HashMap<>();
        for (int num : nums) {
            if (!counter.containsKey(num)) counter.put(num, 0);
            counter.put(num, counter.get(num) + 1);
        }

        LinkedList<Integer> comb = new LinkedList<>();
        this.backtrack(comb, nums.length, counter, results);
        return results;
    }

    protected void backtrack(
        LinkedList<Integer> comb,
        Integer N,
        HashMap<Integer, Integer> counter,
        List<List<Integer>> results
    ) {
        if (comb.size() == N) {
            // make a deep copy of the resulting permutation,
            // since the permutation would be backtracked later.
            results.add(new ArrayList<Integer>(comb));
            return;
        }

        for (Map.Entry<Integer, Integer> entry : counter.entrySet()) {
            Integer num = entry.getKey();
            Integer count = entry.getValue();
            if (count == 0) continue;
            // add this number into the current combination
            comb.addLast(num);
            counter.put(num, count - 1);

            // continue the exploration
            backtrack(comb, N, counter, results);

            // revert the choice for the next exploration
            comb.removeLast();
            counter.put(num, count);
        }
    }
}
```

### 💡 Approach 2: 🛠🧭 General Approach for all Backtracking Questions — [`Solution0047_PermutationsIi_Approach2.java`](./Solution0047_PermutationsIi_Approach2.java)

#### 📝 Explanation

Inspired by **https://leetcode.com/u/issac3/**

**General Approach to Backtracking Problems in Java**

> # With this approach you can solve any Backtracking question
- Backtracking is a foundational technique in algorithm design where we incrementally build a solution and backtrack when a constraint is violated or a goal is met. Problems like generating subsets, permutations, or combinations often follow a common recursive template.
- Below are some of the most common LeetCode backtracking problems, along with intuitive explanations and links to the problem pages.

---

**1. 🔢 Subsets**

https://leetcode.com/problems/subsets?envType=problem-list-v2&envId=backtracking

**Description**

- Generate all possible subsets (the power set) of a given list of distinct integers. At each step, choose to include or exclude the current element, exploring both paths recursively.

**Backtracking Idea**

- Track the current subset and start index. For each index, either include the number or move on without it.

**2. ♻ Subsets II (With Duplicates)**

https://leetcode.com/problems/subsets-ii/description/?envType=problem-list-v2&envId=backtracking
**Description**

- Same as Subsets, but the input array may have duplicates. You must avoid duplicate subsets in the result.

**Backtracking Idea**

- Sort the array. While looping, skip elements that are the same as the previous one at the same recursive depth.

**3. 🔁 Permutations**

https://leetcode.com/problems/permutations/description/?envType=problem-list-v2&envId=backtracking
**Description**

- Return all possible permutations of the given distinct integers. Each number must be used once in every permutation.

**Backtracking Idea**

- Track used elements and build permutations by choosing every unused number at each level.

**4. 🌀 Permutations II (With Duplicates)**

https://leetcode.com/problems/permutations-ii/description/
**Description**

- Return all unique permutations for a list of numbers that may contain duplicates.

**Backtracking Idea**

- Sort the input. Use a boolean array to mark used elements. Skip duplicates unless the previous duplicate has already been used in the current branch.

**5. ➕ Combination Sum**

https://leetcode.com/problems/combination-sum/description/
**Description**

- Given a list of positive integers (no duplicates) and a target number, find all unique combinations that sum to the target. You can use the same number multiple times.

**Backtracking Idea**

- At each step, choose the current number and recurse with updated target. Keep the index unchanged to reuse numbers.

**6. ➖ Combination Sum II (Single Use, With Duplicates)**

https://leetcode.com/problems/combination-sum/description/
**Description**

- Similar to Combination Sum, but numbers can only be used once, and duplicates in input may exist. Avoid duplicate combinations in output.

**Backtracking Idea**

- Sort the array. Skip duplicates at the same recursive level. Increment the index to avoid reusing the same number.

**7.🎯Combination Sum III**

https://leetcode.com/problems/combination-sum-iii/description/
**Description**

- Find all valid combinations of *k distinct numbers (1 to 9)* that sum up to a given target n`. Each number can be used at most once.

**Backtracking Idea**

- Start from 1 and try all numbers up to 9. Track the current path and total sum. Stop exploring further if:
1. the sum exceeds n, or
2. the path has more than k numbers.

When the path contains exactly k numbers and sums to n, add it to the result.

**8.🚀 Combination Sum IV (DP is being used in this question)**

https://leetcode.com/problems/combination-sum-iv/
🔢 Problem Type: DP + Memoization (Top-Down)
**🧠 Intuition**

We are given a set of numbers, and we can reuse them unlimited times to form sequences whose sum equals the target.
But unlike Combination Sum I/II, here order matters, so [1,2] and [2,1] are different.

**Approach: Backtracking + Memoization**

We use recursion to try each number and explore all combinations that lead to the target.
To avoid recomputation, we memoize results using a dp[] array where dp[sum] stores the number of ways to reach target from sum.

**9.🧩 Palindrome Partitioning**

https://leetcode.com/problems/palindrome-partitioning/
**Description**

- Partition a string such that every substring in the partition is a palindrome. Return all possible palindrome partitions.
**Backtracking Idea**

1. Try all partitions from the current index. Only proceed when the substring is a palindrome. Backtrack once all splits are explored.

**10.⚙ Generate Parentheses**

https://leetcode.com/problems/generate-parentheses/
**Description**

- Given n pairs of parentheses, write a function to generate all combinations of well-formed parentheses.

**🔍 Intuition**

- We want to generate all valid combinations of n pairs of parentheses.
Key constraint:
- A closing ) cannot appear before its corresponding opening (.

**🔄 Approach (Backtracking)**

We use a recursive backtracking approach that maintains:

- open: how many '(' we can still use
- close: how many ')' we can still use

At every step:
- We can add '(' if open > 0
- We can add ')' if close > open (to maintain validity)

**These are a few other standard backtracking questions.**

**11. 👑 N-Queens I**

https://leetcode.com/problems/n-queens/
The N-Queens problem is a commonly asked backtracking question and a true test of your recursive thinking. It’s not just about generating combinations—it's about placing things in a grid while satisfying constraints.

**🔍 Problem Summary**

You are asked to place n queens on an n x n chessboard such that no two queens attack each other. Queens can attack vertically, horizontally, and diagonally. Your goal is to return all possible valid board configurations.

**🧠 Intuition**

The idea is simple:
- place one queen in each row, trying every column, and backtrack if it causes conflicts. If you reach the end (i.e., all rows are filled safely), you’ve found a valid configuration.

**Let's Keep it Simple**

I will try to make you understand in the easiest way possible
1. The question wants us to indentify all the possible positions of queen on a n x n board.
2. we just have to place the queen and when there is no place left anymore for the queen, return the board.
3. It's obvious that you have to make a function to check whether queen can we placed at a particular position or not(board[i][j]).
4. By safe, I mean that we have to check that no queen can attack one another.
5. This will be simple as we just have to check the 8 neighbours.
6. *Although is our approach we are going row wise so since the row below the curr row are not yet filled there is no point in checking below neighbours of a particular position.*

> # Now you have a clear picture of why backtracking is being used here as we have to return all possible combinations of placement of queen onto the board, hence backtracking.

**⚖ Let's Implement**

1. Just create an n x n matrix
2. fill in wiht '.' indicating empty position.
3. call out generate function(refer code).
4. we have made a row pointer in our generate function which tracks wheter we are inside the board range or not.
5. if(ouside) just return the board.
6. Now just a use a for loop to iterate over the current row's columns

7. If we've placed queens in all rows (row == n), we convert the current char[][] board to a list of strings and store it in res.
8. Otherwise, for each column in the current row, we check if it's safe to place a queen.
9. If it's safe, we place it, recurse to the next row, and then backtrack by removing the queen.
**10. That's it ✅, Let's Code.**

_Explanation source: [original post](https://leetcode.com/problems/permutations-ii/solutions/7036079/)_

```java
import java.util.*;

public class Solution0047_PermutationsIi_Approach2 {
    List<List<Integer>> res=new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> list=new ArrayList<>();
        generate(list,nums,0);
        return res;
    }
    public void generate(List<Integer> list,int[] nums,int index){
        if(index==nums.length){
            res.add(new ArrayList<>(list));
            return;
        }
        list.add(nums[index]);
        generate(list,nums,index+1);
        list.remove(list.size()-1);
        generate(list,nums,index+1);
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0047_PermutationsIi_Approach3.java`](./Solution0047_PermutationsIi_Approach3.java)

```java
import java.util.*;

public class Solution0047_PermutationsIi_Approach3 {
    public List<List<Integer>> permuteUnique(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();

        backtrack(res, nums, new ArrayList<>(), new boolean[nums.length]);
        return res;
    }

    public void backtrack(List<List<Integer>> res,
                          int[] nums,
                          List<Integer> path,
                          boolean[] visited) {
        if (path.size() == nums.length) {
            res.add(new ArrayList<>(path));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (visited[i] ||
                    (i > 0 && nums[i - 1] == nums[i] && visited[i - 1]))
                continue;

            visited[i] = true;
            path.add(nums[i]);

            backtrack(res, nums, path, visited);

            visited[i] = false;
            path.remove(path.size() - 1);
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0047_PermutationsIi_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0047_permutations_ii/java/Solution0047_PermutationsIi_Approach1Test.java)
- [`Solution0047_PermutationsIi_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0047_permutations_ii/java/Solution0047_PermutationsIi_Approach2Test.java)
- [`Solution0047_PermutationsIi_Approach3Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0047_permutations_ii/java/Solution0047_PermutationsIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
