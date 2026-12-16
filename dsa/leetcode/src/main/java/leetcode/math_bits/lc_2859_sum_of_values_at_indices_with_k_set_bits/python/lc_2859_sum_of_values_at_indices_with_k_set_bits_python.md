[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2859 — Sum of Values at Indices With K Set Bits (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` and an integer `k`.

Return _an integer that denotes the**sum** of elements in _`nums` _whose corresponding**indices** have **exactly** _`k` _set bits in their binary representation._

The **set bits** in an integer are the `1`'s present when it is written in binary.

  * For example, the binary representation of `21` is `10101`, which has `3` set bits.



**Example 1:**
    
    
    **Input:** nums = [5,10,1,5,2], k = 1
    **Output:** 13
    **Explanation:** The binary representation of the indices are: 
    0 = 000_2
    1 = 001_2
    2 = 010_2
    3 = 011_2
    4 = 100_2 
    Indices 1, 2, and 4 have k = 1 set bits in their binary representation.
    Hence, the answer is nums[1] + nums[2] + nums[4] = 13.

**Example 2:**
    
    
    **Input:** nums = [4,3,2,1], k = 2
    **Output:** 1
    **Explanation:** The binary representation of the indices are:
    0 = 00_2
    1 = 01_2
    2 = 10_2
    3 = 11_2
    Only index 3 has k = 2 set bits in its binary representation.
    Hence, the answer is nums[3] = 1.
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i] <= 10^5`
  * `0 <= k <= 10`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2859_SumOfValuesAtIndicesWithKSetBits_test.py`](../../../../../../test/python/math_bits/lc_2859_sum_of_values_at_indices_with_k_set_bits/Solution2859_SumOfValuesAtIndicesWithKSetBits_test.py)

### 🐍 Python 1: Popcount Each Index by Halving | C++ Java Python JS — [`Solution2859_SumOfValuesAtIndicesWithKSetBits.py`](./Solution2859_SumOfValuesAtIndicesWithKSetBits.py)

#### 📝 Explanation

**Intuition**

**The condition is on the index, not the value.** So walk the indices, count how many 1 bits each one has, and keep `nums[i]` exactly when that count is `k`.

Counting bits is the schoolbook base conversion: the last bit is `x % 2`, and `x /= 2` drops it.

**Approach**

For each `i`, copy it into `x`, set `cnt = 0`, and while `x != 0` add `x % 2` to the count and halve `x`. If `cnt == k`, add `nums[i]` to `ans`.

For `nums = [5,10,1,5,2]` and `k = 1`, the indices in binary are `000, 001, 010, 011, 100`; indices 1, 2 and 4 have one set bit. The answer is **10 + 1 + 2 = 13**.

*What about `k = 10`?* Every index is below 1000, and an index needs at least 1023 to have ten 1 bits, so the answer is 0. The largest count below 1000 is 9 (for example 511).

*Can `ans` overflow?* No. The most indices below 1000 sharing one bit count is 252 (count 5), and `252 * 10^5` is about `2.5 * 10^7`, well inside `int`.

**Complexity**

- Time complexity: $O(n \log n)$ -- each index takes about $\log_2 i$ halvings
- Space complexity: $O(1)$

_Explanation source: [original post](https://leetcode.com/problems/sum-of-values-at-indices-with-k-set-bits/solutions/8591910/)_

```python
class Solution2859_SumOfValuesAtIndicesWithKSetBits:
    def sumIndicesWithKSetBits(self, nums: List[int], k: int) -> int:
        n, ans = len(nums), 0
        for i in range(n):
            x = i
            cnt = 0
            while x != 0:
                if x % 2 == 1:
                    cnt += 1
                x //= 2
            if cnt == k:
                ans += nums[i]
        return ans
```
