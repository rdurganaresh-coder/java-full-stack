[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2598 — Smallest Missing Non-negative Integer After Operations (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` and an integer `value`.

In one operation, you can add or subtract `value` from any element of `nums`.

  * For example, if `nums = [1,2,3]` and `value = 2`, you can choose to subtract `value` from `nums[0]` to make `nums = [-1,2,3]`.



The MEX (minimum excluded) of an array is the smallest missing **non-negative** integer in it.

  * For example, the MEX of `[-1,2,3]` is `0` while the MEX of `[1,0,3]` is `2`.



Return _the maximum MEX of_`nums` _after applying the mentioned operation**any number of times**_.

**Example 1:**
    
    
    **Input:** nums = [1,-10,7,13,6,8], value = 5
    **Output:** 4
    **Explanation:** One can achieve this result by applying the following operations:
    - Add value to nums[1] twice to make nums = [1,**_0_** ,7,13,6,8]
    - Subtract value from nums[2] once to make nums = [1,0,**_2_** ,13,6,8]
    - Subtract value from nums[3] twice to make nums = [1,0,2,**_3_** ,6,8]
    The MEX of nums is 4. It can be shown that 4 is the maximum MEX we can achieve.
    

**Example 2:**
    
    
    **Input:** nums = [1,-10,7,13,6,8], value = 7
    **Output:** 2
    **Explanation:** One can achieve this result by applying the following operation:
    - subtract value from nums[2] once to make nums = [1,-10,_**0**_ ,13,6,8]
    The MEX of nums is 2. It can be shown that 2 is the maximum MEX we can achieve.
    

**Constraints:**

  * `1 <= nums.length, value <= 10^5`
  * `-10^9 <= nums[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2598_smallest_missing_non_negative_integer_after_operations/Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach1_test.py) · [`Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2598_smallest_missing_non_negative_integer_after_operations/Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach2_test.py) · [`Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach3_test.py`](../../../../../../test/python/math_bits/lc_2598_smallest_missing_non_negative_integer_after_operations/Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach1.py`](./Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach1.py)

```python
class Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach1:
    def findSmallestInteger(self, nums: List[int], value: int) -> int:
        mp = Counter(x % value for x in nums)
        mex = 0
        while mp[mex % value] > 0:
            mp[mex % value] -= 1
            mex += 1
        return mex
```

### 🐍 Python 2: 🧮 O(N) | 100% BEATS | C++ | JAVA | PYTHON | JAVASCRIPT | — [`Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach2.py`](./Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach2.py)

#### 📝 Explanation

**💡 Intuition**

The key idea is that adding or subtracting value any number of times doesn’t change a number’s remainder modulo value.
So, each number in nums can represent all integers that share the same remainder when divided by value.
We just need to track how many numbers exist for each remainder — then find the smallest integer we can’t form using those counts. 🚀

**🧩 Approach**

1. 🔢 Create an array remainderCount of size value to store the frequency of each remainder.

2. ➕ For each num in nums, compute its normalized remainder as
((num % value) + value) % value (this ensures the remainder is non-negative).

3. 📊 Increment the frequency of that remainder.

4. 🧠 Starting from result = 0, repeatedly check if there’s still a number available for the remainder result % value.

    - If yes, decrement that remainder’s count and increment result.

    - If no, result is the smallest non-negative integer that can’t be formed.

5. ✅ Return result.
**Complexity**

- **Time complexity : O(n) —** We process each element once and then increment result linearly until we find the answer.

- **Space complexity : O(value) —** We use an array of size value to track remainder counts.

_Explanation source: [original post](https://leetcode.com/problems/smallest-missing-non-negative-integer-after-operations/solutions/7278429/)_

```python
class Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach2:
    def findSmallestInteger(self, nums: list[int], value: int) -> int:
        remainder_count = [0] * value

        for num in nums:
            rem = ((num % value) + value) % value
            remainder_count[rem] += 1

        result = 0
        while remainder_count[result % value] > 0:
            remainder_count[result % value] -= 1
            result += 1

        return result
```

### 🐍 Python 3: 2-pass with modulo value||beats 100% — [`Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach3.py`](./Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Use Greedy. Count `mod[x( mod value)]` for x in nums
Then find the first `i` such that `--mod[i%value]<0`
**Approach**

<!-- Describe your approach to solving the problem. -->
2-pass solution:
1. construct `mod` by using a loop
2. Proceed the 2nd loop:

3. Add a Python code.
**Why does the Greedy method work?**

For simplicity let v=value, suppose `mod[i%v]=f` with $i \pmod{v}=x$ after the computation after the 1st loop, then those $f$ numbers $x, x+v, x+2v, \cdots, x+(f-1)v$ would be in the list by Greedy, they all can not not be the MEX. The MEX is first one what is running out the container `mod`.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(100000)$
**Code|C++ 0ms beats 100%**

**Similar LC's question 41. First Missing Positive**

The hard question is also solved https://leetcode.com/problems/first-missing-positive/solutions/4925682/cyclic-sort-by-adding-1-integer-vs-index-as-seen-bit-manip-11ms-beats-99-84/

_Explanation source: [original post](https://leetcode.com/problems/smallest-missing-non-negative-integer-after-operations/solutions/7278422/)_

```python
class Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach3:
    def findSmallestInteger(self, nums: List[int], value: int) -> int:
        n=len(nums)
        mod=[0]*value
        for x in nums:
            x%=value
            if x<0: x+=value
            mod[x]+=1
        for i in range(n):
            j=i%value
            mod[j]-=1
            if (mod[j]<0): return i
        return n
```
