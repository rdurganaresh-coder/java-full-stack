[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #189 — Rotate Array (Python)

## 📖 Problem Statement

Given an integer array `nums`, rotate the array to the right by `k` steps, where `k` is non-negative.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4,5,6,7], k = 3
    **Output:** [5,6,7,1,2,3,4]
    **Explanation:**
    rotate 1 steps to the right: [7,1,2,3,4,5,6]
    rotate 2 steps to the right: [6,7,1,2,3,4,5]
    rotate 3 steps to the right: [5,6,7,1,2,3,4]
    

**Example 2:**
    
    
    **Input:** nums = [-1,-100,3,99], k = 2
    **Output:** [3,99,-1,-100]
    **Explanation:** 
    rotate 1 steps to the right: [99,-1,-100,3]
    rotate 2 steps to the right: [3,99,-1,-100]
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `-2^31 <= nums[i] <= 2^31 - 1`
  * `0 <= k <= 10^5`



**Follow up:**

  * Try to come up with as many solutions as you can. There are at least **three** different ways to solve this problem.
  * Could you do it in-place with `O(1)` extra space?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0189_RotateArray_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_0189_rotate_array/Solution0189_RotateArray_Approach1_test.py) · [`Solution0189_RotateArray_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_0189_rotate_array/Solution0189_RotateArray_Approach2_test.py) · [`Solution0189_RotateArray_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_0189_rotate_array/Solution0189_RotateArray_Approach3_test.py)

### 🐍 Python 1: ✅ 🔥 0 ms Runtime Beats 100% User confirm 🔥|| Step By Steps Solution ✅ ||  Beginner Friendly  ✅ | — [`Solution0189_RotateArray_Approach1.py`](./Solution0189_RotateArray_Approach1.py)

#### 📝 Explanation

**Intuition**

The problem requires rotating the array to the right by \( k \) steps. This can be achieved efficiently by using array manipulation instead of performing \( k \) rotations iteratively.

---

**Approach**

1. **Modulo Operation**: Since rotating \( n \) times brings the array back to its original state, \( k \) can be reduced to \( k \mod n \).
2. **Reverse Technique**:
   - Reverse the entire array.
   - Reverse the first \( k \) elements.
   - Reverse the remaining \( n-k \) elements.
3. The final array will be the desired rotated version.

---

**Complexity**

- **Time Complexity**: \( O(n) \), where \( n \) is the length of the array, as we perform three passes over the array.
- **Space Complexity**: \( O(1) \), as the rotation is performed in-place.

---

**C++ Code**

---

**Java Code**

---

**Python 3 Code**

---

**Steps Explanation**

1. Reverse the entire array:
   - Example: \( [1,2,3,4,5,6,7] \) → \( [7,6,5,4,3,2,1] \)
2. Reverse the first \( k \) elements:
   - Example: \( [7,6,5,4,3,2,1] \) → \( [5,6,7,4,3,2,1] \)
3. Reverse the last \( n-k \) elements:
   - Example: \( [5,6,7,4,3,2,1] \) → \( [5,6,7,1,2,3,4] \)

_Explanation source: [original post](https://leetcode.com/problems/rotate-array/solutions/6056598/)_

```python
class Solution0189_RotateArray_Approach1:
    def rotate(self, nums: List[int], k: int) -> None:
        n = len(nums)
        k %= n
        nums.reverse()
        nums[:k] = reversed(nums[:k])
        nums[k:] = reversed(nums[k:])
```

### 🐍 Python 2: 【Video】Using remainder with 3 solutions — [`Solution0189_RotateArray_Approach2.py`](./Solution0189_RotateArray_Approach2.py)

#### 📝 Explanation

**Intuition**

Using remainder

---

**Solution Video**

**[⭐️ Rorate Array Video is available from here](https://youtu.be/fDRPdN0dlcs)**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

This question requires `in-place`, but I think it's good idea to have multiple solution for real interviews. Let me share 3 ways. Solution 3 meets `in-place` and $$O(1)$$ space.

**Solution 1**

In this case, we rotate all numbers 3 times. In the end,

What if `k = 9`?

Do you have any idea to caluclate rotated position?

---

⭐️ Points

My idea is to use remainder.

For instance,

All we have to do is to rotate all numbers the remainder times.

If `k = 3`, remainder is `3`.

If `k = 9`, remainder is `2`.

---

We calculate rotated position with

For example, If `k = 9`, rotated position should be

Let's see solution codes!

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

1. **Initialization**:
   - `n` is assigned the length of the array `nums`.
   - `k` is updated to `k % n` to handle cases where `k` is greater than `n`.

2. **Create a New Array for Rotation**:
   - `rotated` is initialized as a new array of length `n` filled with zeros.

3. **Populate the Rotated Array**:
   - Loop through each element in the original array `nums`.
   - For each element at index `i`, place it in the `rotated` array at index `(i + k) % n`.

4. **Copy the Rotated Array Back to the Original Array**:
   - Loop through each element in the `rotated` array.
   - Copy each element back to the original array `nums`.

---

**Solution 2**

We use remainder again.

We create two groups with rotated input array.

---

⭐️ Points

Create two groups before `k` and after `k`. `k` is remainder, so it's `2`, not `9`.

Let's think about where # group is coming and * is coming.

Let's get together.

All we have to do is just to swap the same group.

---

◽️ Question

How can we express each group?

solution should be

Let's see solution codes!

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

1. **Calculate Effective Rotations**:
   - The array's length is `n = len(nums)`.
   - The number of rotations `k` is updated to `k % n` to handle cases where `k` is greater than `n`. This ensures that rotating the array `n` times results in the same array, so any extra rotations beyond `n` can be ignored.

2. **Check if Rotation is Needed**:
   - If `k` is `0`, the array does not need to be rotated, and the function can exit early. This is an optimization step to avoid unnecessary operations.

3. **Perform the Rotation**:
   - If `k` is not `0`, proceed to rotate the array.
   - The rotation is performed in two parts:
     - `nums[:k]` will hold the last `k` elements of the original array.
     - `nums[k:]` will hold the first `n-k` elements of the original array.
   - Using slicing, the array is reassembled such that the last `k` elements come first, followed by the first `n-k` elements.

---

**Solution 3**

Again, we use remainder.

To explain the algorithm first, it performs three reverse operations.

First of all, we reverse all numbers.

Then, we create two groups like solution 2. `Before k` and `After k`.

Then, reverse all numbers in each group.

`[6,7,1,2,3,4,5]` is actually answer.

To summarize the algorithm, we use 3 reverse operation.

Let's see solution codes!

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

1. **Calculate Effective Rotations**:
   - The length of the array is `n = len(nums)`.
   - The number of rotations `k` is updated to `k % n` to handle cases where `k` is greater than `n`. This ensures that rotating the array `n` times results in the same array, so any extra rotations beyond `n` can be ignored.

2. **Define the Reverse Function**:
   - A helper function `reverse` is defined to reverse the elements of the array between indices `left` and `right`.
   - Within this function, a while loop swaps elements from the start (`left`) and end (`right`) of the specified segment, moving towards the center until `left` is no longer less than `right`.

3. **Reverse the Entire Array**:
   - The entire array is reversed from index `0` to `len(nums) - 1`.
   - This step places the elements that need to be rotated to the front.

4. **Reverse the First `k` Elements**:
   - The first `k` elements of the reversed array are reversed back to their original order.
   - This places the rotated elements at the start of the array in their correct positions.

5. **Reverse the Remaining `n-k` Elements**:
   - The remaining elements from index `k` to `len(nums) - 1` are reversed back to their original order.
   - This places the rest of the elements in their correct positions.

---

**⭐️ Subscribe URL**

---

**[⭐️ 153. Find Minimum in Rotated Sorted Array video is avalilable from here](https://youtu.be/JiNsSV16vLU)**

**[](https://youtu.be/JiNsSV16vLU)**

_Explanation source: [original post](https://leetcode.com/problems/rotate-array/solutions/8509779/)_

```python
class Solution0189_RotateArray_Approach2:
    def rotate(self, nums: List[int], k: int) -> None:
        n = len(nums)
        k = k % n
        rotated = [0] * n

        for i in range(n):
            rotated[(i + k) % n] = nums[i]

        for i in range(n):
            nums[i] = rotated[i]
```

### 🐍 Python 3: ⚡2 CODE SOLUTIONS⚡ (with & without Reversal)📗| BEATS 100%✅ [C++/Java/Python/Javascript]🪟 — [`Solution0189_RotateArray_Approach3.py`](./Solution0189_RotateArray_Approach3.py)

#### 📝 Explanation

**SOLUTION 1**

**Intuition**

The goal is to rotate an array `nums` to the right by `k` positions. We split the array into two parts:
1. The last `k` elements.
2. The remaining `n-k` elements.

The last `k` elements are moved to the front, and the other elements are shifted `k` positions to the right.

**Approach**

1. **Modulo Operation**: First, adjust `k` to ensure it’s within bounds, i.e., `k = k % n`.
2. **Store the last `k` elements**: Save the last `k` elements in a temporary array.
3. **Shift the first `n-k` elements**: Move the elements before the last `k` to the right by `k` positions.
4. **Place the last `k` elements**: Copy the elements stored in the temporary array to the front of the array.

**Complexity**

- **Time Complexity**: \(O(n)\), because we traverse the array twice.
- **Space Complexity**: \(O(k)\), due to the temporary array that holds the last `k` elements.

**SOLUTION 2**

**Intuition**

The goal is to rotate an array `nums` to the right by `k` positions. A common approach is to reverse parts of the array to achieve this efficiently. By reversing the entire array, then reversing the first `k` elements and the remaining part of the array, we can get the rotated array.

**Approach**

1. **Modulo Operation**: First, calculate `k % n` to handle cases where `k` is larger than the length of the array. This ensures the rotation is within bounds.
2. **Reverse the Entire Array**: Reverse the entire array to prepare for rotating.
3. **Reverse the First Part**: Reverse the first `k` elements to correctly place them in the rotated array.
4. **Reverse the Remaining Part**: Reverse the remaining elements (from index `k` to the end) to finalize the rotation.

**Complexity**

- **Time Complexity**:
  - Reversing the entire array takes `O(n)`.
  - Reversing parts of the array also takes `O(k)` and `O(n - k) `, which together still result in `O(n)`.
  - Overall: `O(n)`.

- **Space Complexity**:
  - The rotation is performed in-place, so no extra space is used beyond the input array.
  - Overall: `O(1)`.

_Explanation source: [original post](https://leetcode.com/problems/rotate-array/solutions/6274570/)_

```python
class Solution0189_RotateArray_Approach3:
    def rotate(self, nums: List[int], k: int) -> None:
        n = len(nums)
        k = k % n
        if k == 0: return

        temp = nums[-k:]
        nums[k:] = nums[:-k]
        nums[:k] = temp
```
