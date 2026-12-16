[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #932 — Beautiful Array (Python)

## 📖 Problem Statement

An array `nums` of length `n` is **beautiful** if:

  * `nums` is a permutation of the integers in the range `[1, n]`.
  * For every `0 <= i < j < n`, there is no index `k` with `i < k < j` where `2 * nums[k] == nums[i] + nums[j]`.



Given the integer `n`, return _any**beautiful** array _`nums` _of length_`n`. There will be at least one valid answer for the given `n`.

**Example 1:**
    
    
    **Input:** n = 4
    **Output:** [2,1,4,3]
    

**Example 2:**
    
    
    **Input:** n = 5
    **Output:** [3,1,2,5,4]
    

**Constraints:**

  * `1 <= n <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0932_BeautifulArray_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0932_beautiful_array/Solution0932_BeautifulArray_Approach1_test.py) · [`Solution0932_BeautifulArray_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0932_beautiful_array/Solution0932_BeautifulArray_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0932_BeautifulArray_Approach1.py`](./Solution0932_BeautifulArray_Approach1.py)

```python
class Solution0932_BeautifulArray_Approach1:
    def beautifulArray(self, N):
        memo = {1: [1]}
        def f(N):
            if N not in memo:
                odds = f((N+1)/2)
                evens = f(N/2)
                memo[N] = [2*x-1 for x in odds] + [2*x for x in evens]
            return memo[N]
        return f(N)
```

### 🐍 Python 2: Beats 100% 🔥 Divide & Conquer Approach! [Java, C++, JavaScript, Python] — [`Solution0932_BeautifulArray_Approach2.py`](./Solution0932_BeautifulArray_Approach2.py)

#### 📝 Explanation

**Intuition**

The problem asks us to construct a **beautiful array** of size `n`.
An array is called **beautiful** if for every pair `i < j`, there is **no index `k`** such that:

**nums[k] * 2 = nums[i] + nums[j]**

In simple words, **no element should be the average of two other elements**.

Instead of checking this condition for every possible triple (which would be very slow), we can **build the array in a clever way so that this condition is automatically satisfied**.

A key observation is:

If an array `A` is beautiful, then the following arrays are also beautiful:

* **Odd transformation:** `2 * A[i] - 1`
* **Even transformation:** `2 * A[i]`

Why does this help?

* The **odd transformation** produces only odd numbers.
* The **even transformation** produces only even numbers.

Since an **odd number cannot be the average of two even numbers and vice versa**, combining these two groups preserves the beautiful property.

---

**Approach**

We solve the problem using **Divide and Conquer with recursion**.

**Step 1: Base Case**

If `n == 1`, the only beautiful array possible is:

---

**Step 2: Divide the Problem**

We divide the array into two parts:

1. **Odd part**
2. **Even part**

Sizes:

We recursively generate beautiful arrays for these sizes:

---

**Step 3: Transform the Values**

Now we transform the values to ensure one group contains **only odd numbers** and the other contains **only even numbers**.

For the **odd group**:

For the **even group**:

Now:

* `left` contains odd numbers
* `right` contains even numbers

---

**Step 4: Merge the Arrays**

Finally, we combine both arrays:

This ensures the final array:

* contains all numbers from `1` to `n`
* maintains the **beautiful array property**

---

**Example (n = 5)**

Recursively we build:

Transform:

Final beautiful array:

This satisfies the condition that **no element is the average of two others**.

---

**Complexity**

**Time complexity**

$$O(n \log n)$$

Each recursive call splits the problem roughly in half, and we perform `O(n)` work to transform and merge the arrays.

---

**Space complexity**

$$O(n)$$

Additional space is used to store the resulting arrays and recursion stack.

---

_Explanation source: [original post](https://leetcode.com/problems/beautiful-array/solutions/7634097/)_

```python
class Solution0932_BeautifulArray_Approach2:
    def beautifulArray(self, n: int):
        if n == 1:
            return [1]

        left = self.beautifulArray((n + 1) // 2)  # odd part
        right = self.beautifulArray(n // 2)       # even part

        left = [2 * x - 1 for x in left]
        right = [2 * x for x in right]

        return left + right
```
