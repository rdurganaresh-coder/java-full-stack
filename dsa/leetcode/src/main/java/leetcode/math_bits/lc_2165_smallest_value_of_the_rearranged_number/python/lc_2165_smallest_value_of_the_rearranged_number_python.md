[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2165 — Smallest Value of the Rearranged Number (Python)

## 📖 Problem Statement

You are given an integer `num.` **Rearrange** the digits of `num` such that its value is **minimized** and it does not contain **any** leading zeros.

Return _the rearranged number with minimal value_.

Note that the sign of the number does not change after rearranging the digits.

**Example 1:**
    
    
    **Input:** num = 310
    **Output:** 103
    **Explanation:** The possible arrangements for the digits of 310 are 013, 031, 103, 130, 301, 310. 
    The arrangement with the smallest value that does not contain any leading zeros is 103.
    

**Example 2:**
    
    
    **Input:** num = -7605
    **Output:** -7650
    **Explanation:** Some possible arrangements for the digits of -7605 are -7650, -6705, -5076, -0567.
    The arrangement with the smallest value that does not contain any leading zeros is -7650.
    

**Constraints:**

  * `-10^15 <= num <= 10^15`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2165_SmallestValueOfTheRearrangedNumber_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2165_smallest_value_of_the_rearranged_number/Solution2165_SmallestValueOfTheRearrangedNumber_Approach1_test.py) · [`Solution2165_SmallestValueOfTheRearrangedNumber_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2165_smallest_value_of_the_rearranged_number/Solution2165_SmallestValueOfTheRearrangedNumber_Approach2_test.py) · [`Solution2165_SmallestValueOfTheRearrangedNumber_Approach3_test.py`](../../../../../../test/python/math_bits/lc_2165_smallest_value_of_the_rearranged_number/Solution2165_SmallestValueOfTheRearrangedNumber_Approach3_test.py)

### 🐍 Python 1: Beats 100% 🔥|| Sort Digits || Python Solution — [`Solution2165_SmallestValueOfTheRearrangedNumber_Approach1.py`](./Solution2165_SmallestValueOfTheRearrangedNumber_Approach1.py)

#### 📝 Explanation

**🧠 Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
**Have two scenarios**

**1.** **What if the number is negative..?**
**2.** **What if the number is positive..?**

---

**🔍 Approach**

<!-- Describe your approach to solving the problem. -->
**num is zero**

Do nothing and return zero.

---

**num is negative**

1. Remove the sign.
2. Sort the digits in descending order.
3. Combine the sorted digits.
4. Reassign the original sign (i.e) -ve and return the value.

> For example, num = -7605.
**Step-1:** num = -num  =>  num = 7605
**Step-2:** num = ['7', '6', '5', '0']
**Step-3:** num = 7650
**Step-4:** num = -num => num = -7650

---

**num is positive**

1. Count number of zeroes in the num
2. Sort the digits in asc order.
3. The first leading zero is swapped with the first non zero digit.
4. Combining the digits.
5. Return the value.

> For example, num = 809123546.
**Step-1:** num = str(num) =>  num = "809123546"
**Step-2:** count = num.count("0")
**Step-3:** num = sorted(num) => num = ['0','1','2','3','4','5','6','8','9']
**Step-4:** num = ['1','0','2','3','4','5','6','8','9'] // swapped
**Step-5:** num = 102345689 // Final answer

---

**Complexity**

- **Time complexity:** $$O(Nlogn)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- **Space complexity:** $$O(N)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
- **Efficient Solution:
       ⏱ Beats 100% (0 ms) | 💾 Beats 61.90% (17.78 MB)**
**UpVote., If you find it helpful...**

---

_Explanation source: [original post](https://leetcode.com/problems/smallest-value-of-the-rearranged-number/solutions/6667943/)_

```python
class Solution2165_SmallestValueOfTheRearrangedNumber_Approach1:
    def smallestNumber(self, num: int) -> int:
        if num == 0:
            return 0
        elif num < 0:
            num = -num
            num = sorted(str(num), reverse = True)
            num = int(''.join(num))
            return -num
        else:
            num = str(num)
            count = num.count('0')
            num = sorted(num)
            num = num[count:count+1] + ['0']*count + num[count+1:]
            num = int(''.join(num))
            return num
```

### 🐍 Python 2: Smallest Value of the Rearranged Number — [`Solution2165_SmallestValueOfTheRearrangedNumber_Approach2.py`](./Solution2165_SmallestValueOfTheRearrangedNumber_Approach2.py)

```python
class Solution2165_SmallestValueOfTheRearrangedNumber_Approach2:
    def smallestNumber(self, num: int) -> int:
        if num==0:
            return 0
        if num<0:
            return -int("".join(sorted(str(-num),reverse=True)))
        number=sorted(str(num))
        if number[0]=='0':
            for i,d in enumerate(number):
                if d!='0':
                    number[0],number[i]=number[i],number[0]
                    break
        return int("".join(number))
```

### 🐍 Python 3: 🔢🧊 "Smallest Number Rearrangement" — Minimize by Sorting Digits 🧊🔢 — [`Solution2165_SmallestValueOfTheRearrangedNumber_Approach3.py`](./Solution2165_SmallestValueOfTheRearrangedNumber_Approach3.py)

#### 📝 Explanation

**Intuition**

To make a number smallest by rearranging its digits:

If the number is positive, sort digits in increasing order, with no leading zero.

If the number is negative, sort digits in decreasing order (after removing the -), then prepend - back.

**Approach**

1. Convert the number to a string to manipulate digits.

2. If it’s negative:

3. Sort from index 1 to end in descending order.

4. Return the negative number by converting back.

5. If it’s positive:

6. Sort in ascending order.

7. If the first digit is 0, swap with the first non-zero digit to avoid leading zeros.

8. Convert back to number and return.

**Complexity**

- Time complexity:
O(nlogn) — for sorting the digits

- Space complexity:
O(n) — for string representation and possible rearrangement

_Explanation source: [original post](https://leetcode.com/problems/smallest-value-of-the-rearranged-number/solutions/7052373/)_

```python
class Solution2165_SmallestValueOfTheRearrangedNumber_Approach3:
    def smallestNumber(self, num: int) -> int:
        if num == 0:
            return 0

        digits = list(str(abs(num)))
        if num < 0:
            digits.sort(reverse=True)
            return -int(''.join(digits))
        else:
            digits.sort()
            if digits[0] != '0':
                return int(''.join(digits))
            for i in range(1, len(digits)):
                if digits[i] != '0':
                    digits[0], digits[i] = digits[i], digits[0]
                    break
            return int(''.join(digits))
```
