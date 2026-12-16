[← Back to Strings](../../README.md)

# 🧩 #65 — Valid Number (Python)

## 📖 Problem Statement

Given a string `s`, return whether `s` is a **valid number**.  
  
For example, all the following are valid numbers: `"2", "0089", "-0.1", "+3.14", "4.", "-.9", "2e10", "-90E3", "3e+7", "+6e-1", "53.5e93", "-123.456e789"`, while the following are not valid numbers: `"abc", "1a", "1e", "e3", "99e2.5", "--6", "-+3", "95a54e53"`.

Formally, a **valid number** is defined using one of the following definitions:

  1. An **integer number** followed by an **optional exponent**.
  2. A **decimal number** followed by an **optional exponent**.



An **integer number** is defined with an **optional sign** `'-'` or `'+'` followed by **digits**.

A **decimal number** is defined with an **optional sign** `'-'` or `'+'` followed by one of the following definitions:

  1. **Digits** followed by a **dot** `'.'`.
  2. **Digits** followed by a **dot** `'.'` followed by **digits**.
  3. A **dot** `'.'` followed by **digits**.



An **exponent** is defined with an **exponent notation** `'e'` or `'E'` followed by an **integer number**.

The **digits** are defined as one or more digits.

**Example 1:**

**Input:** s = "0"

**Output:** true

**Example 2:**

**Input:** s = "e"

**Output:** false

**Example 3:**

**Input:** s = "."

**Output:** false

**Constraints:**

  * `1 <= s.length <= 20`
  * `s` consists of only English letters (both uppercase and lowercase), digits (`0-9`), plus `'+'`, minus `'-'`, or dot `'.'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0065_ValidNumber_Approach1_test.py`](../../../../../../test/python/strings/lc_0065_valid_number/Solution0065_ValidNumber_Approach1_test.py) · [`Solution0065_ValidNumber_Approach2_test.py`](../../../../../../test/python/strings/lc_0065_valid_number/Solution0065_ValidNumber_Approach2_test.py)

### 🐍 Python 1: Best Solution for Arrays, String 🚀 in C++, Python and Java || 100% working — [`Solution0065_ValidNumber_Approach1.py`](./Solution0065_ValidNumber_Approach1.py)

#### 📝 Explanation

**Intuition 🤔**

We need to check if a given **string** represents a **valid number**! 🔢
It can have digits, `+`, `-`, `.`, and `e/E` for scientific notation. 🧪

**Approach 🚀**

- Track if we've seen a **dot (`.`)** ✅
- Track if we've seen an **'e' or 'E'** ✅
- Ensure correct placements of **signs (+/-)** ✅
- Ensure there are **valid digits** before and after `e/E` ✅

**Complexity ⏳**

- **Time Complexity:** $$O(n)$$ ✅
- **Space Complexity:** $$O(1)$$ ✅

**Connect with me on LinkedIn for more insights! 🌟 Link in bio**

_Explanation source: [original post](https://leetcode.com/problems/valid-number/solutions/6356788/)_

```python
class Solution0065_ValidNumber_Approach1:
    def isNumber(self, s: str) -> bool:
        isdot, ise, nums = False, False, False
        for i, c in enumerate(s):
            if c.isdigit():
                nums = True
            elif c in "+-":
                if i > 0 and s[i - 1] not in "eE":
                    return False
            elif c in "eE":
                if ise or not nums:
                    return False
                ise, nums = True, False
            elif c == ".":
                if isdot or ise:
                    return False
                isdot = True
            else:
                return False
        return nums
```

### 🐍 Python 2: Simple Number Validation Using "float()" method 😸 — [`Solution0065_ValidNumber_Approach2.py`](./Solution0065_ValidNumber_Approach2.py)

#### 📝 Explanation

**Intuition**

Python's `float()` function can check if a string can be converted into a number.

If `float(s)` works, the string is a valid number.

The only issue is `0`, because Python treats `0.0` as `False`.

So `float(s) == 0` is also checked to make sure values like `"0"` are accepted.

Python also accepts `nan` and `infinity` as floats, but they are not valid numbers for this problem.

Both of those words contain the letter `n`, in lowercase or uppercase, so the check `not ('n' in s or 'N' in s)` rejects `"nan"`, `"NaN"`, `"inf"`, `"Infinity"` and `"INFINITY"` in one go.

**Approach**

1. Try converting the string into a float.
2. Accept the value if it is non-zero.
3. Also accept it if the value is `0`.
4. Reject strings containing `'n'` or `'N'` to avoid `nan` and `infinity` in any letter case.
5. If `float()` raises an error, return `False`.

**Complexity**

- Time complexity: O(n), where `n` is the length of the string.
- Space complexity: O(1).

**✨ Stay Tuned!**

***More simple & clever solutions are coming your way!
Keep coding, keep learning, and stay tuned for the next one, unya! 🌸***

_Explanation source: [original post](https://leetcode.com/problems/valid-number/solutions/8472265/)_

```python
class Solution0065_ValidNumber_Approach2:
    def isNumber(self, s: str) -> bool:
        try:
            return (float(s) or float(s) == 0) and not ('n' in s or 'N' in s)
        except:
            return False
```
