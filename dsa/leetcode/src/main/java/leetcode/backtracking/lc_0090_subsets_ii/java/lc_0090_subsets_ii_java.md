<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #90 — Subsets II

### *Backtracking · Array, Backtracking, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#90** | 🟡 Medium | Array, Backtracking, Bit Manipulation | [`Solution0090_SubsetsIi_Approach1.java`](./Solution0090_SubsetsIi_Approach1.java) · [`Solution0090_SubsetsIi_Approach2.java`](./Solution0090_SubsetsIi_Approach2.java) | [Open Problem](https://leetcode.com/problems/subsets-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums` that may contain duplicates, return _all possible_ _subsets_ _(the power set)_.

The solution set **must not** contain duplicate subsets. Return the solution in **any order**.

**Example 1:**
    
    
    **Input:** nums = [1,2,2]
    **Output:** [[],[1],[1,2],[1,2,2],[2],[2,2]]
    

**Example 2:**
    
    
    **Input:** nums = [0]
    **Output:** [[],[0]]
    

**Constraints:**

  * `1 <= nums.length <= 10`
  * `-10 <= nums[i] <= 10`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Sorting the input array to remove duplicate subsets — [`Solution0090_SubsetsIi_Approach1.java`](./Solution0090_SubsetsIi_Approach1.java)

#### 📝 Explanation

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

This is one of scenes in the video above.

As you can see, we have two choice.

---
⭐️ Points

We include a current number.
We exclude a current number.

---

But problem is that we have to remove duplicate subsets.

**How can we remove duplicate subsets?**

Simply we sort input array, then skip the current number if the next number is the same number of the current number.

In python code below

---

⭐️ Related video - Subsets

---

**Complexity**

Based on Python. Others might be different.

- Time complexity: $$O(2^n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(2^n)$$ or $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

**Step 1: Sort the input**

* The input list `nums` is sorted to **group duplicate elements together**.
* This makes it easier to **skip over duplicates** later using a simple while loop.

**Step 2: Define the recursive function `create_subset(i)`**

* `i` is the index of the current element being considered.
* We recursively make a decision at each step:
  **include** the element or **exclude** it.

**Step 3: Base case**

* If we've reached the end of the list, we add the current subset to the result list.

**Step 4: Take the current element (include path)**

* Include `nums[i]` in the current subset and move to the next element.
* After the recursive call, remove it to backtrack and explore the "exclude" path.

**Step 5: Skip the current element (exclude path), but skip **duplicates** too**

* If there are **duplicate values**, skip them all when choosing the "exclude" path.
* This ensures we only take **one unique subset for each duplicate group**.

**Step 6: Return the result**

* After all recursive calls, `res` contains all unique subsets.

---

---

Thank you for reading my post.

⭐️ Similar question video

_Explanation source: [original post](https://leetcode.com/problems/subsets-ii/solutions/6877292/)_

```java
import java.util.*;

public class Solution0090_SubsetsIi_Approach1 {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> subset = new ArrayList<>();
        Arrays.sort(nums);
        backtrack(0, nums, subset, res);
        return res;        
    }

    private void backtrack(int i, int[] nums, List<Integer> subset, List<List<Integer>> res) {
        if (i == nums.length) {
            res.add(new ArrayList<>(subset));
            return;
        }

        subset.add(nums[i]);
        backtrack(i + 1, nums, subset, res);
        subset.remove(subset.size() - 1);

        while (i + 1 < nums.length && nums[i] == nums[i + 1]) {
            i++;
        }

        backtrack(i + 1, nums, subset, res);
    }    
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0090_SubsetsIi_Approach2.java`](./Solution0090_SubsetsIi_Approach2.java)

```java
import java.util.*;

// Similar to subsets 1. Here, we'll just take care of the duplicates.
public class Solution0090_SubsetsIi_Approach2 {

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        subSet(nums, 0, ans, list);
        return ans;
    }

    public void subSet(
        int[] nums,
        int idx,
        List<List<Integer>> ans,
        List<Integer> list
    ) {
        ans.add(new ArrayList<>(list));

        for (int i = idx; i < nums.length; i++) {
            //skip the duplicate elements
            if (i > idx && nums[i] == nums[i - 1]) continue;
            list.add(nums[i]);
            subSet(nums, i + 1, ans, list);
            list.remove(list.size() - 1);
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0090_SubsetsIi_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0090_subsets_ii/java/Solution0090_SubsetsIi_Approach1Test.java)
- [`Solution0090_SubsetsIi_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0090_subsets_ii/java/Solution0090_SubsetsIi_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
