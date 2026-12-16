[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3024 — Type of Triangle (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` of size `3` which can form the sides of a triangle.

  * A triangle is called **equilateral** if it has all sides of equal length.
  * A triangle is called **isosceles** if it has exactly two sides of equal length.
  * A triangle is called **scalene** if all its sides are of different lengths.



Return _a string representing_ _the type of triangle that can be formed_ _or_`"none"`_if it**cannot** form a triangle._

**Example 1:**
    
    
    **Input:** nums = [3,3,3]
    **Output:** "equilateral"
    **Explanation:** Since all the sides are of equal length, therefore, it will form an equilateral triangle.
    

**Example 2:**
    
    
    **Input:** nums = [3,4,5]
    **Output:** "scalene"
    **Explanation:** 
    nums[0] + nums[1] = 3 + 4 = 7, which is greater than nums[2] = 5.
    nums[0] + nums[2] = 3 + 5 = 8, which is greater than nums[1] = 4.
    nums[1] + nums[2] = 4 + 5 = 9, which is greater than nums[0] = 3. 
    Since the sum of the two sides is greater than the third side for all three cases, therefore, it can form a triangle.
    As all the sides are of different lengths, it will form a scalene triangle.
    

**Constraints:**

  * `nums.length == 3`
  * `1 <= nums[i] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3024_TypeOfTriangle_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3024_type_of_triangle/Solution3024_TypeOfTriangle_Approach1_test.py) · [`Solution3024_TypeOfTriangle_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3024_type_of_triangle/Solution3024_TypeOfTriangle_Approach2_test.py) · [`Solution3024_TypeOfTriangle_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3024_type_of_triangle/Solution3024_TypeOfTriangle_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3024_TypeOfTriangle_Approach1.py`](./Solution3024_TypeOfTriangle_Approach1.py)

```python
class Solution3024_TypeOfTriangle_Approach1:
    def triangleType(self, nums: List[int]) -> str:
        nums.sort()
        if nums[0] + nums[1] <= nums[2]:
            return "none"
        elif nums[0] == nums[2]:
            return "equilateral"
        elif nums[0] == nums[1] or nums[1] == nums[2]:
            return "isosceles"
        else:
            return "scalene"
```

### 🐍 Python 2: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART — [`Solution3024_TypeOfTriangle_Approach2.py`](./Solution3024_TypeOfTriangle_Approach2.py)

#### 📝 Explanation

-----
-----

**🧠 **Intuition**

To determine the type of triangle from side lengths, we rely on two foundational geometric rules:

1. The **Triangle Inequality Theorem**: For three sides to form a triangle, the sum of the lengths of any two sides must be greater than the length of the remaining side.
2. **Triangle classification by sides**:

   * **Equilateral**: All three sides are equal.
   * **Isosceles**: Exactly two sides are equal.
   * **Scalene**: All three sides are different.

---

**🧭 **Approach**

1. **Validate Triangle**: First, check whether the input side lengths can form a triangle using the `_isTriangle` method.
2. **Classify Triangle**:

   * If valid, check if all sides are equal using `isEquilateral`.
   * If not, check if any two sides are equal using `isIsoscales`.
   * If none are equal, it’s a `scalene` triangle.
3. If the triangle condition fails, return `"none"`.

---

**⏱️ **Complexity**

* **Time Complexity:**
  $O(1)$
  All operations involve a constant number of comparisons.

* **Space Complexity:**
  $O(1)$
  No additional space is used beyond fixed-size variables.

---

**✅ **Code**

---

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/type-of-triangle/solutions/6758324/)_

```python
class Solution3024_TypeOfTriangle_Approach2:
    def triangleType(self, nums):
        if not self._is_triangle(nums):
            return "none"
        if self.is_equilateral(nums):
            return "equilateral"
        if self.is_isosceles(nums):
            return "isosceles"
        return "scalene"

    def _is_triangle(self, nums):
        return (nums[0] + nums[1] > nums[2] and
                nums[0] + nums[2] > nums[1] and
                nums[1] + nums[2] > nums[0])

    def is_equilateral(self, nums):
        return nums[0] == nums[1] == nums[2]

    def is_isosceles(self, nums):
        return nums[0] == nums[1] or nums[1] == nums[2] or nums[0] == nums[2]
```

### 🐍 Python 3: Use nth_element to sort|C/C++/Py3 beats 100% — [`Solution3024_TypeOfTriangle_Approach3.py`](./Solution3024_TypeOfTriangle_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
There are only 3 elements, it can be sorted by using `nth_element` which puts into the chosen place the correct value & the number on the left are <= this value & the number on the right are >= this one.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. apply `nth_element(nums.begin(), nums.begin()+1, nums.end());`
2. Use conditional statements as follows:

3. Python code uses sort()
4. C solution builds all wheels what is needed.
5. Including `swap` function & sort by comparing & swap.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(3)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code||C, C++ Py3 0ms**

**nth_elements is very handy, can be used to solve other LC questions**

[[2706. Buy Two Chocolates](https://leetcode.com/problems/buy-two-chocolates/solutions/4427254/1-line-python-vs-c-1-loop-4-approaches-3-ms-beats-98-75/) Please turn on English subtitle if necessary]

_Explanation source: [original post](https://leetcode.com/problems/type-of-triangle/solutions/6757498/)_

```python
class Solution3024_TypeOfTriangle_Approach3:
    def triangleType(self, nums: List[int]) -> str:
        nums.sort()
        if nums[2]>=nums[0]+nums[1]: return "none"
        if nums[0]==nums[2]: return "equilateral"
        if nums[0]==nums[1] or nums[1]==nums[2]: return "isosceles"
        return "scalene"
```
