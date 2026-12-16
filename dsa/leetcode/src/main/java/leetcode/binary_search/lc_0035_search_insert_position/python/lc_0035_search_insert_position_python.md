[← Back to Binary Search](../../README.md)

# 🧩 #35 — Search Insert Position (Python)

## 📖 Problem Statement

Given a sorted array of distinct integers and a target value, return the index if the target is found. If not, return the index where it would be if it were inserted in order.

You must write an algorithm with `O(log n)` runtime complexity.

**Example 1:**
    
    
    **Input:** nums = [1,3,5,6], target = 5
    **Output:** 2
    

**Example 2:**
    
    
    **Input:** nums = [1,3,5,6], target = 2
    **Output:** 1
    

**Example 3:**
    
    
    **Input:** nums = [1,3,5,6], target = 7
    **Output:** 4
    

**Constraints:**

  * `1 <= nums.length <= 10^4`
  * `-10^4 <= nums[i] <= 10^4`
  * `nums` contains **distinct** values sorted in **ascending** order.
  * `-10^4 <= target <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0035_SearchInsertPosition_Approach1_test.py`](../../../../../../test/python/binary_search/lc_0035_search_insert_position/Solution0035_SearchInsertPosition_Approach1_test.py) · [`Solution0035_SearchInsertPosition_Approach2_test.py`](../../../../../../test/python/binary_search/lc_0035_search_insert_position/Solution0035_SearchInsertPosition_Approach2_test.py) · [`Solution0035_SearchInsertPosition_Approach3_test.py`](../../../../../../test/python/binary_search/lc_0035_search_insert_position/Solution0035_SearchInsertPosition_Approach3_test.py)

### 🐍 Python 1: 【Video】Return middle or left pointer — [`Solution0035_SearchInsertPosition_Approach1.py`](./Solution0035_SearchInsertPosition_Approach1.py)

#### 📝 Explanation

**Intuition**

Return middle or left pointer.

---

**Solution Video Link**

**[⭐️ Search Insert Position video is available from here](https://youtu.be/NermHA7VkEc)**

Thank you for your support!

---

**Approach**

The description says "Given a sorted array of distinct integers and ..." and "You must write an algorithm with $$O(log n)$$ runtime complexity".

So we should solve this question with `binary search`.

There are two cases that we should focus on. One is we have the target in the array and the other is we don't have the target in the array.

First of all, let's see we have the target in the array. Actually this is just typical binary search.

---

⭐️ Points

---

Now middle number(= `M`) is less than the `target`(= 5), so move left pointer(= `L`) to `M + 1`.

Now middle pointer is at index `2`. middle number is equal to the target.

That is typical case.

---

Let's look at the case where the target number is not present.

Now middle number is greater than the target, so move `R` to `M - 1`.

Now middle number is less than the target, so move `L` to `M + 1`.

Now `L` is greater than `R`. We stop binary search. As a result, we don't find the target.

The description says "return the index where it would be if it were inserted in order."

In this case, we should insert the target into index `1`. As you see, `L` is now at index `1`, so

---

⭐️ Points

Return left index if you don't find the target.

---

Easy!😄
Let's see solution codes and step by step algorithm!

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(log n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

**Initialize Left and Right Pointers**

- **Explanation**: We initialize two pointers, `left` and `right`. `left` starts at the beginning of the list (`0`), and `right` starts at the end of the list (`len(nums) - 1`). These pointers help in performing the binary search.

**Binary Search Loop**

- **Explanation**: This `while` loop continues as long as `left` is less than or equal to `right`. The condition ensures that we are still considering a valid portion of the list to search.

**Calculate Midpoint**

- **Explanation**: Calculate the middle index `mid` of the current range defined by `left` and `right`. The `//` operator performs integer division.

**Check if Midpoint is Target**

- **Explanation**: If the element at the midpoint (`nums[mid]`) is equal to the `target`, we have found the target, and we return the index `mid`.

**Adjust Right Pointer**

- **Explanation**: If the element at the midpoint (`nums[mid]`) is greater than the `target`, it means the target must be in the left half of the current range. We adjust the `right` pointer to `mid - 1` to narrow the search to the left half.

**Adjust Left Pointer**

- **Explanation**: If the element at the midpoint (`nums[mid]`) is less than the `target`, it means the target must be in the right half of the current range. We adjust the `left` pointer to `mid + 1` to narrow the search to the right half.

**Return Insertion Point**

- **Explanation**: If the `target` is not found in the list, the `while` loop will terminate when `left` is greater than `right`. At this point, `left` will be the index where the `target` should be inserted to maintain the sorted order. We return `left` as the insertion point.

---

Thank you for reading my post.

**⭐️ Subscribe URL**

---

**My Next Question**

**[⭐️ 53. Maximum Subarray video is available from here](https://youtu.be/xV8vFEcLBCE)**

_Explanation source: [original post](https://leetcode.com/problems/search-insert-position/solutions/5361984/)_

```python
class Solution0035_SearchInsertPosition_Approach1:
    def searchInsert(self, nums: List[int], target: int) -> int:
        left = 0
        right = len(nums) - 1

        while left <= right:
            mid = (left + right) // 2

            if nums[mid] == target:
                return mid
            elif nums[mid] > target:
                right = mid - 1
            else:
                left = mid + 1

        return left
```

### 🐍 Python 2: 🚀 Best Optimal Solution | O(log n) | Beats 100% | Java | C++ | Python | JavaScript — [`Solution0035_SearchInsertPosition_Approach2.py`](./Solution0035_SearchInsertPosition_Approach2.py)

#### 📝 Explanation

**🧠 Intuition**

We are given a **sorted array** and a **target value**.

We must return:

1️⃣ The index if the target exists
2️⃣ Otherwise the **index where the target should be inserted** to keep the array sorted.

Example:

Output:

Because `5` already exists at index `2`.

---

Example where target does not exist:

Output:

Because `2` should be inserted between `1` and `3`.

Since the array is **sorted**, we can solve this efficiently using **Binary Search**.

---

**⚙️ Approach**

We use **Binary Search** to narrow down the correct position.

Initialize:

Now we repeatedly find the middle element.

---

**Case 1**

If:

Then the target already exists, so we return `mid`.

---

**Case 2**

If:

Then the target must lie **to the right side**, so we move:

---

**Case 3**

If:

Then the target must lie **to the left side**, so we move:

---

We continue until the search space becomes invalid:

At this point the element **does not exist**, but we know exactly where it should be inserted.

---

**🔍 Why We Return**

After the loop ends, the target was not found.
The variable `mid` represents the **last middle position checked**.

Now we determine where the target should go.

---

**Case 1**

If:

Then the target should come **after this position**.

Example:

Last checked:

Since:

Insert at:

---

**Case 2**

If:

Then the target should be inserted **before this position**.

Example:

Last checked:

Since:

Insert at:

This correctly handles the case where the target should be placed **at the beginning of the array**.

If we always returned `mid + 1`, this test case would fail.

So the ternary condition correctly determines the insertion index.

---

**⏱️ Complexity Analysis**

**Time Complexity:** `O(log n)`

Binary Search cuts the search space in half every iteration.

---

**Space Complexity:** `O(1)`

No extra memory is used.

---

**💻 Code**

---

**✅ Key Idea**

Binary Search helps us quickly find where the target should be placed.

If the target is not found, we use the last checked position (`mid`) to determine whether the element should be inserted **before or after that position**.

---

_Explanation source: [original post](https://leetcode.com/problems/search-insert-position/solutions/7642685/)_

```python
class Solution0035_SearchInsertPosition_Approach2:
    def searchInsert(self, nums, target):

        start = 0
        end = len(nums) - 1
        mid = 0

        while start <= end:

            mid = start + (end - start) // 2

            if nums[mid] == target:
                return mid

            elif nums[mid] < target:
                start = mid + 1

            else:
                end = mid - 1

        return mid + 1 if target > nums[mid] else mid
```

### 🐍 Python 3: NeetCode Python — [`Solution0035_SearchInsertPosition_Approach3.py`](./Solution0035_SearchInsertPosition_Approach3.py)

```python
class Solution0035_SearchInsertPosition_Approach3:
    def searchInsert(self, nums: List[int], target: int) -> int:
        # O(log n) and O(1)
        
        
        low, high = 0, len(nums)
        while low<high:
            mid = low +(high - low) // 2
            if target > nums[mid]:
                low = mid + 1
            else:
                high = mid
        return low
```
