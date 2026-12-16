[← Back to Dynamic Programming](../../README.md)

# 🧩 #3524 — Find X Value of Array I (Python)

## 📖 Problem Statement

You are given an array of **positive** integers `nums`, and a **positive** integer `k`.

You are allowed to perform an operation **once** on `nums`, where in each operation you can remove any **non-overlapping** prefix and suffix from `nums` such that `nums` remains **non-empty**.

You need to find the **x-value** of `nums`, which is the number of ways to perform this operation so that the **product** of the remaining elements leaves a _remainder_ of `x` when divided by `k`.

Return an array `result` of size `k` where `result[x]` is the **x-value** of `nums` for `0 <= x <= k - 1`.

A **prefix** of an array is a subarray that starts from the beginning of the array and extends to any point within it.

A **suffix** of an array is a subarray that starts at any point within the array and extends to the end of the array.

**Note** that the prefix and suffix to be chosen for the operation can be **empty**.

**Example 1:**

**Input:** nums = [1,2,3,4,5], k = 3

**Output:** [9,2,4]

**Explanation:**

  * For `x = 0`, the possible operations include all possible ways to remove non-overlapping prefix/suffix that do not remove `nums[2] == 3`.
  * For `x = 1`, the possible operations are: 
    * Remove the empty prefix and the suffix `[2, 3, 4, 5]`. `nums` becomes `[1]`.
    * Remove the prefix `[1, 2, 3]` and the suffix `[5]`. `nums` becomes `[4]`.
  * For `x = 2`, the possible operations are: 
    * Remove the empty prefix and the suffix `[3, 4, 5]`. `nums` becomes `[1, 2]`.
    * Remove the prefix `[1]` and the suffix `[3, 4, 5]`. `nums` becomes `[2]`.
    * Remove the prefix `[1, 2, 3]` and the empty suffix. `nums` becomes `[4, 5]`.
    * Remove the prefix `[1, 2, 3, 4]` and the empty suffix. `nums` becomes `[5]`.



**Example 2:**

**Input:** nums = [1,2,4,8,16,32], k = 4

**Output:** [18,1,2,0]

**Explanation:**

  * For `x = 0`, the only operations that **do not** result in `x = 0` are: 
    * Remove the empty prefix and the suffix `[4, 8, 16, 32]`. `nums` becomes `[1, 2]`.
    * Remove the empty prefix and the suffix `[2, 4, 8, 16, 32]`. `nums` becomes `[1]`.
    * Remove the prefix `[1]` and the suffix `[4, 8, 16, 32]`. `nums` becomes `[2]`.
  * For `x = 1`, the only possible operation is: 
    * Remove the empty prefix and the suffix `[2, 4, 8, 16, 32]`. `nums` becomes `[1]`.
  * For `x = 2`, the possible operations are: 
    * Remove the empty prefix and the suffix `[4, 8, 16, 32]`. `nums` becomes `[1, 2]`.
    * Remove the prefix `[1]` and the suffix `[4, 8, 16, 32]`. `nums` becomes `[2]`.
  * For `x = 3`, there is no possible way to perform the operation.



**Example 3:**

**Input:** nums = [1,1,2,1,1], k = 2

**Output:** [9,6]

**Constraints:**

  * `1 <= nums[i] <= 10^9`
  * `1 <= nums.length <= 10^5`
  * `1 <= k <= 5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3524_FindXValueOfArrayI_Approach1_test.py`](../../../../../../test/python/dp/lc_3524_find_x_value_of_array_i/Solution3524_FindXValueOfArrayI_Approach1_test.py) · [`Solution3524_FindXValueOfArrayI_Approach2_test.py`](../../../../../../test/python/dp/lc_3524_find_x_value_of_array_i/Solution3524_FindXValueOfArrayI_Approach2_test.py) · [`Solution3524_FindXValueOfArrayI_Approach3_test.py`](../../../../../../test/python/dp/lc_3524_find_x_value_of_array_i/Solution3524_FindXValueOfArrayI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3524_FindXValueOfArrayI_Approach1.py`](./Solution3524_FindXValueOfArrayI_Approach1.py)

```python
class Solution3524_FindXValueOfArrayI_Approach1:
    def resultArray(self, nums: List[int], k: int) -> List[int]:
        n = len(nums)
        result = [0] * k
        # Initial state: no elements have been processed, so no non-empty subarray exists.
        dp = [0] * k

        for i in range(n):
            ndp = [0] * k  # Current state (rolling array).

            ndp[nums[i] % k] += 1

            for r in range(k):
                ndp[(r * nums[i]) % k] += dp[r]

            dp = ndp  # Update the state.

            # Accumulate the answer.
            for r in range(k):
                result[r] += dp[r]
        return result
```

### 🐍 Python 2: ᯓ★ Trust me it's not Hard! • (Take/Skip) DP Rec+Memo | FlowChart ⚡︎ • Easy Explanation!✈︎ — [`Solution3524_FindXValueOfArrayI_Approach2.py`](./Solution3524_FindXValueOfArrayI_Approach2.py)

#### 📝 Explanation

**[ᯓ★ Jump To Code!](#code)**

**⧉ Intuition**

- After removing a prefix and suffix, the remaining array is always a **contiguous subarray**.

So the problem becomes:
> Count every subarray according to its product `% k`.

- Since `k <= 5`, we can keep track of only the **product remainder** instead of the actual (potentially huge) product.

**⧉ FlowChar**

**⧉ Approach : Step by Step!**

*The steps below follow the code from top to bottom.*

**Step 1 : Try every target remainder**
- Run the whole process once per remainder `req` (`0` to `k-1`)
- Store each result in `res[req]`

**Step 2 : The DP state**

**Step 3 : The sentinel: `prevProd == k`**
- `prevProd = k` means *"no subarray started yet"*
- It's just a flag value outside the normal `0..k-1` range

**Step 4 : Two choices at every index**
- **Skip `nums[i]`** → only allowed if `prevProd == k` (nothing started) lets the start point move later
- **Take `nums[i]`** → always allowed  starts a new subarray, or extends the current one

**Step 5 : Updating the running product**

- Numbers were pre-reduced (`nums[i] %= k`), so `curProd` always stays a small remainder  never a huge product

**Step 6 : Checking for a match**

- Every time `curProd == req`, one valid subarray ending *here* is found

**Step 7 : Forced continuation**
- After taking `nums[i]`, recursion moves to `solve(i+1, curProd, ...)`
- This automatically walks through every ending point — no explicit end-loop needed

**Step 8 : Why every subarray gets counted**
- Fixed start `s` → forced continuation covers `[s,s]`, `[s,s+1]`, . . . . , `[s,n-1]`
- The "skip" branch (only before starting) is what tries **every possible start** `0..n-1`
- No double-counting: skip and take are never both active at the same state

---
**ᯓ★ Complexity**

**Time complexity:**

**Space complexity:**

Since `k <= 5`, this is easily manageable.

---

***If you found this article helpful!***

***follow for more HighQuality articles!***

_Explanation source: [original post](https://leetcode.com/problems/find-x-value-of-array-i/solutions/8532311/)_

```python
class Solution3524_FindXValueOfArrayI_Approach2:
    def resultArray(self, nums, k):
        n = len(nums)
        nums = [x % k for x in nums]
        res = [0] * k

        for req in range(k):
            dp = {}

            def solve(i, prevProd):
                if i >= n:
                    return 0
                if (i, prevProd) in dp:
                    return dp[(i, prevProd)]

                skip = 0
                take = 0

                # Skip current element (only if no subarray started yet)
                if prevProd == k:
                    skip = solve(i + 1, k)

                # Take current element
                if prevProd == k:
                    curProd = nums[i]
                else:
                    curProd = (prevProd * nums[i]) % k

                take += 1 if curProd == req else 0
                take += solve(i + 1, curProd)

                dp[(i, prevProd)] = take + skip
                return dp[(i, prevProd)]

            res[req] = solve(0, k)

        return res
```

### 🐍 Python 3: God is Great 470 — [`Solution3524_FindXValueOfArrayI_Approach3.py`](./Solution3524_FindXValueOfArrayI_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/find-x-value-of-array-i/solutions/8532293/)_

```python
class Solution3524_FindXValueOfArrayI_Approach3:
    def resultArray(self, nums: List[int], k: int) -> List[int]:

        n = len(nums)

        if k == 1:
            return [n * (n + 1)//2]

        nums = [num% k for num in nums]

        if k == 2:

            grps = groupby(nums)
            cnts = [len(list(grp)) for key, grp in grps if key != 0]
            odds = sum(c*(c+1) for c in cnts)//2
            return [(n * (n + 1))//2 - odds, odds]

        res, ctr, prvCtr = [0] * k, [0] * k, [0] * k

        for num in nums:  # for k = 3, 4, 5
            ctr[num]+= 1

            for i in range(k):
                ctr[(num * i) % k] += prvCtr[i]

            for i in range(k):
                res[i] += ctr[i]

            prvCtr, ctr = ctr, [0] * k 

        return res
```
