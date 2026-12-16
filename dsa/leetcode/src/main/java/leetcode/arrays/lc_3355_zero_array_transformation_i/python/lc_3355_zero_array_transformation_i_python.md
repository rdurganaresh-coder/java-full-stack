[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3355 — Zero Array Transformation I (Python)

## 📖 Problem Statement

You are given an integer array `nums` of length `n` and a 2D array `queries`, where `queries[i] = [l_i, r_i]`.

For each `queries[i]`:

  * Select a subset of indices within the range `[l_i, r_i]` in `nums`.
  * Decrement the values at the selected indices by 1.



A **Zero Array** is an array where all elements are equal to 0.

Return `true` if it is _possible_ to transform `nums` into a **Zero Array** after processing all the queries sequentially, otherwise return `false`.

**Example 1:**

**Input:** nums = [1,0,1], queries = [[0,2]]

**Output:** true

**Explanation:**

  * **For i = 0:**
    * Select the subset of indices as `[0, 2]` and decrement the values at these indices by 1.
    * The array will become `[0, 0, 0]`, which is a Zero Array.



**Example 2:**

**Input:** nums = [4,3,2,1], queries = [[1,3],[0,2]]

**Output:** false

**Explanation:**

  * **For i = 0:**
    * Select the subset of indices as `[1, 2, 3]` and decrement the values at these indices by 1.
    * The array will become `[4, 2, 1, 0]`.
  * **For i = 1:**
    * Select the subset of indices as `[0, 1, 2]` and decrement the values at these indices by 1.
    * The array will become `[3, 1, 0, 0]`, which is not a Zero Array.



**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^5`
  * `1 <= queries.length <= 10^5`
  * `queries[i].length == 2`
  * `0 <= l_i <= r_i < nums.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3355_ZeroArrayTransformationI_Approach1_test.py`](../../../../../../test/python/arrays/lc_3355_zero_array_transformation_i/Solution3355_ZeroArrayTransformationI_Approach1_test.py) · [`Solution3355_ZeroArrayTransformationI_Approach2_test.py`](../../../../../../test/python/arrays/lc_3355_zero_array_transformation_i/Solution3355_ZeroArrayTransformationI_Approach2_test.py) · [`Solution3355_ZeroArrayTransformationI_Approach3_test.py`](../../../../../../test/python/arrays/lc_3355_zero_array_transformation_i/Solution3355_ZeroArrayTransformationI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3355_ZeroArrayTransformationI_Approach1.py`](./Solution3355_ZeroArrayTransformationI_Approach1.py)

```python
class Solution3355_ZeroArrayTransformationI_Approach1:
    def isZeroArray(self, nums: List[int], queries: List[List[int]]) -> bool:
        deltaArray = [0] * (len(nums) + 1)
        for left, right in queries:
            deltaArray[left] += 1
            deltaArray[right + 1] -= 1
        operationCounts = []
        currentOperations = 0
        for delta in deltaArray:
            currentOperations += delta
            operationCounts.append(currentOperations)
        for operations, target in zip(operationCounts, nums):
            if operations < target:
                return False
        return True
```

### 🐍 Python 2: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution3355_ZeroArrayTransformationI_Approach2.py`](./Solution3355_ZeroArrayTransformationI_Approach2.py)

#### 📝 Explanation

---

________

**PART:2-------->>>>>>>>>>>>>>>>>>>>>>>>**

https://leetcode.com/problems/zero-array-transformation-ii/solutions/6531593/beats-super-easy-beginners-java-c-c-python-javascript-dart/

---

**🧠 **Intuition**

To transform the array `nums` into all zeroes using a set of range increment operations, we can think in reverse: instead of applying increments, we compute how many times each index was incremented and see if those increments are enough to reduce each number in `nums` to 0.

---

**🧭 **Approach**

1. Use a **difference array** (`delta`) to efficiently apply all the range increment operations:

   * For a range `[l, r]`, increment `delta[l]` and decrement `delta[r + 1]` to mark the start and end.
2. Convert the difference array into the actual **prefix sum array** (`newDelta`) representing how many times each index is incremented.
3. Subtract the accumulated increments from the original values in `nums`, and clip the result at 0 using `max(0, value)`.
4. If any value in the transformed array is **non-zero**, return `false`; otherwise, return `true`.

---

**⏱️ **Complexity**

* **Time Complexity:**
  $O(n + q)$

  * Where `n` is the length of `nums`, and `q` is the number of queries.
  * We make one pass to apply all queries, one pass to compute prefix sums, and one pass to validate the final array.

* **Space Complexity:**
  $O(n)$

  * We use additional arrays of size `n` or `n + 1` (`delta`, `newDelta`, and `transformedNums`).

---

**✅ **Code**

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/zero-array-transformation-i/solutions/6761821/)_

```python
class Solution3355_ZeroArrayTransformationI_Approach2:
    def isZeroArray(self, nums: list[int], queries: list[list[int]]) -> bool:
        n = len(nums)
        delta = [0] * (n + 1)

        # Apply range increments using difference array
        for q in queries:
            l, r = q
            delta[l] += 1
            if r + 1 < n:
                delta[r + 1] -= 1

        # Build prefix sum array to get final increment count at each index
        new_delta = [0] * n
        new_delta[0] = delta[0]
        for i in range(1, n):
            new_delta[i] = new_delta[i - 1] + delta[i]

        # Apply the reverse transformation
        for i in range(n):
            reduced = nums[i] - new_delta[i]
            if reduced > 0:
                return False

        return True
```

### 🐍 Python 3: 📌✅DIFF-ARR 🧩| EASY-CLEAN SOLUTION💌🌀SUPER IN-DEPTH EXPLANATION🌃💯BEATS 100⚡🍨【C++/Py3/Java/JS】 — [`Solution3355_ZeroArrayTransformationI_Approach3.py`](./Solution3355_ZeroArrayTransformationI_Approach3.py)

#### 📝 Explanation

**📘 Problem Summary**

We’re given an integer array `nums` of length `n` and a 2D array `queries`, where `queries[i] = [li, ri]`. For each query, we can select any subset of indices in the range `[li, ri]` and decrement the values at those indices by 1. Our task is to determine if we can transform `nums` into a **Zero Array** (all elements are 0) after processing all queries sequentially.

**Example 1** 🔍:

**INPUT** 📥:
`nums = [1,0,1]`, `queries = [[0,2]]`

**OUTPUT** 📤: `true`

**Explanation** 💬:
- Query `[0,2]`: Select indices 0 and 2, decrement by 1.
- `nums` becomes `[1-1, 0, 1-1] = [0,0,0]`, a Zero Array → `true`.

**Example 2** 🔍:

**INPUT** 📥:
`nums = [4,3,2,1]`, `queries = [[1,3],[0,2]]`

**OUTPUT** 📤: `false`

**Explanation** 💬:
- Query `[1,3]`: Select indices 1, 2, 3 → `[4, 3-1, 2-1, 1-1] = [4,2,1,0]`.
- Query `[0,2]`: Select indices 0, 1, 2 → `[4-1, 2-1, 1-1, 0] = [3,1,0,0]`.
- Not a Zero Array (3 and 1 remain) → `false`.

**Constraints** 📏:
- `1 <= nums.length <= 10^5`
- `0 <= nums[i] <= 10^5`
- `1 <= queries.length <= 10^5`
- `queries[i].length == 2`
- `0 <= li <= ri < nums.length`

---

**🧠 Building the Intuition**

**🔍 Step 1: Understand the Problem**

- **Goal**: Make all elements in `nums` equal to 0.
- **Query**: For `[li, ri]`, we can decrement any subset of indices in that range by 1.
- **Question**: Can we make `nums` a Zero Array after all queries?

**Key Points 📋**

- To make `nums[i] = 0`, we need to decrement index `i` exactly `nums[i]` times.
- A query `[li, ri]` can decrement index `i` if `li <= i <= ri`.
- We need to check if each index `i` is covered by enough queries to reduce `nums[i]` to 0.

**🚀 Step 2: Approach**

- **Idea**: Count how many queries cover each index `i`. If the count is at least `nums[i]`, we can reduce `nums[i]` to 0.
- **Challenge**: Directly counting query coverage for each index takes `O(n * q)` time, too slow.
- **Solution**: Use a **difference array** to compute coverage in `O(n + q)` time:
  - For each query `[li, ri]`, mark a decrement at `li` and an increment at `ri + 1`.
  - Compute a cumulative sum to find the number of queries covering each index.
- **Check**: At each index `i`, ensure the number of covering queries is at least `nums[i]`.

**🧩 Step 3: How the Code Works**

**🛠️ Difference Array Setup**

- Create a `diff` array of size `n+1`, initialized to 0.
- For each query `[li, ri]`:
  - `diff[li]--`: Indicates a decrement starts at `li`.
  - `diff[ri + 1]++`: Indicates the decrement ends after `ri` (if `ri + 1 < n`).
- This tracks the net effect of queries across ranges.

**🚀 Compute Coverage**

- Use a variable `sum` to compute the cumulative effect:
  - At each index `i`, update `sum += diff[i]`.
  - `sum` represents the negative of the number of queries covering index `i` (since we decremented at the start of ranges).
- For index `i`, if `sum = -k`, then `k` queries cover `i`.

**🔄 Check Feasibility**

- We need `k >= nums[i]`, where `k` is the number of covering queries.
- Since `sum = -k`, we need `nums[i] <= k`, or `nums[i] <= -sum`.
- Rewrite as `nums[i] > -sum`: If true, we don’t have enough decrements, return `false`.
- The code checks this as `nums[i] > (sum += diff[i]) * -1`.

---

**🖼️ Visualization**

For `nums = [1,0,1]`, `queries = [[0,2]]`:
- `diff = [-1, 0, 0, 1]` (decrement at 0, increment at 3).
- `i=0`: `sum = -1`, `nums[0] = 1`, `1 > -(-1) = 1` → `false`.
- `i=1`: `sum = -1`, `0 > 1` → `false`.
- `i=2`: `sum = -1`, `1 > 1` → `false`.
- All checks pass → `true`.

For `nums = [4,3,2,1]`, `queries = [[1,3],[0,2]]`:
- `diff = [-1, -1, 0, 1, 0]`.
- `i=0`: `sum = -1`, `4 > -(-1) = 1` → `true` (fail, not enough decrements).
- Return `false`.

---

**⏱️ Complexity**

**Time Complexity ⏳: `O(n + q)`**

- Build `diff`: `O(q)`.
- Check array: `O(n)`.
- Total: `O(n + q)`.

**Space Complexity 💾: `O(n)`**

- `diff` array: `O(n)`.

---

**💻 Code Implementation**

 ---
**✅ Example Walkthrough**

---
**🛠️ Deep Thinking Process**

**🔍 Initial Thoughts**

**Direct Simulation 🤔:**
Simulate each query, try all subsets?
> Too slow, `O(2^(ri-li+1) * q)`.

**Count Queries 🔄:**
Count how many queries cover each index?
> Direct counting is `O(n * q)`, too slow.
**Difference Array 🗺️:**
Use a difference array to compute coverage in `O(n + q)`?
 **Yes, efficient!**

**🔧 Refining the Approach**

**Query Coverage 🧩:**
Each query [li, ri] covers indices i where `li <= i <= ri`.
Difference array marks the start and end of each range.

**Cumulative Sum 🏁:**
Cumulative sum gives the number of covering queries at each i.

**Feasibility Check ⏳:**
Ensure coverage is at least `nums[i]` for all i.

**Edge Cases 📈:**
Handles empty ranges, single queries, large arrays efficiently.

---

_Explanation source: [original post](https://leetcode.com/problems/zero-array-transformation-i/solutions/6761222/)_

```python
class Solution3355_ZeroArrayTransformationI_Approach3:
    def isZeroArray(self, nums: List[int], queries: List[List[int]]) -> bool:
        n = len(nums)
        diff = [0] * (n + 1)
        for li, ri in queries:
            diff[li] -= 1
            if ri + 1 < n:
                diff[ri + 1] += 1
        sum_val = 0
        for i in range(n):
            sum_val += diff[i]
            if nums[i] > -sum_val:
                return False
        return True
```
