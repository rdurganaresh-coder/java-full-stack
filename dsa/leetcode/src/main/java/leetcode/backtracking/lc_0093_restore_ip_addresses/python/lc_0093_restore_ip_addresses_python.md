[← Back to Backtracking](../../README.md)

# 🧩 #93 — Restore IP Addresses (Python)

## 📖 Problem Statement

A **valid IP address** consists of exactly four integers separated by single dots. Each integer is between `0` and `255` (**inclusive**) and cannot have leading zeros.

  * For example, `"0.1.2.201"` and `"192.168.1.1"` are **valid** IP addresses, but `"0.011.255.245"`, `"192.168.1.312"` and `"192.168@1.1"` are **invalid** IP addresses.



Given a string `s` containing only digits, return _all possible valid IP addresses that can be formed by inserting dots into_`s`. You are **not** allowed to reorder or remove any digits in `s`. You may return the valid IP addresses in **any** order.

**Example 1:**
    
    
    **Input:** s = "25525511135"
    **Output:** ["255.255.11.135","255.255.111.35"]
    

**Example 2:**
    
    
    **Input:** s = "0000"
    **Output:** ["0.0.0.0"]
    

**Example 3:**
    
    
    **Input:** s = "101023"
    **Output:** ["1.0.10.23","1.0.102.3","10.1.0.23","10.10.2.3","101.0.2.3"]
    

**Constraints:**

  * `1 <= s.length <= 20`
  * `s` consists of digits only.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0093_RestoreIpAddresses_Approach1_test.py`](../../../../../../test/python/backtracking/lc_0093_restore_ip_addresses/Solution0093_RestoreIpAddresses_Approach1_test.py) · [`Solution0093_RestoreIpAddresses_Approach2_test.py`](../../../../../../test/python/backtracking/lc_0093_restore_ip_addresses/Solution0093_RestoreIpAddresses_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0093_RestoreIpAddresses_Approach1.py`](./Solution0093_RestoreIpAddresses_Approach1.py)

```python
class Solution0093_RestoreIpAddresses_Approach1(object):
    # method to check if a part of the string is within the range 0-255,
    # returns True if part is within range 0-255 else False
    def valid(self, s, start, length):
        return length == 1 or (
            s[start] != "0"
            and (length < 3 or s[start : start + length] <= "255")
        )

    # main helper method to solve the problem by backtracking
    def helper(self, s, startIndex, dots, ans):
        remainingLength = len(s) - startIndex
        remainingNumberOfIntegers = 4 - len(dots)
        if (
            remainingLength > remainingNumberOfIntegers * 3
            or remainingLength < remainingNumberOfIntegers
        ):
            return
        if len(dots) == 3:
            if self.valid(s, startIndex, remainingLength):
                temp = ""
                last = 0
                for dot in dots:
                    temp += s[last : last + dot] + "."
                    last += dot
                temp += s[startIndex:]
                ans.append(temp)
            return
        for curPos in range(1, min(4, remainingLength + 1)):
            dots.append(curPos)
            if self.valid(s, startIndex, curPos):
                self.helper(s, startIndex + curPos, dots, ans)
            dots.pop()

    # main method called by leetcode
    def restoreIpAddresses(self, s):
        answer = []
        self.helper(s, 0, [], answer)
        return answer
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0093_RestoreIpAddresses_Approach2.py`](./Solution0093_RestoreIpAddresses_Approach2.py)

```python
class Solution0093_RestoreIpAddresses_Approach2:
    def restoreIpAddresses(self, s):
        def valid(s, start, length):
            if start >= len(s):
                return False
            return length == 1 or (
                s[start] != "0"
                and (length < 3 or int(s[start : start + length]) <= 255)
            )

        ans = []
        length = len(s)
        for len1 in range(max(1, length - 9), min(4, length - 2) + 1):
            if not valid(s, 0, len1):
                continue
            for len2 in range(
                max(1, length - len1 - 6), min(4, length - len1 - 1) + 1
            ):
                if not valid(s, len1, len2):
                    continue
                for len3 in range(
                    max(1, length - len1 - len2 - 3),
                    min(4, length - len1 - len2) + 1,
                ):
                    if valid(s, len1 + len2, len3) and valid(
                        s, len1 + len2 + len3, length - len1 - len2 - len3
                    ):
                        ans.append(
                            s[:len1]
                            + "."
                            + s[len1 : len1 + len2]
                            + "."
                            + s[len1 + len2 : len1 + len2 + len3]
                            + "."
                            + s[len1 + len2 + len3 :]
                        )
        return ans
```
