[← Back to Strings](../../README.md)

# 🧩 #3114 — Latest Time You Can Obtain After Replacing Characters (Python)

## 📖 Problem Statement

You are given a string `s` representing a 12-hour format time where some of the digits (possibly none) are replaced with a `"?"`.

12-hour times are formatted as `"HH:MM"`, where `HH` is between `00` and `11`, and `MM` is between `00` and `59`. The earliest 12-hour time is `00:00`, and the latest is `11:59`.

You have to replace **all** the `"?"` characters in `s` with digits such that the time we obtain by the resulting string is a **valid** 12-hour format time and is the **latest** possible.

Return _the resulting string_.

**Example 1:**

**Input:** s = "1?:?4"

**Output:** "11:54"

**Explanation:** The latest 12-hour format time we can achieve by replacing `"?"` characters is `"11:54"`.

**Example 2:**

**Input:** s = "0?:5?"

**Output:** "09:59"

**Explanation:** The latest 12-hour format time we can achieve by replacing `"?"` characters is `"09:59"`.

**Constraints:**

  * `s.length == 5`
  * `s[2]` is equal to the character `":"`.
  * All characters except `s[2]` are digits or `"?"` characters.
  * The input is generated such that there is **at least** one time between `"00:00"` and `"11:59"` that you can obtain after replacing the `"?"` characters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3114_LatestTimeYouCanObtainAfterReplacingCharacters_Approach1_test.py`](../../../../../../test/python/strings/lc_3114_latest_time_you_can_obtain_after_replacing_characters/Solution3114_LatestTimeYouCanObtainAfterReplacingCharacters_Approach1_test.py) · [`Solution3114_LatestTimeYouCanObtainAfterReplacingCharacters_Approach2_test.py`](../../../../../../test/python/strings/lc_3114_latest_time_you_can_obtain_after_replacing_characters/Solution3114_LatestTimeYouCanObtainAfterReplacingCharacters_Approach2_test.py)

### 🐍 Python 1: 3114. Latest Time You Can Obtain After Repl..., Time complexity: O(1), Space complexity: O(1) — [`Solution3114_LatestTimeYouCanObtainAfterReplacingCharacters_Approach1.py`](./Solution3114_LatestTimeYouCanObtainAfterReplacingCharacters_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/latest-time-you-can-obtain-after-replacing-characters/solutions/6178720/)_

```python
class Solution3114_LatestTimeYouCanObtainAfterReplacingCharacters_Approach1:
    def findLatestTime(self, time_str):
        len_time_str = len(time_str)

        ret_val = ''

        i = 0
        while (i < len_time_str):
            c = time_str[i]
            if (c == '?'):
                if (i == 0):
                    if (time_str[i+1] == '?'):
                        ret_val += '1'
                    elif (time_str[i+1] in ('0', '1')):
                        ret_val += '1'
                    else:
                        ret_val += '0'
                elif (i == 1):
                    if (time_str[i-1] == '?'):
                        ret_val += '1'
                    elif (time_str[i-1] in ('0')):
                        ret_val += '9'
                    elif (time_str[i-1] in ('1')):
                        ret_val += '1'
                    else:
                        ret_val += '0'
                elif (i == 3):
                    ret_val += '5'
                elif (i == 4):
                    ret_val += '9'
            else:
                ret_val += c

            i += 1

        return ret_val
```

### 🐍 Python 2: 5 Lines — [`Solution3114_LatestTimeYouCanObtainAfterReplacingCharacters_Approach2.py`](./Solution3114_LatestTimeYouCanObtainAfterReplacingCharacters_Approach2.py)

#### 📝 Explanation

**Complexity**

- Time: $$O(1)$$
- Space: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/latest-time-you-can-obtain-after-replacing-characters/solutions/7654902/)_

```python
class Solution3114_LatestTimeYouCanObtainAfterReplacingCharacters_Approach2:
    def findLatestTime(self, s: str) -> str:
        hh, mm = [list(part) for part in s.split(":")]
        if hh[0] == "?":
            hh[0] = "1" if hh[1] in "01?" else "0"
        if hh[1] == "?":
            hh[1] = "1" if hh[0] == "1" else "9"
        return ":".join(
            [
                "".join(hh),
                "".join(v if mm[i] == "?" else mm[i] for i, v in enumerate(["5", "9"])),
            ]
        )
```
