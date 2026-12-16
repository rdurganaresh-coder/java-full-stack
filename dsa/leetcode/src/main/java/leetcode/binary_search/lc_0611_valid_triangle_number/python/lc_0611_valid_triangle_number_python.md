[← Back to Binary Search](../../README.md)

# 🧩 #611 — Valid Triangle Number (Python)

## 📖 Problem Statement

Given an integer array `nums`, return _the number of triplets chosen from the array that can make triangles if we take them as side lengths of a triangle_.

**Example 1:**
    
    
    **Input:** nums = [2,2,3,4]
    **Output:** 3
    **Explanation:** Valid combinations are: 
    2,3,4 (using the first 2)
    2,3,4 (using the second 2)
    2,2,3
    

**Example 2:**
    
    
    **Input:** nums = [4,2,3,4]
    **Output:** 4
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `0 <= nums[i] <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0611_ValidTriangleNumber_Approach1_test.py`](../../../../../../test/python/binary_search/lc_0611_valid_triangle_number/Solution0611_ValidTriangleNumber_Approach1_test.py) · [`Solution0611_ValidTriangleNumber_Approach2_test.py`](../../../../../../test/python/binary_search/lc_0611_valid_triangle_number/Solution0611_ValidTriangleNumber_Approach2_test.py) · [`Solution0611_ValidTriangleNumber_Approach3_test.py`](../../../../../../test/python/binary_search/lc_0611_valid_triangle_number/Solution0611_ValidTriangleNumber_Approach3_test.py)

### 🐍 Python 1: Simple Solution | Beats 100 % | Simple Trick || JAVA,C++,PYTHON — [`Solution0611_ValidTriangleNumber_Approach1.py`](./Solution0611_ValidTriangleNumber_Approach1.py)

#### 📝 Explanation

**Intuition**

To form a triangle with three sides `a, b, c`, the rule is:
`a + b > c` (assuming `a ≤ b ≤ c`).

If we sort the array, the largest element of the triplet will always be at the end.
So, for each index `i` (largest side), we can use two pointers to find how many pairs `(left, right)` satisfy the condition.

**Approach**

1. Sort the array.
2. Fix the largest side at index `i` (from `n-1` to `0`).
3. Use two pointers:
   - `left = 0`, `right = i-1`.
   - If `nums[left] + nums[right] > nums[i]`:
     then all pairs from `left ... right-1` are valid.
     So, add `(right - left)` to count and move `right--`.
   - Otherwise, move `left++`.
4. Return the total count.

**Complexity**

- **Time Complexity:** `O(n^2)`
- **Space Complexity:** `O(1)`

**Code (Java, C++, Python)**

_Explanation source: [original post](https://leetcode.com/problems/valid-triangle-number/solutions/7224465/)_

```python
class Solution0611_ValidTriangleNumber_Approach1:
    def triangleNumber(self, nums: List[int]) -> int:
        nums.sort()
        n = len(nums)
        count = 0

        for i in range(n - 1, -1, -1):
            left, right = 0, i - 1
            while left < right:
                if nums[left] + nums[right] > nums[i]:
                    count += right - left
                    right -= 1
                else:
                    left += 1
        return count
```

### 🐍 Python 2: Simple Solution  — [`Solution0611_ValidTriangleNumber_Approach2.py`](./Solution0611_ValidTriangleNumber_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/valid-triangle-number/solutions/7224572/)_

```python
class Solution0611_ValidTriangleNumber_Approach2:
    def triangleNumber(self, T: List[int]) -> int:
    	L, t, _ = len(T), 0, T.sort()
    	for i in range(L-2):
    		k = i + 2
    		for j in range(i+1,L-1):
    			M = T[i] + T[j] - 1
    			if M < T[j]: continue
    			k = bisect.bisect_right(T, M, k)
    			t += min(k, L) - (j + 1)
    	return t
```

### 🐍 Python 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART — [`Solution0611_ValidTriangleNumber_Approach3.py`](./Solution0611_ValidTriangleNumber_Approach3.py)

#### 📝 Explanation

`Submitted Langugaed: Dart`

----
-----

---

**Intuition**

The triangle inequality theorem states that for three sides to form a valid triangle, the sum of the two smaller sides must be greater than the largest side.
If we sort the array of side lengths, this condition becomes easier to check. Then for each possible largest side, we just need to count how many pairs of smaller sides can satisfy the condition.

---

**Approach**

1. **Sort the array** of side lengths in non-decreasing order.
2. Iterate backward through the array, fixing one side as the **largest side** (`sides[longest]`).
3. Use a **two-pointer technique**:

   * Initialize `left = 0` and `right = longest - 1`.
   * If `sides[left] + sides[right] > sides[longest]`, then all pairs from `left` to `right-1` with `right` are valid. Add `(right - left)` to the count and move `right` leftward.
   * Otherwise, increment `left` to increase the sum.
4. Continue until all possible triplets are checked.
5. Return the total number of valid triangles.

---

**Complexity**

* **Time Complexity:**
  Sorting takes **O(n log n)**.
  The two-pointer scan for each `longest` runs in **O(n²)** in the worst case.
  Overall: **O(n²)**.

* **Space Complexity:**
  We only use a few extra variables aside from the input list.
  Overall: **O(1)** (in-place).

---

_Explanation source: [original post](https://leetcode.com/problems/valid-triangle-number/solutions/7224803/)_

```python
class Solution0611_ValidTriangleNumber_Approach3:
    def triangleNumber(self, sides: list[int]) -> int:
        sides.sort()
        n = len(sides)
        totalTriangles = 0

        for longest in range(n - 1, 1, -1):
            left, right = 0, longest - 1
            while left < right:
                if sides[left] + sides[right] > sides[longest]:
                    totalTriangles += (right - left)
                    right -= 1
                else:
                    left += 1

        return totalTriangles
```
