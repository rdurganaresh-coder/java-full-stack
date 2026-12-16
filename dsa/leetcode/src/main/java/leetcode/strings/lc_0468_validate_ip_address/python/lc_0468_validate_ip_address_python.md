[← Back to Strings](../../README.md)

# 🧩 #468 — Validate IP Address (Python)

## 📖 Problem Statement

Given a string `queryIP`, return `"IPv4"` if IP is a valid IPv4 address, `"IPv6"` if IP is a valid IPv6 address or `"Neither"` if IP is not a correct IP of any type.

**A valid IPv4** address is an IP in the form `"x_1.x_2.x_3.x_4"` where `0 <= x_i <= 255` and `x_i` **cannot contain** leading zeros. For example, `"192.168.1.1"` and `"192.168.1.0"` are valid IPv4 addresses while `"192.168.01.1"`, `"192.168.1.00"`, and `"192.168@1.1"` are invalid IPv4 addresses.

**A valid IPv6** address is an IP in the form `"x_1:x_2:x_3:x_4:x_5:x_6:x_7:x_8"` where:

  * `1 <= x_i.length <= 4`
  * `x_i` is a **hexadecimal string** which may contain digits, lowercase English letter (`'a'` to `'f'`) and upper-case English letters (`'A'` to `'F'`).
  * Leading zeros are allowed in `x_i`.



For example, "`2001:0db8:85a3:0000:0000:8a2e:0370:7334"` and "`2001:db8:85a3:0:0:8A2E:0370:7334"` are valid IPv6 addresses, while "`2001:0db8:85a3::8A2E:037j:7334"` and "`02001:0db8:85a3:0000:0000:8a2e:0370:7334"` are invalid IPv6 addresses.

**Example 1:**
    
    
    **Input:** queryIP = "172.16.254.1"
    **Output:** "IPv4"
    **Explanation:** This is a valid IPv4 address, return "IPv4".
    

**Example 2:**
    
    
    **Input:** queryIP = "2001:0db8:85a3:0:0:8A2E:0370:7334"
    **Output:** "IPv6"
    **Explanation:** This is a valid IPv6 address, return "IPv6".
    

**Example 3:**
    
    
    **Input:** queryIP = "256.256.256.256"
    **Output:** "Neither"
    **Explanation:** This is neither a IPv4 address nor a IPv6 address.
    

**Constraints:**

  * `queryIP` consists only of English letters, digits and the characters `'.'` and `':'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0468_ValidateIpAddress_Approach1_test.py`](../../../../../../test/python/strings/lc_0468_validate_ip_address/Solution0468_ValidateIpAddress_Approach1_test.py) · [`Solution0468_ValidateIpAddress_Approach2_test.py`](../../../../../../test/python/strings/lc_0468_validate_ip_address/Solution0468_ValidateIpAddress_Approach2_test.py) · [`Solution0468_ValidateIpAddress_Approach3_test.py`](../../../../../../test/python/strings/lc_0468_validate_ip_address/Solution0468_ValidateIpAddress_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0468_ValidateIpAddress_Approach1.py`](./Solution0468_ValidateIpAddress_Approach1.py)

```python
from ipaddress import ip_address, IPv6Address


class Solution0468_ValidateIpAddress_Approach1:
    def validIPAddress(self, IP: str) -> str:
        try:
            return "IPv6" if type(ip_address(IP)) is IPv6Address else "IPv4"
        except ValueError:
            return "Neither"
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0468_ValidateIpAddress_Approach2.py`](./Solution0468_ValidateIpAddress_Approach2.py)

```python
import re


class Solution0468_ValidateIpAddress_Approach2:
    chunkIPv4 = "([0-9]|[1-9][0-9]|1[0-9]{2}|2[0-4][0-9]|25[0-5])"
    patternIPv4 = "^(" + chunkIPv4 + "\\.){3}" + chunkIPv4 + "$"

    chunkIPv6 = "([0-9a-fA-F]{1,4})"
    patternIPv6 = "^(" + chunkIPv6 + "\\:){7}" + chunkIPv6 + "$"

    def validIPAddress(self, IP: str) -> str:
        if re.fullmatch(self.patternIPv4, IP):
            return "IPv4"
        if re.fullmatch(self.patternIPv6, IP):
            return "IPv6"
        return "Neither"
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0468_ValidateIpAddress_Approach3.py`](./Solution0468_ValidateIpAddress_Approach3.py)

```python
class Solution0468_ValidateIpAddress_Approach3:
    def validateIPv4(self, IP):
        nums = IP.split(".")
        for x in nums:
            # Validate integer in range (0, 255):
            # 1. length of chunk is between 1 and 3
            if len(x) == 0 or len(x) > 3:
                return "Neither"
            # 2. no extra leading zeros
            if x[0] == "0" and len(x) != 1:
                return "Neither"
            # 3. only digits are allowed
            if not x.isdigit():
                return "Neither"
            # 4. less than or equal to 255
            if int(x) > 255:
                return "Neither"
        return "IPv4"

    def validateIPv6(self, IP):
        nums = IP.split(":")
        hexdigits = "0123456789abcdefABCDEF"
        for x in nums:
            # Validate hexadecimal in range (0, 2**16):
            # 1. at least one and not more than 4 hexsigits in one chunk
            if len(x) == 0 or len(x) > 4:
                return "Neither"
            # 2. only hexdigits are allowed: 0-9, a-f, A-F
            for ch in x:
                if ch not in hexdigits:
                    return "Neither"
        return "IPv6"

    def validIPAddress(self, IP):
        if IP.count(".") == 3:
            return self.validateIPv4(IP)
        elif IP.count(":") == 7:
            return self.validateIPv6(IP)
        else:
            return "Neither"
```
