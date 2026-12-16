[← Back to Dynamic Programming](../../README.md)

# 🧩 #3041 — Maximize Consecutive Elements in an Array After Modification (Python)

## 📖 Problem Statement

You are given a **0-indexed** array `nums` consisting of **positive** integers.

Initially, you can increase the value of **any** element in the array by **at most** `1`.

After that, you need to select **one or more** elements from the final array such that those elements are **consecutive** when sorted in increasing order. For example, the elements `[3, 4, 5]` are consecutive while `[3, 4, 6]` and `[1, 1, 2, 3]` are not.

Return _the**maximum** number of elements that you can select_.

**Example 1:**
    
    
    **Input:** nums = [2,1,5,1,1]
    **Output:** 3
    **Explanation:** We can increase the elements at indices 0 and 3. The resulting array is nums = [3,1,5,2,1].
    We select the elements [_**3**_ ,_**1**_ ,5,_**2**_ ,1] and we sort them to obtain [1,2,3], which are consecutive.
    It can be shown that we cannot select more than 3 consecutive elements.

**Example 2:**
    
    
    **Input:** nums = [1,4,7,10]
    **Output:** 1
    **Explanation:** The maximum consecutive elements that we can select is 1.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach1_test.py`](../../../../../../test/python/dp/lc_3041_maximize_consecutive_elements_in_an_array_after_modification/Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach1_test.py) · [`Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach2_test.py`](../../../../../../test/python/dp/lc_3041_maximize_consecutive_elements_in_an_array_after_modification/Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach2_test.py) · [`Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach3_test.py`](../../../../../../test/python/dp/lc_3041_maximize_consecutive_elements_in_an_array_after_modification/Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach1.py`](./Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach1.py)

```python
class Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach1:
    def maxSelectedElements(self, nums: List[int]) -> int:
        nums.sort()
        dp = {}
        ans = 0
        for x in nums:
            dp[x + 1] = max(dp.get(x + 1, 0), dp.get(x, 0) + 1)
            dp[x] = max(dp.get(x, 0), dp.get(x - 1, 0) + 1)
            ans = max(ans, dp[x], dp[x + 1])
        return ans
```

### 🐍 Python 2: ✅ Keep or Bump | Beats 100% — [`Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach2.py`](./Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach2.py)

#### 📝 Explanation

**Sort, then grow runs.**
Every number ends up as  or , and we want the longest run of consecutive values. After sorting, a number can only extend a run that ends just below it.

Here's Example 1 sorted , each row one number with its two choices:

**The best run ending at each value.**
Let  be the longest run ending at . A number  either moves up and extends the run ending at , or stays and extends the run ending at :

**Bump first.**
The bump has to read  before this same number writes it, otherwise one number counts twice. Example 1, sorted:

But we can do better.

**Only two runs can still grow | Beats 100%**

Every later number is at least , so it can only build on the runs ending at  and . Keep just those two,  and , and update them by the gap to the next number:

_Explanation source: [original post](https://leetcode.com/problems/maximize-consecutive-elements-in-an-array-after-modification/solutions/8618454/)_

```python
class Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach2:
    def maxSelectedElements(self, nums: list[int]) -> int:
        best = keep = bump = 1
        last = -10
        for x in sorted(nums):
            match x - last:
                case 0: bump = keep + 1  # x repeat: bump it on top of keep
                case 1: keep, bump = keep + 1, bump + 1  # x extends keep, x + 1 extends bump
                case 2: keep, bump = bump + 1, 1  # x extends bump, x + 1 starts over
                case _: keep = bump = 1
            best, last = max(best, keep, bump), x
        return best
```

### 🐍 Python 3: God is Great 530 — [`Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach3.py`](./Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/maximize-consecutive-elements-in-an-array-after-modification/solutions/8618554/)_

```python
class Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach3:
    def maxSelectedElements(self, nums: List[int]) -> int:
        nums.sort()
        n = len(nums)
        ans = 1
        DP = {}

        for num in nums:
            a, b = 1, 1
            if num - 1 in DP:
                a = DP[num - 1] + 1

            if num in DP:
                b = DP[num] + 1

            DP[num] = max(DP.get(num, 0), a)
            DP[num + 1] = max(DP.get(num + 1, 0), b)

            ans = max(ans, max(DP[num], DP[num + 1]))

        return ans
```
