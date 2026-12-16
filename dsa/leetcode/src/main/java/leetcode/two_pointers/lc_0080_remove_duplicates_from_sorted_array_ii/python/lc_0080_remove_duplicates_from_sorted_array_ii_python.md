[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #80 — Remove Duplicates from Sorted Array II (Python)

## 📖 Problem Statement

You are given an integer array `nums` sorted in **non-decreasing order** , remove some duplicates [**in-place**](https://en.wikipedia.org/wiki/In-place_algorithm) such that each unique element appears **at most twice**. The **relative order** of the elements should be kept the **same**.

Since it is impossible to change the length of the array in some languages, you must instead have the result be placed in the **first part** of the array `nums`. More formally, if there are `k` elements after removing the duplicates, then the first `k` elements of `nums` should hold the final result. It does not matter what you leave beyond the first `k` elements.

Return `k` after placing the final result in the first `k` slots of `nums`.

Do **not** allocate extra space for another array. You must do this by **modifying the input array[in-place](https://en.wikipedia.org/wiki/In-place_algorithm)** with O(1) extra memory.

**Custom Judge:**

The judge will test your solution with the following code:
    
    
    int[] nums = [...]; // Input array
    int[] expectedNums = [...]; // The expected answer with correct length
    
    int k = removeDuplicates(nums); // Calls your implementation
    
    assert k == expectedNums.length;
    for (int i = 0; i < k; i++) {
        assert nums[i] == expectedNums[i];
    }
    

If all assertions pass, then your solution will be **accepted**.

**Example 1:**
    
    
    **Input:** nums = [1,1,1,2,2,3]
    **Output:** 5, nums = [1,1,2,2,3,_]
    **Explanation:** Your function should return k = 5, with the first five elements of nums being 1, 1, 2, 2 and 3 respectively.
    It does not matter what you leave beyond the returned k (hence they are underscores).
    

**Example 2:**
    
    
    **Input:** nums = [0,0,1,1,1,1,2,3,3]
    **Output:** 7, nums = [0,0,1,1,2,3,3,_,_]
    **Explanation:** Your function should return k = 7, with the first seven elements of nums being 0, 0, 1, 1, 2, 3 and 3 respectively.
    It does not matter what you leave beyond the returned k (hence they are underscores).
    

**Constraints:**

  * `1 <= nums.length <= 3 * 10^4`
  * `-10^4 <= nums[i] <= 10^4`
  * `nums` is sorted in **non-decreasing** order.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0080_RemoveDuplicatesFromSortedArrayIi_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_0080_remove_duplicates_from_sorted_array_ii/Solution0080_RemoveDuplicatesFromSortedArrayIi_Approach1_test.py) · [`Solution0080_RemoveDuplicatesFromSortedArrayIi_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_0080_remove_duplicates_from_sorted_array_ii/Solution0080_RemoveDuplicatesFromSortedArrayIi_Approach2_test.py)

### 🐍 Python 1: 🌟 "Best Solution Ever! 🚀 Python, Java, C++, C, JavaScript, Go, C#, Kotlin, TypeScript, Swift 💻🌟" — [`Solution0080_RemoveDuplicatesFromSortedArrayIi_Approach1.py`](./Solution0080_RemoveDuplicatesFromSortedArrayIi_Approach1.py)

#### 📝 Explanation

**Intuition 🧠**

The problem asks us to modify a sorted array `nums` such that each element can appear at most **twice**, keeping the order intact, and return the length of the modified array.
- Since the array is sorted, duplicates are adjacent.
- We can use two pointers: one to iterate through the array (`i`) and another to track the position of the next valid element (`current`).

---

**Approach 🚀**

1. **Two-Pointer Technique**:
   - Use `i` to traverse the array.
   - Use `current` to place valid elements at their correct positions.

2. **Count Duplicates**:
   - Keep a `count` variable to track how many times the current element has been encountered.
   - If `count <= 1`, place the element in its valid position.

3. **Return the Result**:
   - `current` will indicate the length of the modified array.

---

**Complexity 📊**

- **Time Complexity**: $$O(n)$$
   - We traverse the array once.
- **Space Complexity**: $$O(1)$$
   - The operation is done in-place without using extra space.

---

**Dry Run 📝**

Input: `nums = [1, 1, 1, 2, 2, 3]`
1. Initialize: `current = 1`, `count = 0`
2. Traverse `nums`:
   - At `i = 1`: `nums[1] == nums[0]` → `count = 1`, `nums[1] = 1`, `current = 2`.
   - At `i = 2`: `nums[2] == nums[1]` → `count = 2` → Skip.
   - At `i = 3`: `nums[3] != nums[2]` → `count = 0`, `nums[2] = 2`, `current = 3`.
   - At `i = 4`: `nums[4] == nums[3]` → `count = 1`, `nums[3] = 2`, `current = 4`.
   - At `i = 5`: `nums[5] != nums[4]` → `count = 0`, `nums[4] = 3`, `current = 5`.
3. Final `nums = [1, 1, 2, 2, 3]`, Output: `current = 5`.

---

**Code Solutions in Various Languages 🌐**

**Python 🐍**

---

**Java ☕**

---

**C++ 🖥️**

---

**C 💻**

---

**JavaScript 🌐**

---

**Go 🐹**

---

**C# 💻**

---

**Kotlin 🤖**

---

**TypeScript 🌟**

---

**Swift 🍎**

---

_Explanation source: [original post](https://leetcode.com/problems/remove-duplicates-from-sorted-array-ii/solutions/6269804/)_

```python
class Solution0080_RemoveDuplicatesFromSortedArrayIi_Approach1:
    def removeDuplicates(self, nums: List[int]) -> int:
        count = 0
        current = 1
        for i in range(1, len(nums)):
            if nums[i] != nums[i - 1]:
                count = 0
                nums[current] = nums[i]
                current += 1
            else:
                count += 1
                if count <= 1:
                    nums[current] = nums[i]
                    current += 1
        return current
```

### 🐍 Python 2: NeetCode Python — [`Solution0080_RemoveDuplicatesFromSortedArrayIi_Approach2.py`](./Solution0080_RemoveDuplicatesFromSortedArrayIi_Approach2.py)

```python
class Solution0080_RemoveDuplicatesFromSortedArrayIi_Approach2:
    def removeDuplicates(self, nums: List[int]) -> int:
        l, r = 0, 0

        while r < len(nums):
            count = 1
            while r + 1 < len(nums) and nums[r] == nums[r + 1]:
                r += 1
                count += 1
            
            for i in range(min(2, count)):
                nums[l] = nums[r]
                l += 1
            r += 1
        return l
```
