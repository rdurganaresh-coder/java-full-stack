[← Back to Strings](../../README.md)

# 🧩 #1108 — Defanging an IP Address (Python)

## 📖 Problem Statement

Given a valid (IPv4) IP `address`, return a defanged version of that IP address.

A _defanged IP address_ replaces every period `"."` with `"[.]"`.

**Example 1:**
    
    
    **Input:** address = "1.1.1.1"

    **Output:** "1[.]1[.]1[.]1"

    

**Example 2:**
    
    
    **Input:** address = "255.100.50.0"

    **Output:** "255[.]100[.]50[.]0"

    

**Constraints:**

  * The given `address` is a valid IPv4 address.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1108_DefangingAnIpAddress_Approach1_test.py`](../../../../../../test/python/strings/lc_1108_defanging_an_ip_address/Solution1108_DefangingAnIpAddress_Approach1_test.py) · [`Solution1108_DefangingAnIpAddress_Approach2_test.py`](../../../../../../test/python/strings/lc_1108_defanging_an_ip_address/Solution1108_DefangingAnIpAddress_Approach2_test.py)

### 🐍 Python 1: 😼 6 Major Languages + A little secret — [`Solution1108_DefangingAnIpAddress_Approach1.py`](./Solution1108_DefangingAnIpAddress_Approach1.py)

#### 📝 Explanation

**Is this question a joke?**

Idk but feel free to checkout my playlist, sorting problems on Leetcode by their rating [here](https://leetcode.com/problem-list/dk422ra2/). Make sure to save it! (That's the secret)

**Anyways here's the code for 6 major languages**

---
**Please Upvote**

_It helps a lot_

_Explanation source: [original post](https://leetcode.com/problems/defanging-an-ip-address/solutions/8467048/)_

```python
class Solution1108_DefangingAnIpAddress_Approach1:
    def defangIPaddr(self, address):
        return address.replace(".", "[.]")
```

### 🐍 Python 2: Beats 87% 💯 | Clean & Simple ✨ | Easy Explanation 🧠 | Efficient ⚡ — [`Solution1108_DefangingAnIpAddress_Approach2.py`](./Solution1108_DefangingAnIpAddress_Approach2.py)

#### 📝 Explanation

**Intuition**

This problem asks us to "defang" an IP address by replacing each dot (.) with [.] to make it non-functional as a valid IP address. This is a security measure to prevent accidental clicks or automatic parsing of IP addresses in text. We need to scan through the string and replace dots while keeping all other characters unchanged.

**Approach**

We'll use a character-by-character replacement strategy:
1. **Character iteration**: Process each character in the IP address string
2. **Dot detection**: Check if the current character is a dot (.)
3. **Conditional replacement**: Replace dots with "[.]", keep other characters as-is
4. **String building**: Accumulate the processed characters into a result string
5. **Complete transformation**: Return the fully defanged IP address

This approach ensures all dots are properly escaped while preserving the numeric components of the IP address.

**Complexity**

- Time complexity: $$O(n)$$
  Where n is the length of the input string, as we examine each character exactly once.

- Space complexity: $$O(n)$$
  We build a new string that's slightly longer than the input due to dot replacements.

_Explanation source: [original post](https://leetcode.com/problems/defanging-an-ip-address/solutions/7224576/)_

```python
class Solution1108_DefangingAnIpAddress_Approach2(object):
    def defangIPaddr(self, address):
        s = ""
        for i in address:
            if i == ".":
                s += "[.]"
            else:
                s += i
        return s
```
