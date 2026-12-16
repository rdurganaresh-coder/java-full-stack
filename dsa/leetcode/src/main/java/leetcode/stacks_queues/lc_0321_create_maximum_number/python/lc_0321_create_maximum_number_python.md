[← Back to Stacks & Queues](../../README.md)

# 🧩 #321 — Create Maximum Number (Python)

## 📖 Problem Statement

You are given two integer arrays `nums1` and `nums2` of lengths `m` and `n` respectively. `nums1` and `nums2` represent the digits of two numbers. You are also given an integer `k`.

Create the maximum number of length `k <= m + n` from digits of the two numbers. The relative order of the digits from the same array must be preserved.

Return an array of the `k` digits representing the answer.

**Example 1:**
    
    
    **Input:** nums1 = [3,4,6,5], nums2 = [9,1,2,5,8,3], k = 5
    **Output:** [9,8,6,5,3]
    

**Example 2:**
    
    
    **Input:** nums1 = [6,7], nums2 = [6,0,4], k = 5
    **Output:** [6,7,6,0,4]
    

**Example 3:**
    
    
    **Input:** nums1 = [3,9], nums2 = [8,9], k = 3
    **Output:** [9,8,9]
    

**Constraints:**

  * `m == nums1.length`
  * `n == nums2.length`
  * `1 <= m, n <= 500`
  * `0 <= nums1[i], nums2[i] <= 9`
  * `1 <= k <= m + n`
  * `nums1` and `nums2` do not have leading zeros.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0321_CreateMaximumNumber_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_0321_create_maximum_number/Solution0321_CreateMaximumNumber_Approach1_test.py) · [`Solution0321_CreateMaximumNumber_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_0321_create_maximum_number/Solution0321_CreateMaximumNumber_Approach2_test.py)

### 🐍 Python 1: Consider all combinations of splitting k between nums1 and nums2 — [`Solution0321_CreateMaximumNumber_Approach1.py`](./Solution0321_CreateMaximumNumber_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Split k between nums1 and nums2: consider all possbile combinations like (0, k), (1, k-1), (2, k-2),..., etc..
2. For each combination, generate max_nums1 and max_nums2, respectively. For example, for (1, k-1), max_nums1 will be limited to 1 item whereas max_nums2 will be limited to (k-1) items. ([1673. Find the Most Competitive Subsequence](https://leetcode.com/problems/find-the-most-competitive-subsequence/solutions/7086733/greedy-stack-push-the-smaller-num-as-far-as-down-the-stack-as-we-can))
3. Merge max_nums1 and max_nums2 for each combination.
4. Take the greatest merged nums of all combinations.

**Complexity**

- Time complexity: amortize **O(K(M+N) + K^2)** (worst-case: **O(K(M+N) + k^3))**
1. Split k between nums1 and nums2: O(K)
2. Generate 2 sub-max-sequences for each combination of k-split between nums1 and nums2: O(M+N)
3. Merge 2 subsequences: amortized O(K)  (worse-case (rare): if most pairs are similar O(K^2)
In the above 2 and 3 are repeated for 1 (k times).

<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: **O(K)**: In the outtermost loop, we generated 2 subsequences (out of nums1 and nums2, respectively) of combined length k, which is merged and compare with *ans* to decide whther keep to throw away. Those 2 subsequences are scoped within the loop and discarded in next iteration. So, the space complexity never exceed O(K).

<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/create-maximum-number/solutions/7094368/)_

```python
class Solution0321_CreateMaximumNumber_Approach1:
    def maxNumber(self, nums1: List[int], nums2: List[int], k: int) -> List[int]:

        def getDeq(nums: List[int], q: int) -> Deque[int]:
            stack = []
            if q > 0:
                max_drop = len(nums) - q
                for num in nums:
                    while max_drop > 0 and stack and stack[-1] < num:
                        stack.pop()
                        max_drop -= 1
                    stack.append(num)
            return deque(stack[:q])

        def merge(a: Deque[int], b: Deque[int]) -> List[int]:
            output = []
            while a or b:
                if a > b:
                    output.append(a.popleft())
                else:
                    output.append(b.popleft())
            return output


        ans = []
        m, n = len(nums1), len(nums2)
        start, end = max(0, k - n), min(m, k)
        for i in range(start, end + 1):
            dq1, dq2 = getDeq(nums1, i), getDeq(nums2, k - i)
            ans = max(ans, merge(dq1, dq2))

        return ans
```

### 🐍 Python 2: Smal and fast solution on Python — [`Solution0321_CreateMaximumNumber_Approach2.py`](./Solution0321_CreateMaximumNumber_Approach2.py)

#### 📝 Explanation

**Intuition**

The problem requires forming the largest possible number by selecting exactly `k` elements from two arrays while preserving the relative order.
        The key challenge is to efficiently extract the maximum subsequence from each array and merge them in lexicographical order.

**Approach**

1. **Extract Maximum Subsequences**
    - For each possible split `(i, k-i)`, extract the **best `i` elements** from `nums1` and **best `k-i` elements** from `nums2`.
    - This is done using a monotonic stack-based approach (`getSubsequence`) in O(n).

2. **Merge Two Sequences**
    - The two extracted subsequences are merged into the largest lexicographical order (`merge` function).
    - Instead of comparing one element at a time, we select the max of remaining subsequences to maintain order.

3. **Keep Track of the Best Answer**
    - Iterate through all possible values of `i` (ensuring a valid split) and keep track of the **maximum sequence obtained**.

_Explanation source: [original post](https://leetcode.com/problems/create-maximum-number/solutions/6496258/)_

```python
class Solution0321_CreateMaximumNumber_Approach2:
    def maxNumber(self, nums1: List[int], nums2: List[int], k: int) -> List[int]:
        def getSubsequence(nums, k):
            stack = []
            drop = len(nums) - k
            for num in nums:
                while stack and drop and stack[-1] < num:
                    stack.pop()
                    drop -= 1
                stack.append(num)
            return stack[:k]

        def merge(nums1, nums2):
            return [max(nums1, nums2).pop(0) for _ in range(len(nums1) + len(nums2))]

        best = []
        for i in range(max(0, k - len(nums2)), min(k, len(nums1)) + 1):
            best = max(best, merge(getSubsequence(nums1, i), getSubsequence(nums2, k - i)))

        return best
```
