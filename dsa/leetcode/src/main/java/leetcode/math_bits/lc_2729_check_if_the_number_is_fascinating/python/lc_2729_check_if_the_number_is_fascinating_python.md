[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2729 — Check if The Number is Fascinating (Python)

## 📖 Problem Statement

You are given an integer `n` that consists of exactly `3` digits.

We call the number `n` **fascinating** if, after the following modification, the resulting number contains all the digits from `1` to `9` **exactly** once and does not contain any `0`'s:

  * **Concatenate** `n` with the numbers `2 * n` and `3 * n`.



Return `true` _if_`n` _is fascinating, or_`false` _otherwise_.

**Concatenating** two numbers means joining them together. For example, the concatenation of `121` and `371` is `121371`.

**Example 1:**
    
    
    **Input:** n = 192
    **Output:** true
    **Explanation:** We concatenate the numbers n = 192 and 2 * n = 384 and 3 * n = 576. The resulting number is 192384576. This number contains all the digits from 1 to 9 exactly once.
    

**Example 2:**
    
    
    **Input:** n = 100
    **Output:** false
    **Explanation:** We concatenate the numbers n = 100 and 2 * n = 200 and 3 * n = 300. The resulting number is 100200300. This number does not satisfy any of the conditions.
    

**Constraints:**

  * `100 <= n <= 999`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2729_CheckIfTheNumberIsFascinating_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2729_check_if_the_number_is_fascinating/Solution2729_CheckIfTheNumberIsFascinating_Approach1_test.py) · [`Solution2729_CheckIfTheNumberIsFascinating_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2729_check_if_the_number_is_fascinating/Solution2729_CheckIfTheNumberIsFascinating_Approach2_test.py) · [`Solution2729_CheckIfTheNumberIsFascinating_Approach3_test.py`](../../../../../../test/python/math_bits/lc_2729_check_if_the_number_is_fascinating/Solution2729_CheckIfTheNumberIsFascinating_Approach3_test.py)

### 🐍 Python 1: 2729. Check if The Number is Fascinating, Time complexity: O(N), Space complexity: O(N) — [`Solution2729_CheckIfTheNumberIsFascinating_Approach1.py`](./Solution2729_CheckIfTheNumberIsFascinating_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/check-if-the-number-is-fascinating/solutions/6177189/)_

```python
from collections import defaultdict

class Solution2729_CheckIfTheNumberIsFascinating_Approach1:
    def isFascinating(self, num):
        two_times_num = 2 * num
        three_times_num = 3 * num

        nums_concatenation = str(num) + str(two_times_num) + str(three_times_num)
        digit_to_freq_map = defaultdict(int)
        for d in nums_concatenation:
            digit_to_freq_map[d] += 1
            if (digit_to_freq_map[d] > 1):
                return False

        return len(set(range(1, 9 + 1)).difference(set([int(d) for d in list(nums_concatenation)]))) == 0
```

### 🐍 Python 2: Hash Table + Bit Manipulation — [`Solution2729_CheckIfTheNumberIsFascinating_Approach2.py`](./Solution2729_CheckIfTheNumberIsFascinating_Approach2.py)

#### 📝 Explanation

**Intuition**

A fascinating number should contain each digit from 1 to 9 exactly once after concatenating: `n`, `2n`, `3n`. Build one string from these three numbers.
Check that:
- it does not contain '0'
- every digit appears exactly once.

Using Counter makes it easy to count digit frequencies.

**Approach**

We will compute `2n` and `3n` using bit manipulations.

- **Multiplication by 2**

A power of two has only one bit set to 1 in its binary representation.
For example:

`1 -> 0001`
`2 -> 0010`
`4 -> 0100`
`8 -> 1000`

In other words, by shifting the bit we multiply by 2:
`0001 << 1 = 0010`
`0010 << 1 = 0100`
`0100 << 1 = 1000`

So we use `n << 1` in the algorithm

- **Multiplication by 3**

To multiply a number by 3 using bitwise operations, use shift and addition:
`(n << 1) + n`

And then we count:

- Convert all numbers to strings and concatenate them
- Count the frequency of each digit using Counter.
- If any digit appears more than once, return False.
- Otherwise, return True.

**Complexity**

- Time complexity:
$$O(1)$$ - all operations work on a constant-sized input

- Space complexity:
$$O(1)$$ - Counter stores frequencies for at most 10 digits (0-9), which is constant extra space

The input size is bounded (the number is always three-digit), and all operations are performed on at most 9 digits.

_Explanation source: [original post](https://leetcode.com/problems/check-if-the-number-is-fascinating/solutions/8172294/)_

```python
class Solution2729_CheckIfTheNumberIsFascinating_Approach2:
    def isFascinating(self, n: int) -> bool:
        n1 = n << 1
        n2 = (n << 1) + n
        n = str(n) + str(n1) + str(n2)

        freq = Counter(n)
        if '0' in freq:
            return False
        for i in freq:
            if freq[i] == 0 or freq[i] > 1:
                return False

        return True
```

### 🐍 Python 3: 🌟 Beats 100% | Python3 One Line 💯🔥🗿 — [`Solution2729_CheckIfTheNumberIsFascinating_Approach3.py`](./Solution2729_CheckIfTheNumberIsFascinating_Approach3.py)

```python
class Solution2729_CheckIfTheNumberIsFascinating_Approach3:
    def isFascinating(self, n: int) -> bool:
        return sorted(str(n) + str(2 * n) + str(3 * n)) == ['1', '2', '3', '4', '5', '6', '7', '8', '9']
```
