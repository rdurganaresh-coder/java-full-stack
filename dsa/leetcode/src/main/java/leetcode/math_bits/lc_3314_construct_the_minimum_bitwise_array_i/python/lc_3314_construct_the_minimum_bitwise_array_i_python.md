[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3314 — Construct the Minimum Bitwise Array I (Python)

## 📖 Problem Statement

You are given an array `nums` consisting of `n` prime integers.

You need to construct an array `ans` of length `n`, such that, for each index `i`, the bitwise `OR` of `ans[i]` and `ans[i] + 1` is equal to `nums[i]`, i.e. `ans[i] OR (ans[i] + 1) == nums[i]`.

Additionally, you must **minimize** each value of `ans[i]` in the resulting array.

If it is _not possible_ to find such a value for `ans[i]` that satisfies the **condition** , then set `ans[i] = -1`.

**Example 1:**

**Input:** nums = [2,3,5,7]

**Output:** [-1,1,4,3]

**Explanation:**

  * For `i = 0`, as there is no value for `ans[0]` that satisfies `ans[0] OR (ans[0] + 1) = 2`, so `ans[0] = -1`.
  * For `i = 1`, the smallest `ans[1]` that satisfies `ans[1] OR (ans[1] + 1) = 3` is `1`, because `1 OR (1 + 1) = 3`.
  * For `i = 2`, the smallest `ans[2]` that satisfies `ans[2] OR (ans[2] + 1) = 5` is `4`, because `4 OR (4 + 1) = 5`.
  * For `i = 3`, the smallest `ans[3]` that satisfies `ans[3] OR (ans[3] + 1) = 7` is `3`, because `3 OR (3 + 1) = 7`.



**Example 2:**

**Input:** nums = [11,13,31]

**Output:** [9,12,15]

**Explanation:**

  * For `i = 0`, the smallest `ans[0]` that satisfies `ans[0] OR (ans[0] + 1) = 11` is `9`, because `9 OR (9 + 1) = 11`.
  * For `i = 1`, the smallest `ans[1]` that satisfies `ans[1] OR (ans[1] + 1) = 13` is `12`, because `12 OR (12 + 1) = 13`.
  * For `i = 2`, the smallest `ans[2]` that satisfies `ans[2] OR (ans[2] + 1) = 31` is `15`, because `15 OR (15 + 1) = 31`.



**Constraints:**

  * `1 <= nums.length <= 100`
  * `2 <= nums[i] <= 1000`
  * `nums[i]` is a prime number.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3314_ConstructTheMinimumBitwiseArrayI_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3314_construct_the_minimum_bitwise_array_i/Solution3314_ConstructTheMinimumBitwiseArrayI_Approach1_test.py) · [`Solution3314_ConstructTheMinimumBitwiseArrayI_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3314_construct_the_minimum_bitwise_array_i/Solution3314_ConstructTheMinimumBitwiseArrayI_Approach2_test.py) · [`Solution3314_ConstructTheMinimumBitwiseArrayI_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3314_construct_the_minimum_bitwise_array_i/Solution3314_ConstructTheMinimumBitwiseArrayI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3314_ConstructTheMinimumBitwiseArrayI_Approach1.py`](./Solution3314_ConstructTheMinimumBitwiseArrayI_Approach1.py)

```python
class Solution3314_ConstructTheMinimumBitwiseArrayI_Approach1:
    def minBitwiseArray(self, nums: List[int]) -> List[int]:
        result = []
        for num in nums:
            original = num
            candidate = -1
            for j in range(1, original):
                if (j | (j + 1)) == original:
                    candidate = j
                    break
            result.append(candidate)
        return result
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3314_ConstructTheMinimumBitwiseArrayI_Approach2.py`](./Solution3314_ConstructTheMinimumBitwiseArrayI_Approach2.py)

```python
class Solution3314_ConstructTheMinimumBitwiseArrayI_Approach2:
    def minBitwiseArray(self, nums: List[int]) -> List[int]:
        for i in range(len(nums)):
            res = -1
            d = 1
            while (nums[i] & d) != 0:
                res = nums[i] - d
                d <<= 1
            nums[i] = res
        return nums
```

### 🐍 Python 3: B K's Solution(100% Beats🚀|| Single Loop🎯|| Bitwise Magic Tricks😎) — [`Solution3314_ConstructTheMinimumBitwiseArrayI_Approach3.py`](./Solution3314_ConstructTheMinimumBitwiseArrayI_Approach3.py)

#### 📝 Explanation

**[3315. Construct the Minimum Bitwise Array II](https://leetcode.com/problems/construct-the-minimum-bitwise-array-ii/solutions/7511147/b-ks-solution100-beats-bitwise-magic-tri-p52o/)**

**Intuition**

`ans[i] OR (ans[i] + 1) == nums[i]`
`ans[i]` and `ans[i] + 1` are **one odd and one even**.
`nums[i]` is an **odd**.
**From Constraints**

**`Here 2 is the only even number in nums[i]`**
**Approach**

**1101 || (1101 + 1) = 1111**
The change is the rightmost 0 to 1.

For each n in array nums,
find the rightmost 0,
and set the next bit from 1 to 0.

`n + 1` will filp the suffix -> 1 to suffix -> 0,
and flip the rightmost 0 to 1.
`n & -n` is the trick to get the rightmost 1.

**Complexity**

- Time complexity:
**O(n)**

- Space complexity:
**O(n)**

_Explanation source: [original post](https://leetcode.com/problems/construct-the-minimum-bitwise-array-i/solutions/7508399/)_

```python
class Solution3314_ConstructTheMinimumBitwiseArrayI_Approach3:
    def minBitwiseArray(self, nums: List[int]) -> List[int]:
        ans = []
        for n in nums:
            if n != 2:
                ans.append(n - ((n + 1) & (-n - 1)) // 2)
            else:
                ans.append(-1)
        return ans
```
