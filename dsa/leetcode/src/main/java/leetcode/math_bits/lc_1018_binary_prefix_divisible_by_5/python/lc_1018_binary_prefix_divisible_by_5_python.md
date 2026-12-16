[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1018 — Binary Prefix Divisible By 5 (Python)

## 📖 Problem Statement

You are given a binary array `nums` (**0-indexed**).

We define `x_i` as the number whose binary representation is the subarray `nums[0..i]` (from most-significant-bit to least-significant-bit).

  * For example, if `nums = [1,0,1]`, then `x_0 = 1`, `x_1 = 2`, and `x_2 = 5`.



Return _an array of booleans_`answer` _where_`answer[i]`_is_`true` _if_`x_i` _is divisible by_`5`.

**Example 1:**
    
    
    **Input:** nums = [0,1,1]
    **Output:** [true,false,false]
    **Explanation:** The input numbers in binary are 0, 01, 011; which are 0, 1, and 3 in base-10.
    Only the first number is divisible by 5, so answer[0] is true.
    

**Example 2:**
    
    
    **Input:** nums = [1,1,1]
    **Output:** [false,false,false]
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `nums[i]` is either `0` or `1`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1018_BinaryPrefixDivisibleBy5_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1018_binary_prefix_divisible_by_5/Solution1018_BinaryPrefixDivisibleBy5_Approach1_test.py) · [`Solution1018_BinaryPrefixDivisibleBy5_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1018_binary_prefix_divisible_by_5/Solution1018_BinaryPrefixDivisibleBy5_Approach2_test.py) · [`Solution1018_BinaryPrefixDivisibleBy5_Approach3_test.py`](../../../../../../test/python/math_bits/lc_1018_binary_prefix_divisible_by_5/Solution1018_BinaryPrefixDivisibleBy5_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1018_BinaryPrefixDivisibleBy5_Approach1.py`](./Solution1018_BinaryPrefixDivisibleBy5_Approach1.py)

```python
class Solution1018_BinaryPrefixDivisibleBy5_Approach1:
    def prefixesDivBy5(self, nums: List[int]) -> List[bool]:
        answer = list()
        prefix = 0
        for num in nums:
            prefix = ((prefix << 1) + num) % 5
            answer.append(prefix == 0)
        return answer
```

### 🐍 Python 2: ☠️Super Easy Solution☠️Beats 99.20% 🔥🔥 — [`Solution1018_BinaryPrefixDivisibleBy5_Approach2.py`](./Solution1018_BinaryPrefixDivisibleBy5_Approach2.py)

#### 📝 Explanation

**Intuition**

We are basically forming a binary number one bit at a time.
Whenever a new bit comes in, the value of the number becomes:

value = value * 2 + bit

But this number keeps growing, and we don’t actually need the full number.
We only need to know whether the current prefix is divisible by 5.

To avoid overflow :

Instead of storing the whole binary number, we just keep track of its remainder mod 5.
If the remainder becomes 0, that prefix is divisible by 5.

(value * 2 + bit) % 5

keeps the remainder correct even if the number becomes huge.

**Why multiplying by 2 = left shift**

Binary is base-2.
So every digit’s place value is a power of 2.

If we have a binary number like:

1011 (which is 11 in decimal)
It means: 1 * 8 + 0 * 4 + 1 * 2 + 1 * 1

Now multiply by 2:
11 * 2 = 22

Binary of 22 is:
10110
Notice we just added a 0 at the end — the whole number shifted left.

After we shift left by multiplying by 2,
we simply add the new bit (ele) to attach it at the end.

**Approach**

Maintain a val = 0, which stores the current remainder of the prefix mod 5.

For each bit:

Update the prefix: val = (val * 2 + ele) % 5

If val == 0, prefix is divisible by 5 → add true
Else → add false

Return the boolean list.
**Complexity**

- Time complexity: O(n)
- Space complexity: O(1)

_Explanation source: [original post](https://leetcode.com/problems/binary-prefix-divisible-by-5/solutions/7370868/)_

```python
class Solution1018_BinaryPrefixDivisibleBy5_Approach2:
    def prefixesDivBy5(self, nums):
        ans = []
        val = 0
        for bit in nums:
            val = (val * 2 + bit) % 5
            ans.append(val == 0)
        return ans
```

### 🐍 Python 3:  most-significant-bit first->1 line->NO %5|beats 100% — [`Solution1018_BinaryPrefixDivisibleBy5_Approach3.py`](./Solution1018_BinaryPrefixDivisibleBy5_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Very typical  most-significant-bit first algorithm.

Py3 code is 1-liner.
Implementations: C,C++,Py3,Java,Rust
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `msb=0` `n=|nums|`
2. declare `vector<bool> ans(n)`
3. Proceed the loop for most-significant-bit first algorithm as follow:

4. Add Python 1-liner.
5. Add a `std::for_each` solution
6. Add a version without any mod 5 (%5) operations.
7. Add a C code.
8. Add a Java code with %5 which is much faster than the version without %5's.
9. Add a Rust code
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
Extra: $O(1)$
**Code |C C++ Rust 0ms|Java 3ms**

**Python 1-liner**

**C++ std::for_each|0ms**

_Explanation source: [original post](https://leetcode.com/problems/binary-prefix-divisible-by-5/solutions/7370379/)_

```python
class Solution1018_BinaryPrefixDivisibleBy5_Approach3:
    def prefixesDivBy5(self, nums: List[int]) -> List[bool]:
        return (msb:=0) or [((msb:=((msb<<1)+x)%5)==0) for x in nums ]
```
