[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1470 — Shuffle the Array (Python)

## 📖 Problem Statement

Given the array `nums` consisting of `2n` elements in the form `[x_1,x_2,...,x_n,y_1,y_2,...,y_n]`.

_Return the array in the form_ `[x_1,y_1,x_2,y_2,...,x_n,y_n]`.

**Example 1:**
    
    

    **Input:** nums = [2,5,1,3,4,7], n = 3

    **Output:** [2,3,5,4,1,7] 

    **Explanation:** Since x_1=2, x_2=5, x_3=1, y_1=3, y_2=4, y_3=7 then the answer is [2,3,5,4,1,7].

    

**Example 2:**
    
    

    **Input:** nums = [1,2,3,4,4,3,2,1], n = 4

    **Output:** [1,4,2,3,3,2,4,1]

    

**Example 3:**
    
    

    **Input:** nums = [1,1,2,2], n = 2

    **Output:** [1,2,1,2]

    

**Constraints:**

  * `1 <= n <= 500`
  * `nums.length == 2n`
  * `1 <= nums[i] <= 10^3`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1470_ShuffleTheArray_test.py`](../../../../../../test/python/arrays/lc_1470_shuffle_the_array/Solution1470_ShuffleTheArray_test.py)

### 🐍 Python 1: [Beats 100%🔥] | Easy Explanation🚀 | Java, C++, Python, JavaScript — [`Solution1470_ShuffleTheArray.py`](./Solution1470_ShuffleTheArray.py)

#### 📝 Explanation

**🧠 Intuition**

The problem provides an array of size  in the form  and asks us to return it in the shuffled format .

The core observation is the mapping of indices from the original array to the new array. In the shuffled array:

* Elements at **even indices** () come from the first half of the original array ( elements).
* Elements at **odd indices** () come from the second half of the original array ( elements).

---

**🚀 Approach**

1. **Initialize:** Create a new array `ans` of the same length as `nums`.
2. **Iterate:** Loop through the indices  from  to .
3. **Even Index Logic:** If  is even (), the element should be . In 0-based indexing, this corresponds to `nums[i / 2]`.
4. **Odd Index Logic:** If  is odd (), the element should be . To jump to the second half of the original array, we use the formula `nums[n + i / 2]`.
* *Note:* The user's code uses `(nums.length + i) / 2`, which is mathematically equivalent to `n + i / 2` for integer division of odd .

5. **Return:** Return the populated `ans` array.

**⚙️ Dry Run**

**Input:** `nums = [2, 5, 1, 3, 4, 7], n = 3`

*  (Even): `ans[0] = nums[0/2] = nums[0] = 2`
*  (Odd): `ans[1] = nums[(6+1)/2] = nums[3] = 3`
*  (Even): `ans[2] = nums[2/2] = nums[1] = 5`
*  (Odd): `ans[3] = nums[(6+3)/2] = nums[4] = 4`
*  (Even): `ans[4] = nums[4/2] = nums[2] = 1`
*  (Odd): `ans[5] = nums[(6+5)/2] = nums[5] = 7`
**Result:** `[2, 3, 5, 4, 1, 7]`

---

**📈 Complexity**

* **Time complexity:** *`O(N)`* — We traverse the array of length  exactly once.
* **Space complexity:** *`O(N)`* — We use a results array to store the shuffled elements. (If we don't count the output array, it's ).

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/shuffle-the-array/solutions/7528370/)_

```python
class Solution1470_ShuffleTheArray:
    def shuffle(self, nums: List[int], n: int) -> List[int]:
        ans = [0] * (2 * n)
        for i in range(2 * n):
            if i % 2 == 0:
                ans[i] = nums[i // 2]
            else:
                ans[i] = nums[n + i // 2]
        return ans
```
