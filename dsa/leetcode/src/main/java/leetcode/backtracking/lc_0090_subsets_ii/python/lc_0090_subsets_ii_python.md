[← Back to Backtracking](../../README.md)

# 🧩 #90 — Subsets II (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution0090_SubsetsIi_Approach1_test.py`](../../../../../../test/python/backtracking/lc_0090_subsets_ii/Solution0090_SubsetsIi_Approach1_test.py) · [`Solution0090_SubsetsIi_Approach2_test.py`](../../../../../../test/python/backtracking/lc_0090_subsets_ii/Solution0090_SubsetsIi_Approach2_test.py) · [`Solution0090_SubsetsIi_Approach3_test.py`](../../../../../../test/python/backtracking/lc_0090_subsets_ii/Solution0090_SubsetsIi_Approach3_test.py)

### 🐍 Python 1: 【Video】Sorting the input array to remove duplicate subsets — [`Solution0090_SubsetsIi_Approach1.py`](./Solution0090_SubsetsIi_Approach1.py)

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

```python
class Solution0090_SubsetsIi_Approach1:
    def subsetsWithDup(self, nums: List[int]) -> List[List[int]]:
        res = []
        subset = []
        nums.sort()

        def create_subset(i):
            if i == len(nums):
                res.append(subset[:])
                return

            subset.append(nums[i])
            create_subset(i+1)
            subset.pop()

            while i + 1 < len(nums) and nums[i] == nums[i+1]:
                i += 1

            create_subset(i+1)

        create_subset(0)
        return res
```

### 🐍 Python 2: [Easiest Solution🔥] | Beginner Friendly Explanation | Java, Python, C++, JavaScript 🚀 — [`Solution0090_SubsetsIi_Approach2.py`](./Solution0090_SubsetsIi_Approach2.py)

#### 📝 Explanation

**🧠 Intuition**

To generate all possible subsets including duplicates, we must avoid inserting the same subset multiple times. Sorting the array helps us bring duplicates together, making it easier to skip repeated subsets.

---

**🛠️ Approach**

1. **Sort the input array** to handle duplicates effectively.
2. Start with an empty list in `outer` (the result set).
3. For each number in the array:

   * Generate new subsets by adding the current number to existing subsets in `outer`.
   * Before adding, **check if the subset already exists** to avoid duplicates.
   * Add only **unique subsets** to `outer`.

> ⚠️ This brute-force method uses `.contains()` on a list of lists, which is inefficient. A better approach would be to use backtracking with duplicate checks, but for simplicity, we keep it as per your code.

---

**📊 Complexity**

* **Time Complexity:** `O(2^n * n)` due to subset generation and `.contains()` checks
* **Space Complexity:** `O(2^n * n)` for storing all subsets

---

---
**✅ Code**

_Explanation source: [original post](https://leetcode.com/problems/subsets-ii/solutions/6807666/)_

```python
class Solution0090_SubsetsIi_Approach2:
    def subsetsWithDup(self, nums: List[int]) -> List[List[int]]:
        nums.sort()
        res = [[]]

        for num in nums:
            new_subsets = []
            for subset in res:
                new_set = subset + [num]
                if new_set not in res:
                    new_subsets.append(new_set)
            res.extend(new_subsets)

        return res
```

### 🐍 Python 3: NeetCode Python — [`Solution0090_SubsetsIi_Approach3.py`](./Solution0090_SubsetsIi_Approach3.py)

```python
class Solution0090_SubsetsIi_Approach3:
    def subsetsWithDup(self, nums: List[int]) -> List[List[int]]:
        res = []
        nums.sort()

        def backtrack(i, subset):
            if i == len(nums):
                res.append(subset[::])
                return

            # All subsets that include nums[i]
            subset.append(nums[i])
            backtrack(i + 1, subset)
            subset.pop()
            # All subsets that don't include nums[i]
            while i + 1 < len(nums) and nums[i] == nums[i + 1]:
                i += 1
            backtrack(i + 1, subset)

        backtrack(0, [])
        return res
```
