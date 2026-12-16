[← Back to Strings](../../README.md)

# 🧩 #831 — Masking Personal Information (Python)

## 📖 Problem Statement

You are given a personal information string `s`, representing either an **email address** or a **phone number**. Return _the**masked** personal information using the below rules_.

_**Email address:**_

An email address is:

  * A **name** consisting of **at least** two uppercase and lowercase English letters, followed by
  * The `'@'` symbol, followed by
  * The **domain** consisting of uppercase and lowercase English letters with a dot `'.'` somewhere in the middle (not the first or last character).



To mask an email:

  * The uppercase letters in the **name** and **domain** must be converted to lowercase letters.
  * The middle letters of the **name** (i.e., all but the first and last letters) must be replaced by 5 asterisks `"*****"`.



_**Phone number:**_

A phone number is formatted as follows:

  * The phone number contains 10-13 digits.
  * The last 10 digits make up the **local number**.
  * The remaining 0-3 digits, in the beginning, make up the **country code**.
  * **Separation characters** from the set `{'+', '-', '(', ')', ' '}` separate the above digits in some way.



To mask a phone number:

  * Remove all **separation characters**.
  * The masked phone number should have the form: 
    * `"***-***-XXXX"` if the country code has 0 digits.
    * `"+*-***-***-XXXX"` if the country code has 1 digit.
    * `"+**-***-***-XXXX"` if the country code has 2 digits.
    * `"+***-***-***-XXXX"` if the country code has 3 digits.
  * `"XXXX"` is the last 4 digits of the **local number**.



**Example 1:**
    
    
    **Input:** s = "LeetCode@LeetCode.com"
    **Output:** "l*****e@leetcode.com"
    **Explanation:** s is an email address.
    The name and domain are converted to lowercase, and the middle of the name is replaced by 5 asterisks.
    

**Example 2:**
    
    
    **Input:** s = "AB@qq.com"
    **Output:** "a*****b@qq.com"
    **Explanation:** s is an email address.
    The name and domain are converted to lowercase, and the middle of the name is replaced by 5 asterisks.
    Note that even though "ab" is 2 characters, it still must have 5 asterisks in the middle.
    

**Example 3:**
    
    
    **Input:** s = "1(234)567-890"
    **Output:** "***-***-7890"
    **Explanation:** s is a phone number.
    There are 10 digits, so the local number is 10 digits and the country code is 0 digits.
    Thus, the resulting masked number is "***-***-7890".
    

**Constraints:**

  * `s` is either a **valid** email or a phone number.
  * If `s` is an email: 
    * `8 <= s.length <= 40`
    * `s` consists of uppercase and lowercase English letters and exactly one `'@'` symbol and `'.'` symbol.
  * If `s` is a phone number: 
    * `10 <= s.length <= 20`
    * `s` consists of digits, spaces, and the symbols `'('`, `')'`, `'-'`, and `'+'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0831_MaskingPersonalInformation_Approach1_test.py`](../../../../../../test/python/strings/lc_0831_masking_personal_information/Solution0831_MaskingPersonalInformation_Approach1_test.py) · [`Solution0831_MaskingPersonalInformation_Approach2_test.py`](../../../../../../test/python/strings/lc_0831_masking_personal_information/Solution0831_MaskingPersonalInformation_Approach2_test.py) · [`Solution0831_MaskingPersonalInformation_Approach3_test.py`](../../../../../../test/python/strings/lc_0831_masking_personal_information/Solution0831_MaskingPersonalInformation_Approach3_test.py)

### 🐍 Python 1: ✅🔥BEATS 100%🔥 ||CONCISE CODE ✅ — [`Solution0831_MaskingPersonalInformation_Approach1.py`](./Solution0831_MaskingPersonalInformation_Approach1.py)

```python
class Solution0831_MaskingPersonalInformation_Approach1:
    def maskPII(self, s: str) -> str:
        if "@" in s:
            name,domain=s.split("@")
            name=name.lower()
            domain=domain.lower()
            name=name[0]+"*****"+name[-1]
            return name+"@"+domain  
        else:
            gg=""
            for x in s:
                if x.isdigit():
                    gg+=x
            l=len(gg)
            if l>10:
                return "+"+"*"*(l-10)+"-***-***-"+gg[-4:]
            return "***-***-"+gg[-4:]
```

### 🐍 Python 2: py3 Solution!!! — [`Solution0831_MaskingPersonalInformation_Approach2.py`](./Solution0831_MaskingPersonalInformation_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/masking-personal-information/solutions/7574605/)_

```python
class Solution0831_MaskingPersonalInformation_Approach2:
    def maskPII(self, s: str) -> str:
        def email_mask(s):
            name, domain = s.split('@')
            name, domain = name.lower(), domain.lower()
            return name[0] + "*****" + name[-1] + "@" + domain

        def phone_mask(s):
            plan = s
            for ch in ['+', '-', '(', ')', ' ']:
                plan = plan.replace(ch, '')

            country_len = len(plan) - 10
            local = plan[-4:]

            if country_len == 0:
                return "***-***-" + local
            return "+" + "*" * country_len + "-***-***-" + local

        if '@' in s:
            return email_mask(s)
        return phone_mask(s)
```

### 🐍 Python 3: Simple Solution — [`Solution0831_MaskingPersonalInformation_Approach3.py`](./Solution0831_MaskingPersonalInformation_Approach3.py)

```python
class Solution0831_MaskingPersonalInformation_Approach3:
    def maskPII(self, s: str) -> str:
        if '@' in s:
            name, domain = s.split('@')
            name = name.lower()
            domain = domain.lower()
            return name[0] + "*****" + name[-1] + "@" + domain
        else:
            digits = [c for c in s if c.isdigit()]
            local = digits[-10:]
            country_len = len(digits) - 10

            masked = "***-***-" + "".join(local[-4:])

            if country_len == 0:
                return masked
            else:
                return "+" + "*" * country_len + "-" + masked
```
