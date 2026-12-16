[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #2149 — Rearrange Array Elements by Sign (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` of **even** length consisting of an **equal** number of positive and negative integers.

You should return the array of nums such that the array follows the given conditions:

  1. Every **consecutive pair** of integers have **opposite signs**.
  2. For all integers with the same sign, the **order** in which they were present in `nums` is **preserved**.
  3. The rearranged array begins with a positive integer.



Return _the modified array after rearranging the elements to satisfy the aforementioned conditions_.

**Example 1:**
    
    
    **Input:** nums = [3,1,-2,-5,2,-4]
    **Output:** [3,-2,1,-5,2,-4]
    **Explanation:**
    The positive integers in nums are [3,1,2]. The negative integers are [-2,-5,-4].
    The only possible way to rearrange them such that they satisfy all conditions is [3,-2,1,-5,2,-4].
    Other ways such as [1,-2,2,-5,3,-4], [3,1,2,-2,-5,-4], [-2,3,-5,1,-4,2] are incorrect because they do not satisfy one or more conditions.  
    

**Example 2:**
    
    
    **Input:** nums = [-1,1]
    **Output:** [1,-1]
    **Explanation:**
    1 is the only positive integer and -1 the only negative integer in nums.
    So nums is rearranged to [1,-1].
    

**Constraints:**

  * `2 <= nums.length <= 2 * 10^5`
  * `nums.length` is **even**
  * `1 <= |nums[i]| <= 10^5`
  * `nums` consists of **equal** number of positive and negative integers.



It is not required to do the modifications in-place.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2149_RearrangeArrayElementsBySign_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_2149_rearrange_array_elements_by_sign/Solution2149_RearrangeArrayElementsBySign_Approach1_test.py) · [`Solution2149_RearrangeArrayElementsBySign_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_2149_rearrange_array_elements_by_sign/Solution2149_RearrangeArrayElementsBySign_Approach2_test.py) · [`Solution2149_RearrangeArrayElementsBySign_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_2149_rearrange_array_elements_by_sign/Solution2149_RearrangeArrayElementsBySign_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2149_RearrangeArrayElementsBySign_Approach1.py`](./Solution2149_RearrangeArrayElementsBySign_Approach1.py)

```python
class Solution2149_RearrangeArrayElementsBySign_Approach1:
    def rearrangeArray(self, nums: List[int]) -> List[int]:
        n = len(nums)

        # Initializing an answer array of size n
        ans = [0] * n

        # Initializing two pointers to track even and
        # odd indices for positive and negative integers respectively
        pos_index, neg_index = 0, 1

        for i in range(n):
            if nums[i] > 0:
                # Placing the positive integer at the
                # desired index in ans and incrementing pos_index by 2
                ans[pos_index] = nums[i]
                pos_index += 2
            else:
                # Placing the negative integer at the
                # desired index in ans and incrementing neg_index by 2
                ans[neg_index] = nums[i]
                neg_index += 2

        return ans
```

### 🐍 Python 2: Interview Approach - Follow Up Question — [`Solution2149_RearrangeArrayElementsBySign_Approach2.py`](./Solution2149_RearrangeArrayElementsBySign_Approach2.py)

#### 📝 Explanation

Hi Everyone, Welcome back to our interview series !

_Explanation source: [original post](https://leetcode.com/problems/rearrange-array-elements-by-sign/solutions/4723827/)_

```python
class Solution2149_RearrangeArrayElementsBySign_Approach2:
    def rearrangeArray(self, nums: List[int]) -> List[int]:
        n = len(nums)
        ans = [0] * n
        pos, neg = 0, 1
        for i in range(n):
            if nums[i] >= 0:
                ans[pos] = nums[i]
                pos += 2
            else:
                ans[neg] = nums[i]
                neg += 2
        return ans
```

### 🐍 Python 3: 【Video】Do you know this Python code? See Bonus code. — [`Solution2149_RearrangeArrayElementsBySign_Approach3.py`](./Solution2149_RearrangeArrayElementsBySign_Approach3.py)

#### 📝 Explanation

**Intuition**

Two indices for positive numbers and negative numbers.

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

Simply, we know that positive numbers start from index 0 and negative numbers start from index 1.

Create `res` and `two indices` for positive and negative numbers.

Let's iterate through one by one.

We found positive number. Current positive index(= pi) is index 0, so we put `3` at index 0.

After that, we know that next positive position should be index 2, because we have to put numbers like postive, negative, positive, negative...that's why `add +2 to pi`

I'll speed up.

Easy😄!
Let's see solution codes and step by step algorithm!

⭐️ I recently created a video on how I've been using LeetCode to learn.

---

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by step algorithm**

1. **Initialization:**

   - `pi` and `ni` are initialized to 0 and 1 respectively. These variables will be used as pointers to track the positions of positive and negative integers in the result array.
   - `res` is initialized as a list of zeros with the same length as the input `nums`.

2. **Iteration through `nums`:**

   - This loop iterates through each element `n` in the input array `nums`.

3. **Assignment for Positive Integers:**

   - If the current element `n` is greater than 0 (positive), it's assigned to the position indicated by the `pi` pointer in the result array `res`.
   - After the assignment, the `pi` pointer is incremented by 2 to skip the next position for the next positive integer.

4. **Assignment for Negative Integers:**

   - If the current element `n` is less than or equal to 0 (negative), it's assigned to the position indicated by the `ni` pointer in the result array `res`.
   - After the assignment, the `ni` pointer is incremented by 2 to skip the next position for the next negative integer.

5. **Return Result Array:**

   - After processing all elements in the input array, the resulting array `res` is returned.

---

**Bonus code**

In Python, we can write like this. Create positive list and negative list and mix them together.

---

Thank you for reading my post.

_Explanation source: [original post](https://leetcode.com/problems/rearrange-array-elements-by-sign/solutions/6563706/)_

```python
class Solution2149_RearrangeArrayElementsBySign_Approach3:
    def rearrangeArray(self, nums: List[int]) -> List[int]:
        pi = 0
        ni = 1
        res = [0] * len(nums)

        for n in nums:
            if n > 0:
                res[pi] = n
                pi += 2
            else:
                res[ni] = n
                ni += 2

        return res
```
