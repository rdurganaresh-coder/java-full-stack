[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #977 — Squares of a Sorted Array (Python)

## 📖 Problem Statement

Given an integer array `nums` sorted in **non-decreasing** order, return _an array of**the squares of each number** sorted in non-decreasing order_.

**Example 1:**
    
    
    **Input:** nums = [-4,-1,0,3,10]
    **Output:** [0,1,9,16,100]
    **Explanation:** After squaring, the array becomes [16,1,0,9,100].
    After sorting, it becomes [0,1,9,16,100].
    

**Example 2:**
    
    
    **Input:** nums = [-7,-3,2,3,11]
    **Output:** [4,9,9,49,121]
    

**Constraints:**

  * `1 <= nums.length <= 10^4`
  * `-10^4 <= nums[i] <= 10^4`
  * `nums` is sorted in **non-decreasing** order.



**Follow up:** Squaring each element and sorting the new array is very trivial, could you find an `O(n)` solution using a different approach?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0977_SquaresOfASortedArray_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_0977_squares_of_a_sorted_array/Solution0977_SquaresOfASortedArray_Approach1_test.py) · [`Solution0977_SquaresOfASortedArray_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_0977_squares_of_a_sorted_array/Solution0977_SquaresOfASortedArray_Approach2_test.py)

### 🐍 Python 1: 【Video】Using two pointers — [`Solution0977_SquaresOfASortedArray_Approach1.py`](./Solution0977_SquaresOfASortedArray_Approach1.py)

#### 📝 Explanation

**Intuition**

Using two pointers

---

**Solution Video**

**[⭐️ Squares of A Sorted Array video is available from here](https://youtu.be/KyKeW6PZiWo)**

Thank you for your support!

---

**Approach**

If there are no constraints, this question is very easy. Just multiply each number twice and sort them.

But the description says "could you find an O(n) solution?" So I'll show you $$O(n)$$ solution.

Let's calculate square of each number.

There are two important points. Any idea?

---

⭐️ Points

- Square of each number is positive or 0 which means we don't have to care about negative or positive for original numbers. We can foucs on only numbers even if numbers are negative. For example, `4` for `-4` or `1` for `-1`

- Numbers at edge of array will produce bigger number because input array is sorted and we only focus on numbers. In this case, A number at index `0` or index `4` will produce the biggest square number.

---

From idea above, it's good idea to have two pointers starting from index `0` and the last index. Let's say `left` pointer and `right` pointer.

One more important point is that as I explain above, we don't have to care about negative or positive, so **we use an absolute value, so that we can focus on only numbers.**

In this case, right number will produce bigger square, so this number should go to the last index of result array(= `i`).

To do that, simply we should have index value starting from the last. Create array with the same length of input array

Then update `i` with `100` and `i` move next. After that `right` pointer also move next.

We will repeat the same process. I'll speed up.

We will repeat that process with length of input array.

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
If we count `res`. If not, $$O(1)$$

**Step by Step Algorithm**

1. **Initialize Variables**:
   - `res`: Initialize a result list with the same length as the input list `nums`, filled with zeros. This list will store the squared values of the input list.
   - `left`: Initialize a pointer at the beginning of the `nums` list.
   - `right`: Initialize a pointer at the end of the `nums` list.

2. **Iterate over the List in Reverse**:
   - Start a loop that iterates over the indices of the `nums` list in reverse order (from the last index to the first index).

3. **Comparing Absolute Values**:
   - Check if the absolute value of the element at index `left` is greater than the absolute value of the element at index `right`.
   - If `abs(nums[left]) > abs(nums[right])`, square the value at index `left` and assign it to the current index `i` of the `res` list. Move the `left` pointer one step to the right.
   - Otherwise, square the value at index `right` and assign it to the current index `i` of the `res` list. Move the `right` pointer one step to the left.

4. **Return Result**:
   - After iterating through all elements of the `nums` list, return the `res` list containing squared values.

This algorithm takes advantage of the fact that the input list `nums` is sorted (though it can contain negative numbers). It squares each number and sorts the squared values in non-decreasing order.

---

**Next Question**

**[⭐️ 242. Valid Anagram is available from here](https://youtu.be/UR9geRGBvhk)**

_Explanation source: [original post](https://leetcode.com/problems/squares-of-a-sorted-array/solutions/6149748/)_

```python
class Solution0977_SquaresOfASortedArray_Approach1:
    def sortedSquares(self, nums: List[int]) -> List[int]:
        res = [0] * len(nums)
        left = 0
        right = len(nums) - 1

        for i in range(len(nums) - 1, -1, -1):
            if abs(nums[left]) > abs(nums[right]):
                res[i] = nums[left] ** 2
                left += 1
            else:
                res[i] = nums[right] ** 2
                right -= 1

        return res
```

### 🐍 Python 2: NeetCode Python — [`Solution0977_SquaresOfASortedArray_Approach2.py`](./Solution0977_SquaresOfASortedArray_Approach2.py)

```python
# Time: O(n), one pass using two pointers.
# Space: O(1), output array is not considered for space complexity.

class Solution0977_SquaresOfASortedArray_Approach2:
    def sortedSquares(self, nums: List[int]) -> List[int]:
        n = len(nums)
        res = [0] * n
        l, r = 0, n - 1
        
        while l <= r:
            left, right = abs(nums[l]), abs(nums[r])
            if left > right:
                res[r - l] = left * left
                l += 1
            else:
                res[r - l] = right * right
                r -= 1
        return res
```
