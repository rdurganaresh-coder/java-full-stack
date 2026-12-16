[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1929 — Concatenation of Array (Python)

## 📖 Problem Statement

Given an integer array `nums` of length `n`, you want to create an array `ans` of length `2n` where `ans[i] == nums[i]` and `ans[i + n] == nums[i]` for `0 <= i < n` (**0-indexed**).

Specifically, `ans` is the **concatenation** of two `nums` arrays.

Return _the array_`ans`.

**Example 1:**
    
    
    **Input:** nums = [1,2,1]
    **Output:** [1,2,1,1,2,1]
    **Explanation:** The array ans is formed as follows:
    - ans = [nums[0],nums[1],nums[2],nums[0],nums[1],nums[2]]
    - ans = [1,2,1,1,2,1]

**Example 2:**
    
    
    **Input:** nums = [1,3,2,1]
    **Output:** [1,3,2,1,1,3,2,1]
    **Explanation:** The array ans is formed as follows:
    - ans = [nums[0],nums[1],nums[2],nums[3],nums[0],nums[1],nums[2],nums[3]]
    - ans = [1,3,2,1,1,3,2,1]
    

**Constraints:**

  * `n == nums.length`
  * `1 <= n <= 1000`
  * `1 <= nums[i] <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1929_ConcatenationOfArray_Approach1_test.py`](../../../../../../test/python/arrays/lc_1929_concatenation_of_array/Solution1929_ConcatenationOfArray_Approach1_test.py) · [`Solution1929_ConcatenationOfArray_Approach2_test.py`](../../../../../../test/python/arrays/lc_1929_concatenation_of_array/Solution1929_ConcatenationOfArray_Approach2_test.py) · [`Solution1929_ConcatenationOfArray_Approach3_test.py`](../../../../../../test/python/arrays/lc_1929_concatenation_of_array/Solution1929_ConcatenationOfArray_Approach3_test.py)

### 🐍 Python 1: 🚀 Best Optimal Solution | Easy Solution | Java | C++ | Python | JavaScript  — [`Solution1929_ConcatenationOfArray_Approach1.py`](./Solution1929_ConcatenationOfArray_Approach1.py)

#### 📝 Explanation

**🧠 Intuition**

We are given an array `nums`.

We need to create a new array:

That means:

---

**Example**

Result:

---

**⚙️ Approach (Using Modulo)**

**Key Idea**

We create a new array of size:

Now we need to fill it:

---

**🔥 Why `%` Works?**

---

**Example**

Loop:

Final:

---

**🔄 Algorithm**

1️⃣ Create new array:

2️⃣ Loop:

3️⃣ Fill:

---

**⏱️ Complexity Analysis**

**Time Complexity**

---

**Space Complexity**

(New array of size 2n)

---

**💻 Code**

---

**✅ Key Idea**

Use modulo:

to **repeat array indexing** and simulate concatenation efficiently.

_Explanation source: [original post](https://leetcode.com/problems/concatenation-of-array/solutions/7703094/)_

```python
class Solution1929_ConcatenationOfArray_Approach1:
    def getConcatenation(self, nums):

        n = len(nums)
        ans = [0] * (2 * n)

        for i in range(2 * n):
            ans[i] = nums[i % n]

        return ans
```

### 🐍 Python 2: ⚡2 CLEAN SOLUTIONS🗝️| ✅language specific sol⏳ & universally implementable sol🌌)| BEATS 💯 — [`Solution1929_ConcatenationOfArray_Approach2.py`](./Solution1929_ConcatenationOfArray_Approach2.py)

#### 📝 Explanation

**Complexity**

- Time Complexity: `O(log x)`
- Space Complexity: `O(1)`

**WITHOUT USING LANGUAGE SPECIFIC FUCNTIONS**

_Explanation source: [original post](https://leetcode.com/problems/concatenation-of-array/solutions/6300687/)_

```python
class Solution1929_ConcatenationOfArray_Approach2:
    def getConcatenation(self, nums: List[int]) -> List[int]:
        nums.extend(nums)
        return nums
```

### 🐍 Python 3: Simple & Clean ✨ | One-Liner Py, JS, Dart🔥 | Beats 💯% | Easy Explanation 📘 | Beginner Friendly 🌱 — [`Solution1929_ConcatenationOfArray_Approach3.py`](./Solution1929_ConcatenationOfArray_Approach3.py)

#### 📝 Explanation

**Intuition**

This problem asks us to create a new array by concatenating the original array with itself. The result should contain all elements from the original array followed by all elements from the original array again. This is a straightforward array duplication task that doubles the length of the input.

**Approach**

We'll use Python's built-in list concatenation operator:
1. **Direct concatenation**: Use the `+` operator to join the array with itself
2. **Self-duplication**: `nums + nums` creates a new list containing all elements twice
3. **Order preservation**: The first half contains the original sequence, the second half repeats it
4. **Automatic sizing**: The result automatically has double the length of the input

This approach leverages Python's efficient list concatenation to solve the problem in a single operation.

**Complexity**

- Time complexity: $$O(n)$$
  Where n is the length of the input array, as we need to copy all elements to create the new array.

- Space complexity: $$O(n)$$
  We create a new array that's twice the size of the input array (2n elements total).

_Explanation source: [original post](https://leetcode.com/problems/concatenation-of-array/solutions/7189423/)_

```python
class Solution1929_ConcatenationOfArray_Approach3:
    def getConcatenation(self, nums: List[int]) -> List[int]:
        return nums + nums
```
