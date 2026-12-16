[← Back to Binary Search](../../README.md)

# 🧩 #268 — Missing Number (Python)

## 📖 Problem Statement

Given an array `nums` containing `n` distinct numbers in the range `[0, n]`, return _the only number in the range that is missing from the array._

**Example 1:**

**Input:** nums = [3,0,1]

**Output:** 2

**Explanation:**

`n = 3` since there are 3 numbers, so all numbers are in the range `[0,3]`. 2 is the missing number in the range since it does not appear in `nums`.

**Example 2:**

**Input:** nums = [0,1]

**Output:** 2

**Explanation:**

`n = 2` since there are 2 numbers, so all numbers are in the range `[0,2]`. 2 is the missing number in the range since it does not appear in `nums`.

**Example 3:**

**Input:** nums = [9,6,4,2,3,5,7,0,1]

**Output:** 8

**Explanation:**

`n = 9` since there are 9 numbers, so all numbers are in the range `[0,9]`. 8 is the missing number in the range since it does not appear in `nums`.

**Constraints:**

  * `n == nums.length`
  * `1 <= n <= 10^4`
  * `0 <= nums[i] <= n`
  * All the numbers of `nums` are **unique**.



**Follow up:** Could you implement a solution using only `O(1)` extra space complexity and `O(n)` runtime complexity?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0268_MissingNumber_Approach1_test.py`](../../../../../../test/python/binary_search/lc_0268_missing_number/Solution0268_MissingNumber_Approach1_test.py) · [`Solution0268_MissingNumber_Approach2_test.py`](../../../../../../test/python/binary_search/lc_0268_missing_number/Solution0268_MissingNumber_Approach2_test.py)

### 🐍 Python 1: 【Video】Using index numbers — [`Solution0268_MissingNumber_Approach1.py`](./Solution0268_MissingNumber_Approach1.py)

#### 📝 Explanation

**Intuition**

Please be careful not to lose the numbers.

---

**Solution Video**

**[⭐️ 268. Missing Number video is available from here](https://youtu.be/jVn0ZPzfAGk)**

Thank you for your support!

---

**Approach**

We know that index numbers go from `0` to `n - 1`, so seems like we can use index numbers to find a missing number, because we know that we have a missing number between `0` to `n`.

---

⭐️ Points

Subtract the current number from its corresponding index number

`i` is index number

---

Let's see one by one.

Now we get `-1`, but we know that missing number is `2`.

**Why this happened?**

That's because we forgot to add `3`. index numbers go from `0` to `n - 1` which means from `0` to `2`. But in this case `n` is `3`, so we should add `3` to `res`.

**How can we get 3?**

It's simple. That is length of input array, so in the solution code, we initialize `res` with length of input array, so that we can get right answer after we finish iteration.

Easy!😆

Let's see solution codes and step by step algorithm!

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by step algorithm**

1. **Initialize `res` to the length of the `nums` array**:

   Here, `res` is initialized to the length of the `nums` array. This will serve as the initial value of the result.

2. **Iterate through the array `nums`**:

   This loop iterates through each index `i` of the `nums` array.

3. **Update `res`**:

   For each iteration, `res` is updated by adding the difference between the current index `i` and the value `nums[i]`. This essentially accumulates the differences between the indices and the corresponding numbers in the array.

4. **Return `res`**:

   Finally, the function returns the accumulated result `res`, which will represent the missing number.

Let's understand how this works:
- Initially, `res` is set to the length of the array.
- As we iterate through the array, for each index `i`, we subtract the number at that index from `i`.
- Since the array should ideally contain numbers from `0` to `n`, the accumulated value of `res` should represent the missing number after the loop completes.

---

Thank you for reading my post.

---

**Next Question**

**[⭐️ 69. Sqrt(x) video is available from here](https://youtu.be/NNRbTYhgBjA)**

_Explanation source: [original post](https://leetcode.com/problems/missing-number/solutions/6743865/)_

```python
class Solution0268_MissingNumber_Approach1:
    def missingNumber(self, nums: List[int]) -> int:
        res = len(nums)

        for i in range(len(nums)):
            res += i - nums[i]

        return res
```

### 🐍 Python 2: BEATS 100% || O(n) || Easy to understand — [`Solution0268_MissingNumber_Approach2.py`](./Solution0268_MissingNumber_Approach2.py)

#### 📝 Explanation

**Intuition**

The array contains numbers in the range `[0, n]`, but one number is missing.
If we know the sum of all numbers from`0` to `n`, and subtract the sum of elements present in the array, the result will be the missing number.

Alternatively, since XOR cancels out identical numbers, we can XOR all indices and numbers to find the missing one.

**Approach 1**

1. Let `n` be the length of the array.

2. Compute the expected sum of numbers from `0` to `n` using the formula:
$$Expected Sum = n*(n+1)/2$$

3. Compute the actual sum of the array elements.

4. Subtract actual sum from expected sum → the difference is the missing number.

**Approach 2 XOR Trick**

1. Initialize a variable missing = `n`.

2. Iterate over the array: for each index i, do `missing ^= i ^ nums[i]`.

   - The index `i` represents the expected number.

   - The array element `nums[i]` represents the actual number.

Since XOR cancels out identical values, all numbers that appear will cancel, leaving the missing one.

**Complexity**

Approach 1 (Sum Formula):

- Time Complexity:
$$O(n)$$
- Space Complexity:
$$O(1)$$

Approach 2 (XOR Trick):

- Time Complexity:
$$O(n)$$
- Space Complexity:
$$O(1)$$

**PLEASE UPVOTE IF SOLUTION WAS HELPFULL**

_Explanation source: [original post](https://leetcode.com/problems/missing-number/solutions/7230876/)_

```python
class Solution0268_MissingNumber_Approach2:
    def missingNumber(self, nums: list[int]) -> int:
        n = len(nums)
        total_sum = n * (n + 1) // 2
        actual_sum = sum(nums)
        return total_sum - actual_sum
```
