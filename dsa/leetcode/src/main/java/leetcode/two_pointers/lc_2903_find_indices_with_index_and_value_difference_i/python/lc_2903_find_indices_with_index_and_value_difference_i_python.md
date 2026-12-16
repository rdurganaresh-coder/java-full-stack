[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #2903 — Find Indices With Index and Value Difference I (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` having length `n`, an integer `indexDifference`, and an integer `valueDifference`.

Your task is to find **two** indices `i` and `j`, both in the range `[0, n - 1]`, that satisfy the following conditions:

  * `abs(i - j) >= indexDifference`, and
  * `abs(nums[i] - nums[j]) >= valueDifference`



Return _an integer array_ `answer`, _where_ `answer = [i, j]` _if there are two such indices_ , _and_ `answer = [-1, -1]` _otherwise_. If there are multiple choices for the two indices, return _any of them_.

**Note:** `i` and `j` may be **equal**.

**Example 1:**
    
    
    **Input:** nums = [5,1,4,1], indexDifference = 2, valueDifference = 4
    **Output:** [0,3]
    **Explanation:** In this example, i = 0 and j = 3 can be selected.
    abs(0 - 3) >= 2 and abs(nums[0] - nums[3]) >= 4.
    Hence, a valid answer is [0,3].
    [3,0] is also a valid answer.
    

**Example 2:**
    
    
    **Input:** nums = [2,1], indexDifference = 0, valueDifference = 0
    **Output:** [0,0]
    **Explanation:** In this example, i = 0 and j = 0 can be selected.
    abs(0 - 0) >= 0 and abs(nums[0] - nums[0]) >= 0.
    Hence, a valid answer is [0,0].
    Other valid answers are [0,1], [1,0], and [1,1].
    

**Example 3:**
    
    
    **Input:** nums = [1,2,3], indexDifference = 2, valueDifference = 4
    **Output:** [-1,-1]
    **Explanation:** In this example, it can be shown that it is impossible to find two indices that satisfy both conditions.
    Hence, [-1,-1] is returned.

**Constraints:**

  * `1 <= n == nums.length <= 100`
  * `0 <= nums[i] <= 50`
  * `0 <= indexDifference <= 100`
  * `0 <= valueDifference <= 50`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_2903_find_indices_with_index_and_value_difference_i/Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach1_test.py) · [`Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_2903_find_indices_with_index_and_value_difference_i/Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach2_test.py) · [`Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_2903_find_indices_with_index_and_value_difference_i/Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach3_test.py)

### 🐍 Python 1: Python 🔥 || Brute Force 🧠 || Simple Logic 😊 || Beginner Friendly ⛳️ — [`Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach1.py`](./Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach1.py)

#### 📝 Explanation

**🔍 Find Indices With Index and Value Difference I**

---

**💡 Intuition**

We need to find **two indices `i` and `j`** such that:

* `|i - j| >= indexDifference`
* `|nums[i] - nums[j]| >= valueDifference`

The conditions are very direct.
So the simplest idea is:

👉 Try all possible pairs `(i, j)`
👉 Check both conditions
👉 If valid, store the indices

Since the constraints are small (Problem I version), brute force works fine.

---

**🚀 Approach**

1. Initialize answer as `[-1, -1]`.
2. Loop through all pairs `(i, j)` using two loops.
3. For every pair:

   * Check:

4. If both satisfy, update answer.
5. Return answer.

This guarantees correctness.

---

**⏱️ Complexity**

* **Time Complexity:**

  O(n^2)

  (Checking all possible pairs)

* **Space Complexity:**

  O(1)

  (Constant extra space)

---

**🧠 Code (Python)**

---

**⭐ Why This Is Good**

✔ Straightforward
✔ Easy to understand
✔ Perfect for beginners
✔ Works well for small constraints

---

**🚀 Optimization Idea (For Larger Constraints)**

Instead of checking all pairs, we can:

* Maintain running minimum and maximum values
* Compare only with valid index ranges

That reduces time complexity to **O(n)** (for advanced version).

---

_Explanation source: [original post](https://leetcode.com/problems/find-indices-with-index-and-value-difference-i/solutions/7602154/)_

```python
class Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach1(object):
    def findIndices(self, nums, indexDifference, valueDifference):
        n = len(nums)
        answer = [-1, -1]

        for i in range(n):
            for j in range(n):
                if abs(i - j) >= indexDifference and abs(nums[i] - nums[j]) >= valueDifference:
                    return [i, j]

        return answer
```

### 🐍 Python 2: Using Two pointers — [`Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach2.py`](./Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-indices-with-index-and-value-difference-i/solutions/6169310/)_

```python
class Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach2:
    def findIndices(self, nums: List[int], indexDifference: int, valueDifference: int) -> List[int]:

        n=len(nums)
        l,r=0,0

        while r<n:
            if abs(l-r)>=indexDifference and abs(nums[l]-nums[r])>=valueDifference:
                return [l,r]

            r+=1
            if r==n and l<n-1:
                l+=1
                r=l       
        return [-1,-1]
```

### 🐍 Python 3: Brute Force With j From i + d | C++ Java Python JS — [`Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach3.py`](./Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach3.py)

#### 📝 Explanation

**Intuition**

**Start `j` at `i + indexDifference` and the index condition can never fail.** That leaves only the value condition to test, and with `n` at most 100 every candidate pair can simply be tried.

**Approach**

For each `i`, loop `j` from `i + iD` to `n-1`. The first time `abs(nums[i] - nums[j]) >= vD`, store `i` and `j` in `ans` and return it. If no pair works, `ans` is still `[-1,-1]`.

For `nums = [2,5,3,1,4]`, `indexDifference = 2` and `valueDifference = 3`: with `i = 0`, the values 3, 1 and 4 differ from 2 by 1, 1 and 2, all too small. With `i = 1`, `j = 3` gives `|5 - 1| = 4`. The answer is **[1,3]**.

*Why only look to the right of `i`?* Both conditions use `abs`, so the pair `(j, i)` passes exactly when `(i, j)` does. Trying `j >= i` covers every pair once.

*Can `i` equal `j`?* Yes, when `indexDifference = 0`, and that is allowed: for `nums = [2,1]` with both differences 0, the answer `[0,0]` is valid.

**Complexity**

- Time complexity: $O(n^2)$ -- every pair in the worst case
- Space complexity: $O(1)$

_Explanation source: [original post](https://leetcode.com/problems/find-indices-with-index-and-value-difference-i/solutions/8587447/)_

```python
class Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach3:
    def findIndices(
        self, nums: List[int], indexDifference: int, valueDifference: int
    ) -> List[int]:
        iD, vD = indexDifference, valueDifference
        n = len(nums)
        ans = [-1, -1]
        for i in range(n):
            for j in range(i + iD, n):
                if abs(nums[i] - nums[j]) >= vD:
                    ans[0] = i
                    ans[1] = j
                    return ans
        return ans
```
