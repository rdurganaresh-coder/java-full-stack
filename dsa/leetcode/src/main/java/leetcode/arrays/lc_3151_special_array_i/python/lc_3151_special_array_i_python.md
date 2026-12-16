[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3151 — Special Array I (Python)

## 📖 Problem Statement

An array is considered **special** if the _parity_ of every pair of adjacent elements is different. In other words, one element in each pair **must** be even, and the other **must** be odd.

You are given an array of integers `nums`. Return `true` if `nums` is a **special** array, otherwise, return `false`.

**Example 1:**

**Input:** nums = [1]

**Output:** true

**Explanation:**

There is only one element. So the answer is `true`.

**Example 2:**

**Input:** nums = [2,1,4]

**Output:** true

**Explanation:**

There is only two pairs: `(2,1)` and `(1,4)`, and both of them contain numbers with different parity. So the answer is `true`.

**Example 3:**

**Input:** nums = [4,3,1,6]

**Output:** false

**Explanation:**

`nums[1]` and `nums[2]` are both odd. So the answer is `false`.

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3151_SpecialArrayI_Approach1_test.py`](../../../../../../test/python/arrays/lc_3151_special_array_i/Solution3151_SpecialArrayI_Approach1_test.py) · [`Solution3151_SpecialArrayI_Approach2_test.py`](../../../../../../test/python/arrays/lc_3151_special_array_i/Solution3151_SpecialArrayI_Approach2_test.py) · [`Solution3151_SpecialArrayI_Approach3_test.py`](../../../../../../test/python/arrays/lc_3151_special_array_i/Solution3151_SpecialArrayI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3151_SpecialArrayI_Approach1.py`](./Solution3151_SpecialArrayI_Approach1.py)

```python
class Solution3151_SpecialArrayI_Approach1:
    def isArraySpecial(self, nums):
        # Iterate through indexes 0 to n - 1
        for index in range(len(nums) - 1):

            # Compare the parities of the current and next number
            if nums[index] % 2 == nums[index + 1] % 2:

                # If the two adjacent numbers have the same parity, return False
                return False

        # Return True if no pair of adjacent numbers with the same parity are found
        return True
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3151_SpecialArrayI_Approach2.py`](./Solution3151_SpecialArrayI_Approach2.py)

```python
class Solution3151_SpecialArrayI_Approach2:
    def isArraySpecial(self, nums):
        # Iterate through indexes 0 to n - 1
        for index in range(len(nums) - 1):

            # Compare the parities using bitwise operations
            if ((nums[index] & 1) ^ (nums[index + 1] & 1)) == 0:

                # If the two adjacent numbers have the same parity, return False
                return False

        # Return True if no pair of adjacent numbers with the same parity are found
        return True
```

### 🐍 Python 3: 🔥Simple 1 Pass Parity 🔥 — [`Solution3151_SpecialArrayI_Approach3.py`](./Solution3151_SpecialArrayI_Approach3.py)

#### 📝 Explanation

**🔍 Intuition**

The problem requires us to determine whether an array is "special," meaning no two consecutive elements have the same parity (odd or even). The first thought is to iterate through the array and check if any two adjacent numbers share the same parity.

**💡 Approach**

1. Iterate through the array from index `0` to `n - 2`.
2. Check if the current element and the next element have the same parity using the modulus operator (`%`).
3. If we find two consecutive elements with the same parity, return `false`.
4. If we complete the loop without finding such a pair, return `true`.

**⏱️ Complexity**

- **Time Complexity:**
  - $$O(n)$$ since we traverse the array once.

- **Space Complexity:**
  - $$O(1)$$ since we only use a few integer variables.

**📝 Code**

_Explanation source: [original post](https://leetcode.com/problems/special-array-i/solutions/6354124/)_

```python
class Solution3151_SpecialArrayI_Approach3:
    def isArraySpecial(self, nums: list[int]) -> bool:
        for i in range(len(nums) - 1):
            if nums[i] % 2 == nums[i + 1] % 2:
                return False
        return True
```
