[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3309 — Maximum Possible Number by Binary Concatenation (Python)

## 📖 Problem Statement

You are given an array of integers `nums` of size 3.

Return the **maximum** possible number whose _binary representation_ can be formed by **concatenating** the _binary representation_ of **all** elements in `nums` in some order.

**Note** that the binary representation of any number _does not_ contain leading zeros.

**Example 1:**

**Input:** nums = [1,2,3]

**Output:** 30

**Explanation:**

Concatenate the numbers in the order `[3, 1, 2]` to get the result `"11110"`, which is the binary representation of 30.

**Example 2:**

**Input:** nums = [2,8,16]

**Output:** 1296

**Explanation:**

Concatenate the numbers in the order `[2, 8, 16]` to get the result `"10100010000"`, which is the binary representation of 1296.

**Constraints:**

  * `nums.length == 3`
  * `1 <= nums[i] <= 127`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3309_MaximumPossibleNumberByBinaryConcatenation_test.py`](../../../../../../test/python/math_bits/lc_3309_maximum_possible_number_by_binary_concatenation/Solution3309_MaximumPossibleNumberByBinaryConcatenation_test.py)

### 🐍 Python 1: PYTHON USING CUSTOM SORT — [`Solution3309_MaximumPossibleNumberByBinaryConcatenation.py`](./Solution3309_MaximumPossibleNumberByBinaryConcatenation.py)

#### 📝 Explanation

All we have to do is to sort the binary representations of given numbers such that they'll be sorted based on their concatenation value.

Step by step:
1. Convert the list of nums to the list of binary representations using bin() and slice with [2:] to remove "0b" at the beginning.
2. Sort the resulting list using compare() function that we have just defined (google to understand how it works).
3. Join all the values to get a single string.
4. Convert it to a number with base 2 using int("your string", 2).

**PLEASE UPVOTE IF IT WAS HELPFUL <3**

_Explanation source: [original post](https://leetcode.com/problems/maximum-possible-number-by-binary-concatenation/solutions/5882148/)_

```python
class Solution3309_MaximumPossibleNumberByBinaryConcatenation:
    def maxGoodNumber(self, nums: List[int]) -> int:

        def compare(x, y):
            if x + y > y + x:
                return -1
            else:
                return 1

        return int("".join(sorted([bin(num)[2:] for num in nums], key=cmp_to_key(compare))), 2)
```
