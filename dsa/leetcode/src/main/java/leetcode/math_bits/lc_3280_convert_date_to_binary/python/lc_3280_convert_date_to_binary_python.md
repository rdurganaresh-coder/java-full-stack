[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3280 — Convert Date to Binary (Python)

## 📖 Problem Statement

You are given a string `date` representing a Gregorian calendar date in the `yyyy-mm-dd` format.

`date` can be written in its binary representation obtained by converting year, month, and day to their binary representations without any leading zeroes and writing them down in `year-month-day` format.

Return the **binary** representation of `date`.

**Example 1:**

**Input:** date = "2080-02-29"

**Output:** "100000100000-10-11101"

**Explanation:**

100000100000, 10, and 11101 are the binary representations of 2080, 02, and 29 respectively.

**Example 2:**

**Input:** date = "1900-01-01"

**Output:** "11101101100-1-1"

**Explanation:**

11101101100, 1, and 1 are the binary representations of 1900, 1, and 1 respectively.

**Constraints:**

  * `date.length == 10`
  * `date[4] == date[7] == '-'`, and all other `date[i]`'s are digits.
  * The input is generated such that `date` represents a valid Gregorian calendar date between Jan 1^st, 1900 and Dec 31^st, 2100 (both inclusive).

---

## 🐍 Python Solutions

**Python tests:** [`Solution3280_ConvertDateToBinary_test.py`](../../../../../../test/python/math_bits/lc_3280_convert_date_to_binary/Solution3280_ConvertDateToBinary_test.py)

### 🐍 Python 1: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡ — [`Solution3280_ConvertDateToBinary.py`](./Solution3280_ConvertDateToBinary.py)

#### 📝 Explanation

**Intuition**

When I first read this problem, I noticed that we need to convert each component of the date (year, month, day) into its binary representation. The natural approach is to split the date by the dash separator, convert each part to binary, and then reconstruct the date format with dashes.

**Approach**

The solution processes the date string in these steps:
1. Split the date string by '-' to separate year, month, and day components
2. Iterate through each component
3. Convert each component to an integer, then to binary using `bin()` function
4. The `bin()` function returns a string like '0b1010', so we slice from index 2 onwards to remove the '0b' prefix
5. Add each binary representation to our result string
6. Add dashes between components (but not after the last one)
7. Return the final binary date string

This approach maintains the date format while converting each numeric part to binary.

**Complexity**

- Time complexity: $$O(n)$$
  where n is the total number of digits across all date components. We iterate through the date components and perform string operations that depend on the number of digits.

- Space complexity: $$O(n)$$
  where n is the length of the resulting binary string. We store the split date components and build the result string.

_Explanation source: [original post](https://leetcode.com/problems/convert-date-to-binary/solutions/7279503/)_

```python
class Solution3280_ConvertDateToBinary:
    def convertDateToBinary(self, date):
        s = ""
        dates = date.split('-')
        length = len(dates)
        for i in range(length):
            inte = bin(int(dates[i]))[2:]
            s += str(inte)
            if i != length-1:
                s += '-'
        return s
```
