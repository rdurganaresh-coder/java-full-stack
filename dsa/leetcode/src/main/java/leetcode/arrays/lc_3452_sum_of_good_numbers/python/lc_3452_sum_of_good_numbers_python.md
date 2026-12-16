[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3452 — Sum of Good Numbers (Python)

## 📖 Problem Statement

Given an array of integers `nums` and an integer `k`, an element `nums[i]` is considered **good** if it is **strictly** greater than the elements at indices `i - k` and `i + k` (if those indices exist). If neither of these indices _exists_ , `nums[i]` is still considered **good**.

Return the **sum** of all the **good** elements in the array.

**Example 1:**

**Input:** nums = [1,3,2,1,5,4], k = 2

**Output:** 12

**Explanation:**

The good numbers are `nums[1] = 3`, `nums[4] = 5`, and `nums[5] = 4` because they are strictly greater than the numbers at indices `i - k` and `i + k`.

**Example 2:**

**Input:** nums = [2,1], k = 1

**Output:** 2

**Explanation:**

The only good number is `nums[0] = 2` because it is strictly greater than `nums[1]`.

**Constraints:**

  * `2 <= nums.length <= 100`
  * `1 <= nums[i] <= 1000`
  * `1 <= k <= floor(nums.length / 2)`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3452_SumOfGoodNumbers_Approach1_test.py`](../../../../../../test/python/arrays/lc_3452_sum_of_good_numbers/Solution3452_SumOfGoodNumbers_Approach1_test.py) · [`Solution3452_SumOfGoodNumbers_Approach2_test.py`](../../../../../../test/python/arrays/lc_3452_sum_of_good_numbers/Solution3452_SumOfGoodNumbers_Approach2_test.py) · [`Solution3452_SumOfGoodNumbers_Approach3_test.py`](../../../../../../test/python/arrays/lc_3452_sum_of_good_numbers/Solution3452_SumOfGoodNumbers_Approach3_test.py)

### 🐍 Python 1: [Python, Java, C++] Elegant & Short | One Pass | O(n) — [`Solution3452_SumOfGoodNumbers_Approach1.py`](./Solution3452_SumOfGoodNumbers_Approach1.py)

#### 📝 Explanation

**Complexity**

- Time complexity: $$O(n)$$
- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/sum-of-good-numbers/solutions/6432909/)_

```python
class Solution3452_SumOfGoodNumbers_Approach1:
    def sumOfGoodNumbers(self, nums: list[int], k: int) -> int:
        n = len(nums)
        good_sum = 0

        for i, num in enumerate(nums):
            if i - k >= 0 and num <= nums[i - k]:
                continue
            if i + k < n and num <= nums[i + k]:
                continue
            good_sum += num

        return good_sum
```

### 🐍 Python 2: Python Easy Soltion || Beats 100% 💯|| O(n) || Easy Approach || 0 ms  — [`Solution3452_SumOfGoodNumbers_Approach2.py`](./Solution3452_SumOfGoodNumbers_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem requires finding numbers in an array that are strictly greater than their k-th left and right neighbors (if those indices exist). The idea is to iterate through the array and check each element’s validity based on its available neighbors.

---

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Initialize an empty list res to store the "good numbers."
2. Check the conditions for a "good number":
3. If the index i - k exists (i - k >= 0), check if nums[i]>nums[i - k].
4. If the index i + k exists (i + k < n), check if nums[i] > nums[i + k].
5. If either index does not exist, the condition is automatically considered valid.
6. If both conditions hold, add nums[i] to res.
7. Return the sum of all elements in res as the final result.

---

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
    O(n).

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
    0(1)

_Explanation source: [original post](https://leetcode.com/problems/sum-of-good-numbers/solutions/6434079/)_

```python
class Solution3452_SumOfGoodNumbers_Approach2:
    def sumOfGoodNumbers(self, nums: List[int], k: int) -> int:
        res=[]
        for i in range(len(nums)):
            if (i-k<0 or nums[i]>nums[i-k]) and (i+k>=len(nums) or nums[i]>nums[i+k]):
                res.append(nums[i])
        return sum(res)
```

### 🐍 Python 3: 👨🏻‍💻Super EASY CODE ✅✅ | C , C++ , JAVA , Python — [`Solution3452_SumOfGoodNumbers_Approach3.py`](./Solution3452_SumOfGoodNumbers_Approach3.py)

#### 📝 Explanation

**⬆️PLS UPVOTE IF U LIKED MY SOLUTION⬆️**

---

_Explanation source: [original post](https://leetcode.com/problems/sum-of-good-numbers/solutions/6454077/)_

```python
class Solution3452_SumOfGoodNumbers_Approach3:
    def sumOfGoodNumbers(self, nums: List[int], k: int) -> int:
        total_sum = 0
        for i in range(len(nums)):
            if (i - k < 0 or nums[i] > nums[i - k]) and (i + k >= len(nums) or nums[i] > nums[i + k]):
                total_sum += nums[i]
        return total_sum
```
