[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #2231 — Largest Number After Digit Swaps by Parity (Python)

## 📖 Problem Statement

You are given a positive integer `num`. You may swap any two digits of `num` that have the same **parity** (i.e. both odd digits or both even digits).

Return _the**largest** possible value of _`num` _after**any** number of swaps._

**Example 1:**
    
    
    **Input:** num = 1234
    **Output:** 3412
    **Explanation:** Swap the digit 3 with the digit 1, this results in the number 3214.
    Swap the digit 2 with the digit 4, this results in the number 3412.
    Note that there may be other sequences of swaps but it can be shown that 3412 is the largest possible number.
    Also note that we may not swap the digit 4 with the digit 1 since they are of different parities.
    

**Example 2:**
    
    
    **Input:** num = 65875
    **Output:** 87655
    **Explanation:** Swap the digit 8 with the digit 6, this results in the number 85675.
    Swap the first digit 5 with the digit 7, this results in the number 87655.
    Note that there may be other sequences of swaps but it can be shown that 87655 is the largest possible number.
    

**Constraints:**

  * `1 <= num <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2231_LargestNumberAfterDigitSwapsByParity_Approach1_test.py`](../../../../../../test/python/heaps/lc_2231_largest_number_after_digit_swaps_by_parity/Solution2231_LargestNumberAfterDigitSwapsByParity_Approach1_test.py) · [`Solution2231_LargestNumberAfterDigitSwapsByParity_Approach2_test.py`](../../../../../../test/python/heaps/lc_2231_largest_number_after_digit_swaps_by_parity/Solution2231_LargestNumberAfterDigitSwapsByParity_Approach2_test.py) · [`Solution2231_LargestNumberAfterDigitSwapsByParity_Approach3_test.py`](../../../../../../test/python/heaps/lc_2231_largest_number_after_digit_swaps_by_parity/Solution2231_LargestNumberAfterDigitSwapsByParity_Approach3_test.py)

### 🐍 Python 1: Choose Between Hashmap & List — [`Solution2231_LargestNumberAfterDigitSwapsByParity_Approach1.py`](./Solution2231_LargestNumberAfterDigitSwapsByParity_Approach1.py)

```python
class Solution2231_LargestNumberAfterDigitSwapsByParity_Approach1:
    def largestInteger(self, num: int) -> int:
        # digits = list(str(num))
        # odd = {}
        # even = {}
        # for i,d in enumerate(digits):
        #     d = int(d)
        #     if d % 2 == 1:
        #         odd[i] = d
        #     else:
        #         even[i] = d

        # odd_values = sorted(odd.values(), reverse = True)
        # even_values = sorted(even.values(), reverse = True)
        # ans = [0] * len(digits)

        # for i, index in enumerate(odd):
        #     ans[index] = odd_values[i]

        # for i, index in enumerate(even):
        #     ans[index] = even_values[i]

        # return int("".join(map(str, ans)))

        odd = []
        even = []
        digits = list(str(num))
        for d in digits:
            d = int(d)
            if d % 2 == 1:
                odd.append(d)
            else:
                even.append(d)
        even.sort(reverse = True)
        odd.sort(reverse = True)
        odd_pointer, even_pointer = 0, 0
        ans = ""
        for d in digits:
            if int(d) % 2 == 1:
                ans += str(odd[odd_pointer])
                odd_pointer += 1
            else:
                ans += str(even[even_pointer])
                even_pointer += 1
        return int(ans)
```

### 🐍 Python 2: Largest Number After Digit Swaps by Parity — [`Solution2231_LargestNumberAfterDigitSwapsByParity_Approach2.py`](./Solution2231_LargestNumberAfterDigitSwapsByParity_Approach2.py)

#### 📝 Explanation

**Intuition**

We want the largest number possible by swapping digits of the same parity.
Odd digits can only swap with odd, and even with even.
To maximize the number:
- Sort all odd digits in descending order
- Sort all even digits in descending order
- Reconstruct the number by picking the largest available odd/even digit at each position

This is a greedy approach: always place the largest possible digit at each position respecting parity.

**Approach**

1. Convert `num` to a list of digits
2. Separate odd and even digits, sort each descending
3. Iterate through the original digits:
   - If digit is odd → take the next largest odd digit
   - If digit is even → take the next largest even digit
4. Join the digits to form the final number and return it

**Complexity**

- Time Complexity: O(n log n), n = number of digits (sorting)
- Space Complexity: O(n), storing odd and even digits

_Explanation source: [original post](https://leetcode.com/problems/largest-number-after-digit-swaps-by-parity/solutions/7744399/)_

```python
class Solution2231_LargestNumberAfterDigitSwapsByParity_Approach2:
    def largestInteger(self, num: int) -> int:
        digits = [int(d) for d in str(num)]

        odd = sorted([d for d in digits if d % 2 == 1],reverse=True)
        even = sorted([d for d in digits if d % 2 == 0],reverse=True)

        res = []
        odd_idx,even_idx = 0,0

        for d in digits:
            if d % 2 == 1:
                res.append(odd[odd_idx])
                odd_idx += 1
            else:
                res.append(even[even_idx])
                even_idx += 1

        return int(''.join(map(str,res)))
```

### 🐍 Python 3: Beats 100% simple Python code🏎️ — [`Solution2231_LargestNumberAfterDigitSwapsByParity_Approach3.py`](./Solution2231_LargestNumberAfterDigitSwapsByParity_Approach3.py)

#### 📝 Explanation

**Intuition**

- We want to form the largest possible integer by rearranging the digits while keeping even digits in even positions and odd digits in odd positions.
- A natural approach is to sort even and odd digits separately in descending order and then place them according to the original parity.

**Approach**

Convert the number to a list of digits.
Separate digits into even and odd lists.

Sort both lists in descending order.
Iterate over the original digits:

If the digit is even → pick the largest remaining even digit.
If the digit is odd → pick the largest remaining odd digit.

Combine the digits back into an integer.

**Complexity**

- Time complexity: **O(n log n)** due to sorting the even and odd digits separately.

- Space complexity: **O(n)** for storing digits, evens, odds, and the answer list.

_Explanation source: [original post](https://leetcode.com/problems/largest-number-after-digit-swaps-by-parity/solutions/7194159/)_

```python
class Solution2231_LargestNumberAfterDigitSwapsByParity_Approach3:
    def largestInteger(self, num: int) -> int:
        if num<10:
            return num

        digits = [int(n) for n in str(num)]
        evens = [n for n in digits if n%2==0]
        odds = [n for n in digits if n%2]

        evens.sort(reverse = True)
        odds.sort(reverse = True)
        ans = []

        for n in digits:
            if n%2:
                ans.append(odds.pop(0))
            else:
                ans.append(evens.pop(0))


        return int("".join(str(i) for i in ans))
```
