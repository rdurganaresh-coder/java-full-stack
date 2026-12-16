<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #46 — Permutations

### *Backtracking · Array, Backtracking*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#46** | 🟡 Medium | Array, Backtracking | [`Solution0046_Permutations_Approach1.java`](./Solution0046_Permutations_Approach1.java) · [`Solution0046_Permutations_Approach2.java`](./Solution0046_Permutations_Approach2.java) | [Open Problem](https://leetcode.com/problems/permutations/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array `nums` of distinct integers, return all the possible permutations. You can return the answer in **any order**.

**Example 1:**
    
    
    **Input:** nums = [1,2,3]
    **Output:** [[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]
    

**Example 2:**
    
    
    **Input:** nums = [0,1]
    **Output:** [[0,1],[1,0]]
    

**Example 3:**
    
    
    **Input:** nums = [1]
    **Output:** [[1]]
    

**Constraints:**

  * `1 <= nums.length <= 6`
  * `-10 <= nums[i] <= 10`
  * All the integers of `nums` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: 🔥MOST OPTIMAL APPROACH : swapping || BEATS 100% ✅|| Beginner friendly Code👑 — [`Solution0046_Permutations_Approach1.java`](./Solution0046_Permutations_Approach1.java)

#### 📝 Explanation

**💡 Intuition**

In permutations, we're trying to find all possible arrangements of a given array.
**Think of it like a tournament 🎯 — each position i is being "fought for" by the remaining contenders j.**

1. 🥇 **i** is the current index we're fixing (like** the spot to conquer**)
2. ⚔️ **j** are the contenders **fighting to take that spot**
      Contenders are always within the range : **i<= j <nums.size()**
3. In this approach we only use a **result vector(res)** to store result.

**🛠️ Approach**

We use backtracking with in-place swapping 🔁 to generate all permutations.

Start from index i = 0

For each index j from i to n - 1:

🔄 Swap nums[i] and nums[j] to put j in the i-th spot

🔁 Recurse for the next index (i + 1)

↩️ Backtrack: swap back to restore the original state

This way, every possible element gets its turn at each position.

**RECURSION TREE**

**EXPLANATION**

We call perms(0, res, [1,2,3])
So i = 0, we’re deciding the 1st place

**🎯 Level 1: Fighting for 1st place (i=0)**

Contenders = 1, 2, 3
We loop j = 0 to 2:

j = 0 → swap(0,0): no change [1,2,3] → winner = 1

j = 1 → swap(0,1): [2,1,3] → winner = 2

j = 2 → swap(0,2): [3,2,1] → winner = 3

So, 3 recursive paths open here 👇

                            i=0
                        /    |    \
                  [1,2,3] [2,1,3] [3,2,1]

**🎯 Level 2: Fighting for 2nd place (i=1)**
For [1,2,3]
Contenders = 2, 3

j = 1 → swap(1,1): [1,2,3] → 2 wins

j = 2 → swap(1,2): [1,3,2] → 3 wins

For [2,1,3]
Contenders = 1, 3

j = 1 → [2,1,3] → 1 wins

j = 2 → [2,3,1] → 3 wins

For [3,2,1]
Contenders = 2, 1

j = 1 → [3,2,1] → 2 wins

j = 2 → [3,1,2] → 1 wins

                            i=0
                        /     |     \
                 [1,2,3] [2,1,3] [3,2,1]
                 /     \    /    \   /    \
           [1,2,3][1,3,2][2,1,3][2,3,1][3,2,1][3,1,2]

**🎯 Level 3: Fighting for 3rd place (i=2)**
Only 1 contender left each time, so:

We swap(i, i) (no change)

We push to result

Like:

[1,2,3] → ✅ push

[1,3,2] → ✅ push

[2,1,3] → ✅ push

[2,3,1] → ✅ push

[3,2,1] → ✅ push

[3,1,2] → ✅ push

**🌟 Final Result**

**All 6 permutations:**

[1, 2, 3]
[1, 3, 2]
[2, 1, 3]
[2, 3, 1]
[3, 2, 1]
[3, 1, 2]

**⏱️ Complexity**

- **Time complexity: O(n⋅n!)**

There are n! permutations, and each one takes O(n) time to copy into the result list.

- **Space complexity: O(n) (excluding output)**

For the recursion stack in the worst case.

**PLS UPVOTE : I HAVE A FAMILY TO FEED 😭**

_Explanation source: [original post](https://leetcode.com/problems/permutations/solutions/6914844/)_

```java
import java.util.*;

public class Solution0046_Permutations_Approach1 {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        permuteHelper(nums, 0, res);
        return res;
    }

    private void permuteHelper(int[] nums, int i, List<List<Integer>> res) {
        if (i == nums.length) {
            List<Integer> permutation = new ArrayList<>();
            for (int num : nums) permutation.add(num);
            res.add(permutation);
            return;
        }

        for (int j = i; j < nums.length; j++) {
            swap(nums, i, j);
            permuteHelper(nums, i + 1, res);
            swap(nums, i, j); // backtrack
        }
    }

    private void swap(int[] nums, int i, int j) {
        int tmp = nums[i];
        nums[i] = nums[j];
        nums[j] = tmp;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0046_Permutations_Approach2.java`](./Solution0046_Permutations_Approach2.java)

```java
import java.util.*;

import java.util.ArrayList;
import java.util.Arrays;

public class Solution0046_Permutations_Approach2 {

    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        function(ans, nums, 0);
        return ans;
    }

    public void function(List<List<Integer>> ans, int[] arr, int start) {
        if (start == arr.length) {
            List<Integer> list = new ArrayList();
            for (int i = 0; i < arr.length; i++) list.add(arr[i]);
            ans.add(list);
            return;
        }

        for (int i = start; i < arr.length; i++) {
            swap(arr, start, i);
            function(ans, arr, start + 1);
            swap(arr, start, i);
        }
    }

    public void swap(int[] arr, int a, int b) {
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0046_Permutations_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0046_permutations/java/Solution0046_Permutations_Approach1Test.java)
- [`Solution0046_Permutations_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0046_permutations/java/Solution0046_Permutations_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
