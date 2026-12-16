[← Back to Strings](../../README.md)

# 🧩 #2496 — Maximum Value of a String in an Array (Python)

## 📖 Problem Statement

The **value** of an alphanumeric string can be defined as:

  * The **numeric** representation of the string in base `10`, if it comprises of digits **only**.
  * The **length** of the string, otherwise.



Given an array `strs` of alphanumeric strings, return _the**maximum value** of any string in _`strs`.

**Example 1:**
    
    
    **Input:** strs = ["alic3","bob","3","4","00000"]
    **Output:** 5
    **Explanation:** 
    - "alic3" consists of both letters and digits, so its value is its length, i.e. 5.
    - "bob" consists only of letters, so its value is also its length, i.e. 3.
    - "3" consists only of digits, so its value is its numeric equivalent, i.e. 3.
    - "4" also consists only of digits, so its value is 4.
    - "00000" consists only of digits, so its value is 0.
    Hence, the maximum value is 5, of "alic3".
    

**Example 2:**
    
    
    **Input:** strs = ["1","01","001","0001"]
    **Output:** 1
    **Explanation:** 
    Each string in the array has value 1. Hence, we return 1.
    

**Constraints:**

  * `1 <= strs.length <= 100`
  * `1 <= strs[i].length <= 9`
  * `strs[i]` consists of only lowercase English letters and digits.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2496_MaximumValueOfAStringInAnArray_test.py`](../../../../../../test/python/strings/lc_2496_maximum_value_of_a_string_in_an_array/Solution2496_MaximumValueOfAStringInAnArray_test.py)

### 🐍 Python 1: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡ — [`Solution2496_MaximumValueOfAStringInAnArray.py`](./Solution2496_MaximumValueOfAStringInAnArray.py)

#### 📝 Explanation

**Intuition**

When I first read this problem, I realized that each string needs to be evaluated differently based on its content. If it's purely alphabetic, we use its length. If it's purely numeric, we convert it to an integer. Otherwise (mixed alphanumeric), we use its length. We need to track the maximum value across all strings.

**Approach**

The solution follows these steps:
1. Initialize a variable `mcount` to 0 to track the maximum value found
2. Iterate through each string in the `strs` list
3. For each string, determine its type:
   - If it contains only letters (checked with `isalpha()`), calculate its value as its length
   - If it contains only digits (checked with `isdigit()`), convert it to an integer for its value
   - If it's mixed (contains both letters and numbers), use its length as the value
4. Update `mcount` to be the maximum of the current `mcount` and the string's value
5. After checking all strings, return the maximum value found

For example, with `strs = ["alic3","bob","3","4","00000"]`:
- "alic3": mixed → length = 5
- "bob": alphabetic → length = 3
- "3": numeric → value = 3
- "4": numeric → value = 4
- "00000": numeric → value = 0
- Maximum: 5

**Complexity**

- Time complexity: $$O(n \cdot m)$$ Where `n` is the number of strings and `m` is the average length of each string. We iterate through all strings, and for each string, `isalpha()` and `isdigit()` check each character, which takes $$O(m)$$ time.

- Space complexity: $$O(1)$$ We only use a single variable to track the maximum value. No additional data structures are needed.

_Explanation source: [original post](https://leetcode.com/problems/maximum-value-of-a-string-in-an-array/solutions/7262239/)_

```python
class Solution2496_MaximumValueOfAStringInAnArray:
    def maximumValue(self, strs):
        mcount = 0
        for i in strs:
            if i.isalpha():
                mcount = max(mcount, len(i))
            elif i.isdigit():
                mcount = max(mcount, int(i))
            else:
                mcount = max(mcount, len(i))
        return mcount
```
