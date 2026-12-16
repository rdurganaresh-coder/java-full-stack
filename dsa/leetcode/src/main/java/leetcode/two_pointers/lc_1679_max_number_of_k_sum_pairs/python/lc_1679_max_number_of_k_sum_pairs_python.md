[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #1679 — Max Number of K-Sum Pairs (Python)

## 📖 Problem Statement

You are given an integer array `nums` and an integer `k`.

In one operation, you can pick two numbers from the array whose sum equals `k` and remove them from the array.

Return _the maximum number of operations you can perform on the array_.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4], k = 5
    **Output:** 2
    **Explanation:** Starting with nums = [1,2,3,4]:
    - Remove numbers 1 and 4, then nums = [2,3]
    - Remove numbers 2 and 3, then nums = []
    There are no more pairs that sum up to 5, hence a total of 2 operations.

**Example 2:**
    
    
    **Input:** nums = [3,1,3,4,3], k = 6
    **Output:** 1
    **Explanation:** Starting with nums = [3,1,3,4,3]:
    - Remove the first two 3's, then nums = [1,4,3]
    There are no more pairs that sum up to 6, hence a total of 1 operation.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * `1 <= k <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1679_MaxNumberOfKSumPairs_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_1679_max_number_of_k_sum_pairs/Solution1679_MaxNumberOfKSumPairs_Approach1_test.py) · [`Solution1679_MaxNumberOfKSumPairs_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_1679_max_number_of_k_sum_pairs/Solution1679_MaxNumberOfKSumPairs_Approach2_test.py)

### 🐍 Python 1: [Beats 99.41% 🔥] | Beginner Friendly Explanation and Code 🚀 | Java, Python, C++, JavaScript — [`Solution1679_MaxNumberOfKSumPairs_Approach1.py`](./Solution1679_MaxNumberOfKSumPairs_Approach1.py)

#### 📝 Explanation

**🧠 Intuition**

We want to **maximize** the number of pairs `(i, j)` such that `nums[i] + nums[j] == k` and **each element can be used only once**.
This sounds similar to the **Two Sum** problem, but with a constraint of **maximum pairing** and **no reuse**.
Sorting the array and using two pointers from both ends helps us efficiently find valid pairs.

---

**🛠️ Approach**

* Sort the array `nums`.
* Use two pointers:

  * `i` starting from the beginning
  * `j` starting from the end
* While `i < j`:

  * If `nums[i] + nums[j] == k`, we found a valid pair, increment count and move both pointers inward.
  * If sum is too large, move `j` left.
  * If sum is too small, move `i` right.

---

**📈 Complexity**

* **Time complexity:** $O(n \log n)$ — Sorting takes $O(n \log n)$, two-pointer traversal is $O(n)$.
* **Space complexity:** $O(1)$ — No extra space used apart from variables.

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/max-number-of-k-sum-pairs/solutions/7020670/)_

```python
class Solution1679_MaxNumberOfKSumPairs_Approach1:
    def maxOperations(self, nums: List[int], k: int) -> int:
        nums.sort()
        i, j = 0, len(nums) - 1
        count = 0

        while i < j:
            total = nums[i] + nums[j]
            if total == k:
                count += 1
                i += 1
                j -= 1
            elif total > k:
                j -= 1
            else:
                i += 1

        return count
```

### 🐍 Python 2: 🎯SUPER EASY FOR BEGINNERS 👏 — [`Solution1679_MaxNumberOfKSumPairs_Approach2.py`](./Solution1679_MaxNumberOfKSumPairs_Approach2.py)

```python
class Solution1679_MaxNumberOfKSumPairs_Approach2:
    def maxOperations(self, nums: List[int], k: int) -> int:

        nums.sort()

        left = 0
        right = len(nums)-1

        count = 0

        while left < right:
            if nums[left] + nums[right] == k:
                left += 1
                right -= 1
                count += 1
            elif nums[left] + nums[right] > k:
                right -= 1
            else:
                left += 1
        return count
```
