[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #3364 — Minimum Positive Sum Subarray (Python)

## 📖 Problem Statement

You are given an integer array `nums` and **two** integers `l` and `r`. Your task is to find the **minimum** sum of a **subarray** whose size is between `l` and `r` (inclusive) and whose sum is greater than 0.

Return the **minimum** sum of such a subarray. If no such subarray exists, return -1.

A **subarray** is a contiguous **non-empty** sequence of elements within an array.

**Example 1:**

**Input:** nums = [3, -2, 1, 4], l = 2, r = 3

**Output:** 1

**Explanation:**

The subarrays of length between `l = 2` and `r = 3` where the sum is greater than 0 are:

  * `[3, -2]` with a sum of 1
  * `[1, 4]` with a sum of 5
  * `[3, -2, 1]` with a sum of 2
  * `[-2, 1, 4]` with a sum of 3



Out of these, the subarray `[3, -2]` has a sum of 1, which is the smallest positive sum. Hence, the answer is 1.

**Example 2:**

**Input:** nums = [-2, 2, -3, 1], l = 2, r = 3

**Output:** -1

**Explanation:**

There is no subarray of length between `l` and `r` that has a sum greater than 0. So, the answer is -1.

**Example 3:**

**Input:** nums = [1, 2, 3, 4], l = 2, r = 4

**Output:** 3

**Explanation:**

The subarray `[1, 2]` has a length of 2 and the minimum sum greater than 0. So, the answer is 3.

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= l <= r <= nums.length`
  * `-1000 <= nums[i] <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3364_MinimumPositiveSumSubarray_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_3364_minimum_positive_sum_subarray/Solution3364_MinimumPositiveSumSubarray_Approach1_test.py) · [`Solution3364_MinimumPositiveSumSubarray_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_3364_minimum_positive_sum_subarray/Solution3364_MinimumPositiveSumSubarray_Approach2_test.py) · [`Solution3364_MinimumPositiveSumSubarray_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_3364_minimum_positive_sum_subarray/Solution3364_MinimumPositiveSumSubarray_Approach3_test.py)

### 🐍 Python 1: ✅ Just Above Zero | From Brute Force to O(n log n) | Beats 100% — [`Solution3364_MinimumPositiveSumSubarray_Approach1.py`](./Solution3364_MinimumPositiveSumSubarray_Approach1.py)

#### 📝 Explanation

**1. Brute Force | O(nr)**

Let's start from a brute force: try every subarray. Fix the start  and extend the end  one number at a time, so the sum grows by one number per step instead of being recomputed. A subarray counts once its length  reaches , and there's no point extending it past .

**Complexity**

$$O(nr)$$ Time and $$O(1)$$ Space.

----

**2. One Window per Length | O(nr) -> O(n(r - l + 1))**

**The brute force walks every length below , and those never count.**
So fix the length  first, from  to . All subarrays of length  form one window sliding to the right: each step adds the number that comes in and subtracts the one that leaves.

**Complexity**

$$O(n \cdot (r - l + 1))$$ Time, $$O(1)$$ Space.

**With prefix sums, every subarray is one subtraction.**
Let , the sum of the first  numbers. The subarray of length  that starts at  sums to , so two loops cover all of them: every length  from  to , and every start . What's left is to take the smallest positive sum, or  if there is none.

**Complexity**

$$O(n \cdot (r - l + 1))$$ Time, $$O(n)$$ Space for the prefix sums.

----

**3. Sorted Window of Starts | O(nlogn)**

**Prefix sums turn a subarray into a pair of indices.**
The subarray sums toand its length is .

**Fix the end .**
The starts that fit are  from  to . We want  positive and as small as possible, so  should be the largest value still below .

**That's a lookup in a sorted list.**
Keep the prefix sums of all starts that fit in a  and bisect for . The value right before that position is the largest one below it.  also stops before any value equal to , which would give a sum of . As  moves one step right, one start comes in () and one drops out ().

Example 1, , , :

The list holds the prefix sums of the starts, not indices. The smallest is .

Go, JavaScript and TypeScript have no built-in sorted set, so I dropped them here. With , the $$O(nr)$$ solutions above are fast enough anyway.

**Complexity**

$$O(n \log n)$$ Time and $$O(n)$$ Space.

**Bonus: The Fastest in Python | Beats 100%**

[submission](https://leetcode.com/problems/minimum-positive-sum-subarray/submissions/2195548442/)

**Same idea, different container.**
The sorted window of starts doesn't need a . A plain list kept sorted with the  module does the same job:  puts the start that enters in its place,  finds the start that leaves, and  drops it.

**The window moves the same way.**
Here  hands over  and , so the start that enters is . Let  be how many starts fit one end. Once , the start , which is , leaves.

**Why it's the fastest in Python.**
In CPython, most of the time goes into Python-level steps, not into the big-O.  is written in Python, so every ,  and  runs a chain of Python code.  and  from  are single C calls. Inserting into the middle of a list does shift the values after it, but that's one  in C, and here it moves about  pointers at most.

**The catch: it only wins while the window is small.**
The shifts make the worst case $$O(n \cdot (r - l + 1))$$. With ,  and , it takes about , against  for . Here , so the shifts never matter.

**Complexity**

$$O(n \cdot (r - l + 1))$$ Time in the worst case ($$O(n \log n)$$ comparisons, the rest is shifting) and $$O(n)$$ Space.

_Explanation source: [original post](https://leetcode.com/problems/minimum-positive-sum-subarray/solutions/8611914/)_

```python
class Solution3364_MinimumPositiveSumSubarray_Approach1:
    def minimumSumSubarray(self, nums: list[int], l: int, r: int) -> int:
        pre = [0, *accumulate(nums)]  # pre[i] = sum(nums[:i])
        sums = (pre[i + k] - pre[i] for k in range(l, r + 1) for i in range(len(pre) - k))  # every subarray of length k
        return min((s for s in sums if s > 0), default=-1)
```

### 🐍 Python 2: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution3364_MinimumPositiveSumSubarray_Approach2.py`](./Solution3364_MinimumPositiveSumSubarray_Approach2.py)

#### 📝 Explanation

---

**Approach**

1. Initialize `ans` with `INT_MAX` to store the smallest valid sum.
2. Use the outer loop to pick each starting index `i`.
3. Set `sum = 0` and use the inner loop to extend the subarray.
4. Add each element to the running sum.
5. Calculate the current subarray length.
6. If the length is between `l` and `r` and the sum is positive, update `ans`.
7. Return `-1` if no valid sum is found; otherwise, return `ans`.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-positive-sum-subarray/solutions/8611975/)_

```python
class Solution3364_MinimumPositiveSumSubarray_Approach2:
    def minimumSumSubarray(self, nums: List[int], l: int, r: int) -> int:
        n = len(nums)
        ans = float('inf')
        for i in range(n):
            s = 0
            for j in range(i, n):
                s += nums[j]
                length = j - i + 1
                if l <= length <= r and s > 0:
                    ans = min(ans, s)
        return -1 if ans == float('inf') else ans
```

### 🐍 Python 3: God is Great 524 — [`Solution3364_MinimumPositiveSumSubarray_Approach3.py`](./Solution3364_MinimumPositiveSumSubarray_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-positive-sum-subarray/solutions/8612010/)_

```python
class Solution3364_MinimumPositiveSumSubarray_Approach3:
    def minimumSumSubarray(self, nums: List[int], l: int, r: int) -> int:

        n, mn = len(nums), inf
        acc = list(accumulate(nums, initial = 0))

        for left in range(n):
            for rght in range(left+1, n+1):

                sm, length = acc[rght] - acc[left], rght - left
                if l <= length <= r and 0 < sm < mn: mn = sm 

        return -1 if mn == inf else mn
```
