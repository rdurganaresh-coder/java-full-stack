[← Back to Strings](../../README.md)

# 🧩 #3340 — Check Balanced String (Python)

## 📖 Problem Statement

You are given a string `num` consisting of only digits. A string of digits is called **balanced** if the sum of the digits at even indices is equal to the sum of digits at odd indices.

Return `true` if `num` is **balanced** , otherwise return `false`.

**Example 1:**

**Input:** num = "1234"

**Output:** false

**Explanation:**

  * The sum of digits at even indices is `1 + 3 == 4`, and the sum of digits at odd indices is `2 + 4 == 6`.
  * Since 4 is not equal to 6, `num` is not balanced.



**Example 2:**

**Input:** num = "24123"

**Output:** true

**Explanation:**

  * The sum of digits at even indices is `2 + 1 + 3 == 6`, and the sum of digits at odd indices is `4 + 2 == 6`.
  * Since both are equal the `num` is balanced.



**Constraints:**

  * `2 <= num.length <= 100`
  * `num` consists of digits only

---

## 🐍 Python Solutions

**Python tests:** [`Solution3340_CheckBalancedString_test.py`](../../../../../../test/python/strings/lc_3340_check_balanced_string/Solution3340_CheckBalancedString_test.py)

### 🐍 Python 1: Overcomplicated Python Solution🐍(watch to learn smth new) — [`Solution3340_CheckBalancedString.py`](./Solution3340_CheckBalancedString.py)

#### 📝 Explanation

**Intuition**

In a balanced string sum of all odd-places and even-places numbers is the same so their difference is **0**.

In writing the solution this article helped me: https://stackoverflow.com/questions/59092561/how-to-use-iterator-in-while-loop-statement-in-python

So we just add all numbers on even positions and subtract all numbers on odd positions and at the end check if we have 0 or not.

_Explanation source: [original post](https://leetcode.com/problems/check-balanced-string/solutions/6421778/)_

```python
class Solution3340_CheckBalancedString:
    def isBalanced(self, num: str) -> bool:
        it, ans = iter(num), 0
        while ((even := next(it, None)) is not None):
            ans += int(even) - (odd := int(next(it, 0)))
        return not ans
```
