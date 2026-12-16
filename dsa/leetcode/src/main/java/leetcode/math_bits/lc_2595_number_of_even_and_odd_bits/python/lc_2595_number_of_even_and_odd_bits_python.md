[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2595 — Number of Even and Odd Bits (Python)

## 📖 Problem Statement

You are given a **positive** integer `n`.

Let `even` denote the number of even indices in the binary representation of `n` with value 1.

Let `odd` denote the number of odd indices in the binary representation of `n` with value 1.

Note that bits are indexed from **right to left** in the binary representation of a number.

Return the array `[even, odd]`.

**Example 1:**

**Input:** n = 50

**Output:** [1,2]

**Explanation:**

The binary representation of 50 is `110010`.

It contains 1 on indices 1, 4, and 5.

**Example 2:**

**Input:** n = 2

**Output:** [0,1]

**Explanation:**

The binary representation of 2 is `10`.

It contains 1 only on index 1.

**Constraints:**

  * `1 <= n <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2595_NumberOfEvenAndOddBits_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2595_number_of_even_and_odd_bits/Solution2595_NumberOfEvenAndOddBits_Approach1_test.py) · [`Solution2595_NumberOfEvenAndOddBits_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2595_number_of_even_and_odd_bits/Solution2595_NumberOfEvenAndOddBits_Approach2_test.py)

### 🐍 Python 1: 2595. Number of Even and Odd Bits, Time complexity: O(N), Space complexity: O(N) — [`Solution2595_NumberOfEvenAndOddBits_Approach1.py`](./Solution2595_NumberOfEvenAndOddBits_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/number-of-even-and-odd-bits/solutions/6176533/)_

```python
class Solution2595_NumberOfEvenAndOddBits_Approach1:
    def evenOddBit(self, num):
        binary_num = format(num, 'b')

        count_even_bits = len([i for i in range(0, len(binary_num)) if i % 2 == 0 and list(reversed(binary_num))[i] == '1'])
        count_odd_bits = len([i for i in range(0, len(binary_num)) if i % 2 != 0 and list(reversed(binary_num))[i] == '1'])

        return [count_even_bits, count_odd_bits]
```

### 🐍 Python 2: [Python3] Simple solutions with explanation (string, bit manipulation) — [`Solution2595_NumberOfEvenAndOddBits_Approach2.py`](./Solution2595_NumberOfEvenAndOddBits_Approach2.py)

#### 📝 Explanation

The logic behind is based on the observation that the least significant group of ones can be determined by checking whether the least significant bit of n is a '1' or a '0'. Similarly, the next group of ones can be determined by checking the second least significant bit, and so on.
We count adjacent groups of ones, starting from the most significant bit to the least significant bit. If the current index is even and the value is '1', increment the first element of the list, otherwise, if the current index is odd and the value is also '1', increment the second element of the list.

Same story, but now with bitwise operations. Inside the while loop, we add the least significant bit of **n** to the appropriate element in the list based on the value of **i**: if i == 0, we add the least significant bit to the first element of the list, otherwise, we add it to the second element of the list. Next, we **right shift** n by one bit, removes the least significant bit of n. Finally, we use **XOR** i with 1 to flips the value of i between 0 and 1.

_Explanation source: [original post](https://leetcode.com/problems/number-of-even-and-odd-bits/solutions/3315038/)_

```python
class Solution2595_NumberOfEvenAndOddBits_Approach2:
    def evenOddBit(self, n: int) -> List[int]:
        ans = [0, 0]

        for idx, val in enumerate(bin(n)[2:][::-1]):
            if idx % 2 == 0 and val == '1':
                ans[0] += 1
            elif idx % 2 == 1 and val == '1':
                ans[1] += 1

        return ans
```
