[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #453 — Minimum Moves to Equal Array Elements (Python)

## 📖 Problem Statement

You are given an integer array `nums` of size `n`.

Return the **minimum** number of moves required to make all array elements **equal**.

In one move, you must increment `n - 1` elements of the array by 1.

**Example 1:**
    
    
    **Input:** nums = [1,2,3]
    **Output:** 3
    **Explanation:** Only three moves are needed (remember each move increments two elements):
    [1,2,3]  =>  [2,3,3]  =>  [3,4,3]  =>  [4,4,4]
    

**Example 2:**
    
    
    **Input:** nums = [1,1,1]
    **Output:** 0
    

**Constraints:**

  * `n == nums.length`
  * `1 <= nums.length <= 10^5`
  * `-10^9 <= nums[i] <= 10^9`
  * The answer is guaranteed to fit in a **32-bit** integer.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0453_MinimumMovesToEqualArrayElements_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0453_minimum_moves_to_equal_array_elements/Solution0453_MinimumMovesToEqualArrayElements_Approach1_test.py) · [`Solution0453_MinimumMovesToEqualArrayElements_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0453_minimum_moves_to_equal_array_elements/Solution0453_MinimumMovesToEqualArrayElements_Approach2_test.py) · [`Solution0453_MinimumMovesToEqualArrayElements_Approach3_test.py`](../../../../../../test/python/math_bits/lc_0453_minimum_moves_to_equal_array_elements/Solution0453_MinimumMovesToEqualArrayElements_Approach3_test.py)

### 🐍 Python 1: ✅ Don’t Simulate, Solve min · n = sum | Closed Form | Beats 100% — [`Solution0453_MinimumMovesToEqualArrayElements_Approach1.py`](./Solution0453_MinimumMovesToEqualArrayElements_Approach1.py)

#### 📝 Explanation

**Leave out the .** Every move raises  of the  elements. To make them equal we have to close the gap between  and , and raising the  never shrinks it. So each move raises everything except the , and the  goes up by  every time.

**Equal means .** In any array , and the two are equal only when every element equals the . So we stop at the first move where .

**Track  and .** Let  and . Each move adds  to the  and  to the :

After  moves all elements same and we can solve  for :

Example 1: .

**Approach: add up the gaps**

 can reach , far beyond a 32-bit . But  is just the sum of the gaps , so the running total never exceeds the answer, which is guaranteed to fit in 32 bits. Python's integers never overflow.

**Complexity**

- Time: $$O(n)$$
- Space: $$O(1)$$

**Next Parts**

[Part II](https://leetcode.com/problems/minimum-moves-to-equal-array-elements-ii/solutions/8598028/all-you-need-is-the-median-proof-sort-on-a7a3/)
[Part III](https://leetcode.com/problems/minimum-moves-to-equal-array-elements-iii/solutions/8599506/last-stop-max-max-n-sum-closed-form-beat-icvs/)

_Explanation source: [original post](https://leetcode.com/problems/minimum-moves-to-equal-array-elements/solutions/8596552/)_

```python
class Solution0453_MinimumMovesToEqualArrayElements_Approach1:
    def minMoves(self, nums: List[int]) -> int:
        return sum(nums) - len(nums) * min(nums)
```

### 🐍 Python 2: God is Great 511 — [`Solution0453_MinimumMovesToEqualArrayElements_Approach2.py`](./Solution0453_MinimumMovesToEqualArrayElements_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/minimum-moves-to-equal-array-elements/solutions/8597558/)_

```python
class Solution0453_MinimumMovesToEqualArrayElements_Approach2:
    def minMoves(self, nums):
        min_element = min(nums)
        return sum(num - min_element for num in nums)
```

### 🐍 Python 3: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution0453_MinimumMovesToEqualArrayElements_Approach3.py`](./Solution0453_MinimumMovesToEqualArrayElements_Approach3.py)

#### 📝 Explanation

---

**Approach**

1. Find the smallest element in the array.
2. Loop through the array and calculate the difference between each element and the minimum.
3. Add all these differences to get the total number of moves.

The idea is that increasing every element except one is equivalent to decreasing that one element. So, bringing every element down to the minimum gives the fewest moves.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-moves-to-equal-array-elements/solutions/8596653/)_

```python
class Solution0453_MinimumMovesToEqualArrayElements_Approach3:
    def minMoves(self, nums: list[int]) -> int:
        mn = min(nums)
        return sum(x - mn for x in nums)
```
