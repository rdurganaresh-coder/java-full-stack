[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3576 — Transform Array to All Equal Elements (Python)

## 📖 Problem Statement

You are given an integer array `nums` of size `n` containing only `1` and `-1`, and an integer `k`.

You can perform the following operation at most `k` times:

  * Choose an index `i` (`0 <= i < n - 1`), and **multiply** both `nums[i]` and `nums[i + 1]` by `-1`.




**Note** that you can choose the same index `i` more than once in **different** operations.

Return `true` if it is possible to make all elements of the array **equal** after at most `k` operations, and `false` otherwise.

**Example 1:**

**Input:** nums = [1,-1,1,-1,1], k = 3

**Output:** true

**Explanation:**

We can make all elements in the array equal in 2 operations as follows:

  * Choose index `i = 1`, and multiply both `nums[1]` and `nums[2]` by -1. Now `nums = [1,1,-1,-1,1]`.
  * Choose index `i = 2`, and multiply both `nums[2]` and `nums[3]` by -1. Now `nums = [1,1,1,1,1]`.



**Example 2:**

**Input:** nums = [-1,-1,-1,1,1,1], k = 5

**Output:** false

**Explanation:**

It is not possible to make all array elements equal in at most 5 operations.

**Constraints:**

  * `1 <= n == nums.length <= 10^5`
  * `nums[i]` is either -1 or 1.
  * `1 <= k <= n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3576_TransformArrayToAllEqualElements_Approach1_test.py`](../../../../../../test/python/arrays/lc_3576_transform_array_to_all_equal_elements/Solution3576_TransformArrayToAllEqualElements_Approach1_test.py) · [`Solution3576_TransformArrayToAllEqualElements_Approach2_test.py`](../../../../../../test/python/arrays/lc_3576_transform_array_to_all_equal_elements/Solution3576_TransformArrayToAllEqualElements_Approach2_test.py) · [`Solution3576_TransformArrayToAllEqualElements_Approach3_test.py`](../../../../../../test/python/arrays/lc_3576_transform_array_to_all_equal_elements/Solution3576_TransformArrayToAllEqualElements_Approach3_test.py)

### 🐍 Python 1:  [Beats 98.04%🔥] | Easiest Solution and Code using Greedy🚀| Java, Python, C++, JavaScript  — [`Solution3576_TransformArrayToAllEqualElements_Approach1.py`](./Solution3576_TransformArrayToAllEqualElements_Approach1.py)

#### 📝 Explanation

**💡 Intuition**

We want to make all elements in the array equal to either `1` or `-1` using at most `k` operations.
In each operation, we can multiply an element and its next one by `-1`.
So we try both targets (`1` and `-1`) and simulate flipping operations greedily:
- Traverse the array and flip the current and next element if the current isn't equal to the target.
- Keep track of how many such flips we use.
If the last element is also not equal to the target, the transformation isn't possible.

---

**🛠️ Approach**

- Clone the original array to preserve the input.
- For both possible targets (1 and -1), simulate flipping from left to right.
- Each time a value doesn’t match the target, flip the current and the next value.
- If flips exceed `k` or the last element still isn't target, return false.
- If any direction works within the allowed `k`, return true.

---

**⏱️ Complexity**

- **Time complexity:** $$O(n)$$ — one pass per direction (two total).
- **Space complexity:** $$O(n)$$ — for array copy.

---

---

**✅ Code**

`

_Explanation source: [original post](https://leetcode.com/problems/transform-array-to-all-equal-elements/solutions/6823293/)_

```python
class Solution3576_TransformArrayToAllEqualElements_Approach1:
    def canMakeEqual(self, nums: List[int], k: int) -> bool:
        def check(nums, k, tar):
            arr = nums[:]
            count = 0
            for i in range(len(nums) - 1):
                if arr[i] != tar:
                    arr[i] *= -1
                    arr[i + 1] *= -1
                    count += 1
                    if count > k:
                        return False
            return arr[-1] == tar

        return check(nums, k, 1) or check(nums, k, -1)
```

### 🐍 Python 2: Easy 4-lines with Details — [`Solution3576_TransformArrayToAllEqualElements_Approach2.py`](./Solution3576_TransformArrayToAllEqualElements_Approach2.py)

#### 📝 Explanation

**✨ Summary**

- We attempt to unify the array to either `1` or `-1`.
- Only an even number of matching positions can be paired and flipped.
- The flip cost for each pair is the index difference.
- We check whether the total cost is ≤ `k`.

------

**✅ Core Idea**

We check if we can convert the entire array to all `1`s or all `-1`s.
If either is achievable using no more than `k` operations, the answer is `True`.

**🔍 Explanation of the Logic**

**1. Identify Matching Indices**

We find the indices where the array already has the desired value (`1` or `-1`).

**2. Must Have an Even Count**

The number of target-valued positions must be even.

**3. Pairwise Flip Cost**

We group matching indices into pairs:
`(i₀, i₁), (i₂, i₃), ...`

For each pair `(i, j)`, the **minimum number of operations** needed to fix them is `j - i`.
The sum of these differences over all pairs gives the total operation cost.

If this total cost is less than or equal to `k`, then it's possible to make all values equal.

---

**🧪 Example**

For the array:

A = [1, -1, 1, -1, -1], k = 3

- Trying to convert all to `1`:
  - Matching indices: [0, 2] → even count ✅
  - Cost = 2 → within k ✅

- Trying to convert all to `-1`:
  - Matching indices: [1, 3, 4] → odd count ❌

Since converting to all `1`s is possible within `k`, the result is `True`.

---

**⚙️ Time and Space Complexity**

- **Time Complexity:** $O(n)$
- **Space Complexity:** $O(n)$

---

_Explanation source: [original post](https://leetcode.com/problems/transform-array-to-all-equal-elements/solutions/6823543/)_

```python
class Solution3576_TransformArrayToAllEqualElements_Approach2:
    def canMakeEqual(self, A: List[int], k: int) -> bool:
        def test(v):
            ind = [i for i, a in enumerate(A) if a == v]
            return len(ind) % 2 == 0 and sum(ind[1::2]) - sum(ind[::2]) <= k
        return test(1) or test(-1)
```

### 🐍 Python 3: 🙂 Hashmap — [`Solution3576_TransformArrayToAllEqualElements_Approach3.py`](./Solution3576_TransformArrayToAllEqualElements_Approach3.py)

#### 📝 Explanation

**Intuition**

- We can change the array to be all 1's by looking for pairs of -1 and setting them to 1. The number of transformations needed would be the distance between the two pairs. Once we flip the signs, we can look for more -1 pairs.

    <details>
    <summary>Example:</summary>
    [-1,1,1,1,-1]
    <br/>
    in this case we find the first -1, and need to swap it right 3 times
    <br/>
    [1,1,1,-1,-1]
    <br/>
    and now we can flip both -1 to 1.
    <br/>
    In total, this is the same as rightIdx - leftIdx = 4 - 0 = 4 transformations.
<br/>
    </details>

- Likewise we can change the array to all -1's by looking for pairs of 1 and setting them to -1.
- We also need to have an even number of 1's in order to make them all -1's, or an even number of -1's to make them all 1's.
    <details>
        <summary>Example:</summary>
    [1,-1,1]
    </br>
    2
    </br>
    We CAN make the 1's into -1 by swapping them, but we can't make the -1 into 1.
    </details>

**Complexity**

- Time complexity: O(N)
Iterate nums three times:
    - Updating valToCount
    - Computing total distance for each (-1,-1) pair
    - Computing total distance for each (1,1) pair
- Space complexity: O(1)
valToCount has only two values (-1 and 1) as keys.

_Explanation source: [original post](https://leetcode.com/problems/transform-array-to-all-equal-elements/solutions/6822108/)_

```python
class Solution3576_TransformArrayToAllEqualElements_Approach3:
    def canMakeEqual(self, nums: List[int], k: int) -> bool:
        N = len(nums)
        valToCount = Counter(nums)

        # Try to make all values in nums equal to val
        def canWeMakeAllVal(val):
            if val in valToCount:
                if valToCount[val] == N:
                    # Edge case: all values are equal already
                    return True

                if (valToCount[val] % 2 == 0):
                    # Must have even # of val to do the following.
                    # Find the distance between all (val, val) pairs (once for each new val we see)
                    transforms = 0
                    dist = 0
                    pending = False # Has a pending val that we need to pair up with
                    for num in nums:
                        if num == val:
                            if not pending:
                                pending = True
                            else:
                                # Found the other val to make a pair
                                transforms += dist
                                dist = 0
                                pending = False

                        if pending:
                            dist += 1

                    if transforms <= k:
                        return True

        # Try to make all values -1
        if canWeMakeAllVal(-1): return True
        # Try to make all values 1
        if canWeMakeAllVal(1): return True

        return False
```
