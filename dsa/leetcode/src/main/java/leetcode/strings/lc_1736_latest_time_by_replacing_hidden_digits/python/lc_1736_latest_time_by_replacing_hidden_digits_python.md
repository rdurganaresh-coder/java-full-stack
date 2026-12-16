[← Back to Strings](../../README.md)

# 🧩 #1736 — Latest Time by Replacing Hidden Digits (Python)

## 📖 Problem Statement

You are given a string `time` in the form of ` hh:mm`, where some of the digits in the string are hidden (represented by `?`).

The valid times are those inclusively between `00:00` and `23:59`.

Return _the latest valid time you can get from_ `time` _by replacing the hidden_ _digits_.

**Example 1:**
    
    
    **Input:** time = "2?:?0"
    **Output:** "23:50"
    **Explanation:** The latest hour beginning with the digit '2' is 23 and the latest minute ending with the digit '0' is 50.
    

**Example 2:**
    
    
    **Input:** time = "0?:3?"
    **Output:** "09:39"
    

**Example 3:**
    
    
    **Input:** time = "1?:22"
    **Output:** "19:22"
    

**Constraints:**

  * `time` is in the format `hh:mm`.
  * It is guaranteed that you can produce a valid time from the given string.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1736_LatestTimeByReplacingHiddenDigits_Approach1_test.py`](../../../../../../test/python/strings/lc_1736_latest_time_by_replacing_hidden_digits/Solution1736_LatestTimeByReplacingHiddenDigits_Approach1_test.py) · [`Solution1736_LatestTimeByReplacingHiddenDigits_Approach2_test.py`](../../../../../../test/python/strings/lc_1736_latest_time_by_replacing_hidden_digits/Solution1736_LatestTimeByReplacingHiddenDigits_Approach2_test.py)

### 🐍 Python 1: 1736. Latest Time by Replacing Hidden Digits, Time complexity: O(1), Space complexity: O(1) — [`Solution1736_LatestTimeByReplacingHiddenDigits_Approach1.py`](./Solution1736_LatestTimeByReplacingHiddenDigits_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(1)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/latest-time-by-replacing-hidden-digits/solutions/6164870/)_

```python
class Solution1736_LatestTimeByReplacingHiddenDigits_Approach1:
    def maximumTime(self, time_str):
        len_time_str = len(time_str)

        ret_val = ''

        i = 0
        while (i < len_time_str):
            c = time_str[i]
            if (c == '?'):
                if (i == 0):
                    if (time_str[i+1] == '?'):
                        ret_val += '2'
                    elif (time_str[i+1] in ('0', '1', '2', '3')):
                        ret_val += '2'
                    else:
                        ret_val += '1'
                elif (i == 1):
                    if (time_str[i-1] == '?'):
                        ret_val += '3'
                    elif (time_str[i-1] in ('0', '1')):
                        ret_val += '9'
                    else:
                        ret_val += '3'
                elif (i == 3):
                    ret_val += '5'
                elif (i == 4):
                    ret_val += '9'
            else:
                ret_val += c

            i += 1

        return ret_val
```

### 🐍 Python 2: Optimal Solution in Python, Java, C# (Beats 100%) — [`Solution1736_LatestTimeByReplacingHiddenDigits_Approach2.py`](./Solution1736_LatestTimeByReplacingHiddenDigits_Approach2.py)

#### 📝 Explanation

It's just labyrinth of `if-else` statements

**Complexity**

- Time complexity: $O(1)$ there's always 5 characters including ":" in `time`
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $O(1)$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/latest-time-by-replacing-hidden-digits/solutions/7234949/)_

```python
class Solution1736_LatestTimeByReplacingHiddenDigits_Approach2:
    def maximumTime(self, time: str) -> str:

        result = ""

        # Add first digit
        if time[0] == '?':
            if time[1] in "456789":
                result += "1"
            else:
                result += '2'
        else:
            result += time[0]

        # Second digit
        if time[1] == "?":
            if result[0] == "2":
                result += '3'
            else:
                result += '9'
        else:
            result += time[1]

        result += ":"

        # Third digit
        if time[3] == "?":
            result += "5"
        else:
            result += time[3]

        if time[4] == "?":
            result += "9"
        else:
            result += time[4]

        return result
```
