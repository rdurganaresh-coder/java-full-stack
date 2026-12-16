[← Back to Strings](../../README.md)

# 🧩 #482 — License Key Formatting (Python)

## 📖 Problem Statement

You are given a license key represented as a string `s` that consists of only alphanumeric characters and dashes. The string is separated into `n + 1` groups by `n` dashes. You are also given an integer `k`.

We want to reformat the string `s` such that each group contains exactly `k` characters, except for the first group, which could be shorter than `k` but still must contain at least one character. Furthermore, there must be a dash inserted between two groups, and you should convert all lowercase letters to uppercase.

Return _the reformatted license key_.

**Example 1:**
    
    
    **Input:** s = "5F3Z-2e-9-w", k = 4
    **Output:** "5F3Z-2E9W"
    **Explanation:** The string s has been split into two parts, each part has 4 characters.
    Note that the two extra dashes are not needed and can be removed.
    

**Example 2:**
    
    
    **Input:** s = "2-5g-3-J", k = 2
    **Output:** "2-5G-3J"
    **Explanation:** The string s has been split into three parts, each part has 2 characters except the first part as it could be shorter as mentioned above.
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of English letters, digits, and dashes `'-'`.
  * `1 <= k <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0482_LicenseKeyFormatting_Approach1_test.py`](../../../../../../test/python/strings/lc_0482_license_key_formatting/Solution0482_LicenseKeyFormatting_Approach1_test.py) · [`Solution0482_LicenseKeyFormatting_Approach2_test.py`](../../../../../../test/python/strings/lc_0482_license_key_formatting/Solution0482_LicenseKeyFormatting_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0482_LicenseKeyFormatting_Approach1.py`](./Solution0482_LicenseKeyFormatting_Approach1.py)

```python
class Solution0482_LicenseKeyFormatting_Approach1:
    def licenseKeyFormatting(self, s: str, k: int) -> str:
        n = len(s)
        count = 0
        ans = ['']
        for i in reversed(range(n)):
            if (s[i] != '-'):
                ans += s[i].upper()
                count = count + 1
                if (count == k):
                    count = 0
                    ans += '-'

        # Make sure that the last character is not a dash
        if (len(ans) > 0 and ans[len(ans)-1] == '-'):
            ans = ans[:-1]
        # Reversing the string
        ans = ans[::-1]
        result = "".join(ans)
        return result
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0482_LicenseKeyFormatting_Approach2.py`](./Solution0482_LicenseKeyFormatting_Approach2.py)

```python
class Solution0482_LicenseKeyFormatting_Approach2:
    def licenseKeyFormatting(self, s: str, k: int) -> str:
        total_chars = sum(1 for c in s if c != '-')
        size_of_first_group = total_chars % k
        if size_of_first_group == 0:
            size_of_first_group = k

        ans = []
        count = 0
        i = 0
        n = len(s)

        while i < n:
            if count == size_of_first_group:
                count = 0
                break
            if s[i] != '-':
                count += 1
                ans.append(s[i].upper())
            i += 1

        # This case will only appear if the value of k is greater than or equal to the total
        # number of alphanumeric characters in string s
        if i >= n:
            return "".join(ans)

        ans.append('-')
        while i < n:
            if s[i] != '-':
                # Whenever the count is equal to k, we put a '-' after each group
                if count == k:
                    ans.append('-')
                    count = 0
                ans.append(s[i].upper())
                count += 1
            i += 1

        return "".join(ans)
```
