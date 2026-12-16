[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #26 — Remove Duplicates from Sorted Array (Python)

## 📖 Problem Statement

You are given an integer array `nums` sorted in **non-decreasing order**. Let `k` be the number of distinct elements in `nums`.

Your task is to:

  * Modify `nums` [**in-place**](https://en.wikipedia.org/wiki/In-place_algorithm) so that its first `k` elements contain each distinct value exactly once, in sorted order.
  * Return `k`.



Only the first `k` elements of `nums` are checked. The remaining elements can have any value, and you do not need to change the length of the array.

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
    
    
    **Input:** nums = [1,1,2]
    **Output:** 2, nums = [1,2,_]
    **Explanation:** Your function should return k = 2, with the first two elements of nums being 1 and 2 respectively.
    It does not matter what you leave beyond the returned k (hence they are underscores).
    

**Example 2:**
    
    
    **Input:** nums = [0,0,1,1,1,2,2,3,3,4]
    **Output:** 5, nums = [0,1,2,3,4,_,_,_,_,_]
    **Explanation:** Your function should return k = 5, with the first five elements of nums being 0, 1, 2, 3, and 4 respectively.
    It does not matter what you leave beyond the returned k (hence they are underscores).
    

**Constraints:**

  * `1 <= nums.length <= 3 * 10^4`
  * `-100 <= nums[i] <= 100`
  * `nums` is sorted in **non-decreasing** order.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0026_RemoveDuplicatesFromSortedArray_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_0026_remove_duplicates_from_sorted_array/Solution0026_RemoveDuplicatesFromSortedArray_Approach1_test.py) · [`Solution0026_RemoveDuplicatesFromSortedArray_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_0026_remove_duplicates_from_sorted_array/Solution0026_RemoveDuplicatesFromSortedArray_Approach2_test.py) · [`Solution0026_RemoveDuplicatesFromSortedArray_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_0026_remove_duplicates_from_sorted_array/Solution0026_RemoveDuplicatesFromSortedArray_Approach3_test.py)

### 🐍 Python 1: 【Video】Use two pointers + Coding Exercise — [`Solution0026_RemoveDuplicatesFromSortedArray_Approach1.py`](./Solution0026_RemoveDuplicatesFromSortedArray_Approach1.py)

#### 📝 Explanation

**Intuition**

Use two pointers.

---

**Solution Video**

**[⭐️ 26. Remove Duplicates from Sorted Array video is available from here](https://youtu.be/_uwQgr5GlTM)**

**You can easily understand my solution with visualization. Check it out!!**

Thank you for your support!

---

**Approach**

We will remove all duplicate numbers and shift each unique number to the left of the array.

My strategy uses two pointers: one pointer to the current number and another pointer to the place where the replacement should occur.

---

⭐️ Points

Why `i` and `j` start from index `1`?

**The first element is always unique:**
Since the array is sorted, the first element `nums[0]` is always unique. Therefore, there is no need to compare the first element with any other elements.

---

**Let's see how it works.**

**First Iteration (`j = 1`):**

---

⭐️ Points

- Why do you need to compare with `i - 1`?

Bascially, We compare `i` number and `j` number with `nums[j] == nums[i - 1]` condition.

At index `1`, we want to put `1` in the end. The above case is fine if you compare with `nums[j] == nums[i]`, because both numbers at index `1` and `2` are the same. we can use `0` at index `1` for comparison.

But what if we have different number at index `1` and use `nums[j] == nums[i]`? In this case, `1` may disappear.

For instance

Let's see `i - 1`.

---

Let's go back to main point.

**Second Iteration (`j = 2`):**

**Third Iteration (`j = 3`):**

**Fourth Iteration (`j = 4`):**

**Fifth Iteration (`j = 5`):**

**Sixth Iteration (`j = 6`):**

**Seventh Iteration (`j = 7`):**

**Eighth Iteration (`j = 8`):**

**Ninth Iteration (`j = 9`):**

`j` is now out of bounds. All we have to do is to return `i`.

Easy!😄
Let's see real solution codes!

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

**Initialize `i`**

We initialize the variable `i` to `1`. This pointer `i` will be used to place the next unique element found in the array. Since the first element is always unique, we start `i` from `1`.

**Loop Through the Array**

This `for` loop starts with `j` set to `1` and iterates through the array until the end. The pointer `j` is used to traverse the array and check for duplicates.

**Condition to Check for Unique Elements**

Inside the loop, we check if the current element `nums[j]` is different from the previous unique element `nums[i - 1]`. If they are different, it means `nums[j]` is a unique element.

**Place the Unique Element and Increment `i`**

If the condition `nums[j] != nums[i - 1]` is true, we set `nums[i]` to `nums[j]`, placing the unique element at the `i`-th position. We then increment `i` by `1` to prepare for the next unique element.

**Return the Count of Unique Elements**

After the loop completes, we return `i`. This value represents the number of unique elements in the array. The first `i` elements of the array `nums` will contain the unique elements.

---

**Coding Exercise**

What if you initialize `i` with `0`? How do you modify the code?

---

**⭐️ Subscribe URL**

---

**My Next Question**

**[⭐️ 27. Remove Element is available from here](https://youtu.be/GDOxAHN4RSE)**

_Explanation source: [original post](https://leetcode.com/problems/remove-duplicates-from-sorted-array/solutions/5540670/)_

```python
class Solution0026_RemoveDuplicatesFromSortedArray_Approach1:
    def removeDuplicates(self, nums: List[int]) -> int:
        i = 1

        for j in range(1, len(nums)):
            if nums[j] != nums[i - 1]:
                nums[i] = nums[j]
                i += 1

        return i
```

### 🐍 Python 2: 🌟 "Best Solution Ever! 🚀 Python, Java, C++, C, JavaScript, Go, C#, Kotlin, TypeScript, Swift 💻🌟" — [`Solution0026_RemoveDuplicatesFromSortedArray_Approach2.py`](./Solution0026_RemoveDuplicatesFromSortedArray_Approach2.py)

#### 📝 Explanation

**Intuition 🧠**

The problem requires removing duplicates from a sorted array **in-place** and returning the length of the array with unique elements. My initial thought is to use a two-pointer technique: one pointer (`index`) tracks the position for the next unique value, while the other pointer (`i`) iterates through the array.

---

**Approach 🚀**

1. **Two-pointer Technique**:
   - Use `index` to place unique elements in their correct position.
   - Traverse the array using `i`, comparing each element to the previous one.
   - If the current element differs from the previous, copy it to the `index` position and increment `index`.

2. **Return**:
   - Return `index` as the length of the modified array with unique elements.

---

**Complexity 📊**

- **Time Complexity**:
  $$O(n)$$, where $$n$$ is the length of the array, as we only traverse the array once.

- **Space Complexity**:
  $$O(1)$$, as we modify the array in-place without using extra space.

---

**Dry Run 📝**

Input: `nums = [1, 1, 2, 2, 3, 4, 4]`

1. Start with `index = 1`.
2. Compare each element with the previous one:
   - `i = 1`: `nums[1] == nums[0]` → Skip.
   - `i = 2`: `nums[2] != nums[1]` → Update `nums[index] = nums[2]`, increment `index`.
     Array: `[1, 2, 2, 2, 3, 4, 4]`, `index = 2`.
   - `i = 3`: `nums[3] == nums[2]` → Skip.
   - `i = 4`: `nums[4] != nums[3]` → Update `nums[index] = nums[4]`, increment `index`.
     Array: `[1, 2, 3, 2, 3, 4, 4]`, `index = 3`.
   - `i = 5`: `nums[5] != nums[4]` → Update `nums[index] = nums[5]`, increment `index`.
     Array: `[1, 2, 3, 4, 3, 4, 4]`, `index = 4`.
   - `i = 6`: `nums[6] == nums[5]` → Skip.

3. Result: `index = 4`, unique elements: `[1, 2, 3, 4]`.

---

**Code Implementations 🌍**

---

**🐍 Python**

**If this helped you, don't forget to ***upvote⬆️***! 😊**

---

**☕ Java**

**If this helped you, don't forget to ***upvote⬆️***! 😊**

---

**💡 C++**

**If this helped you, don't forget to ***upvote⬆️***! 😊**

---

**🔗 C**

**If this helped you, don't forget to ***upvote⬆️***! 😊**

---

**💻 JavaScript**

**If this helped you, don't forget to ***upvote⬆️***! 😊**

---

**🌐 TypeScript**

**If this helped you, don't forget to ***upvote⬆️***! 😊**

---

**🌀 Go**

**If this helped you, don't forget to ***upvote⬆️***! 😊**

---

**🔷 C**

**If this helped you, don't forget to ***upvote⬆️***! 😊**

---

**🟣 Kotlin**

**If this helped you, don't forget to ***upvote⬆️***! 😊**

---

**🍎 Swift**

**If this helped you, don't forget to ***upvote⬆️***! 😊**

---

_Explanation source: [original post](https://leetcode.com/problems/remove-duplicates-from-sorted-array/solutions/6284766/)_

```python
class Solution0026_RemoveDuplicatesFromSortedArray_Approach2:
    def removeDuplicates(self, nums):
        index = 1
        for i in range(1, len(nums)):
            if nums[i] != nums[i - 1]:
                nums[index] = nums[i]
                index += 1
        return index
```

### 🐍 Python 3: NeetCode Python — [`Solution0026_RemoveDuplicatesFromSortedArray_Approach3.py`](./Solution0026_RemoveDuplicatesFromSortedArray_Approach3.py)

```python
class Solution0026_RemoveDuplicatesFromSortedArray_Approach3:
    def removeDuplicates(self, nums: List[int]) -> int:
        L = 1
        
        for R in range(1, len(nums)):
            if nums[R] != nums[R - 1]:
                nums[L] = nums[R]
                L += 1
        return L
```
