[← Back to Stacks & Queues](../../README.md)

# 🧩 #591 — Tag Validator (Python)

## 📖 Problem Statement

Given a string representing a code snippet, implement a tag validator to parse the code and return whether it is valid.

A code snippet is valid if all the following rules hold:

  1. The code must be wrapped in a **valid closed tag**. Otherwise, the code is invalid.
  2. A **closed tag** (not necessarily valid) has exactly the following format : `<TAG_NAME>TAG_CONTENT</TAG_NAME>`. Among them, `<TAG_NAME>` is the start tag, and `</TAG_NAME>` is the end tag. The TAG_NAME in start and end tags should be the same. A closed tag is **valid** if and only if the TAG_NAME and TAG_CONTENT are valid.
  3. A **valid** `TAG_NAME` only contain **upper-case letters** , and has length in range [1,9]. Otherwise, the `TAG_NAME` is **invalid**.
  4. A **valid** `TAG_CONTENT` may contain other **valid closed tags** , **cdata** and any characters (see note1) **EXCEPT** unmatched `<`, unmatched start and end tag, and unmatched or closed tags with invalid TAG_NAME. Otherwise, the `TAG_CONTENT` is **invalid**.
  5. A start tag is unmatched if no end tag exists with the same TAG_NAME, and vice versa. However, you also need to consider the issue of unbalanced when tags are nested.
  6. A `<` is unmatched if you cannot find a subsequent `>`. And when you find a `<` or `</`, all the subsequent characters until the next `>` should be parsed as TAG_NAME (not necessarily valid).
  7. The cdata has the following format : `<![CDATA[CDATA_CONTENT]]>`. The range of `CDATA_CONTENT` is defined as the characters between `<![CDATA[` and the **first subsequent** `]]>`.
  8. `CDATA_CONTENT` may contain **any characters**. The function of cdata is to forbid the validator to parse `CDATA_CONTENT`, so even if it has some characters that can be parsed as tag (no matter valid or invalid), you should treat it as **regular characters**.



**Example 1:**
    
    
    **Input:** code = "<DIV>This is the first line <![CDATA[<div>]]></DIV>"
    **Output:** true
    **Explanation:** 
    The code is wrapped in a closed tag : <DIV> and </DIV>. 
    The TAG_NAME is valid, the TAG_CONTENT consists of some characters and cdata. 
    Although CDATA_CONTENT has an unmatched start tag with invalid TAG_NAME, it should be considered as plain text, not parsed as a tag.
    So TAG_CONTENT is valid, and then the code is valid. Thus return true.
    

**Example 2:**
    
    
    **Input:** code = "<DIV>>>  ![cdata[]] <![CDATA[<div>]>]]>]]>>]</DIV>"
    **Output:** true
    **Explanation:**
    We first separate the code into : start_tag|tag_content|end_tag.
    start_tag -> **" <DIV>"**
    end_tag -> **" </DIV>"**
    tag_content could also be separated into : text1|cdata|text2.
    text1 -> **" >>  ![cdata[]] "**
    cdata -> **" <![CDATA[<div>]>]]>"**, where the CDATA_CONTENT is **" <div>]>"**
    text2 -> **"]] >>]"**
    The reason why start_tag is NOT **" <DIV>>>"** is because of the rule 6.
    The reason why cdata is NOT **" <![CDATA[<div>]>]]>]]>"** is because of the rule 7.
    

**Example 3:**
    
    
    **Input:** code = "<A>  <B> </A>   </B>"
    **Output:** false
    **Explanation:** Unbalanced. If "<A>" is closed, then "<B>" must be unmatched, and vice versa.
    

**Constraints:**

  * `1 <= code.length <= 500`
  * `code` consists of English letters, digits, `'<'`, `'>'`, `'/'`, `'!'`, `'['`, `']'`, `'.'`, and `' '`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0591_TagValidator_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_0591_tag_validator/Solution0591_TagValidator_Approach1_test.py) · [`Solution0591_TagValidator_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_0591_tag_validator/Solution0591_TagValidator_Approach2_test.py)

### 🐍 Python 1: BEATS 100% in 4 very simple "if" statements — [`Solution0591_TagValidator_Approach1.py`](./Solution0591_TagValidator_Approach1.py)

```python
class Solution0591_TagValidator_Approach1:
    def isValid(self, code: str) -> bool:
        stack = []
        i = 0
        while i < len(code):
            if i > 0 and not stack:
                return False
            if code[i:i+9] == "<![CDATA[":
                i = code.find("]]>", i + 9)
                if i == -1:
                    return False
                i = i + 3
            elif code[i: i + 2] == "</" and stack:
                endTag = stack.pop() + ">"
                if code[i + 2: i + 2 + len(endTag)] != endTag:
                    return False
                i = i + len(endTag) + 2
            elif code[i] == "<":
                x = code.find(">", i + 2, i + 11)
                if x == -1 or not (code[i + 1: x].isalpha() and code[i + 1: x].isupper()):
                    return False
                stack.append(code[i + 1: x])
                i = x + 1
            else:
                i += 1
        return not stack
```

### 🐍 Python 2: Tag Validator — Stack-Based Parsing & String Validation Engine. — [`Solution0591_TagValidator_Approach2.py`](./Solution0591_TagValidator_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/tag-validator/solutions/7690137/)_

```python
import re

class Solution0591_TagValidator_Approach2:
    def isValid(self, code: str) -> bool:
        tag_pat = r"<(/?)([A-Z]{1,9})>"
        open_cdata = "<![CDATA["
        close_cdata = "]]>"
        stack = []
        first_tag_seen = False
        i, j = 0, len(code)

        while i <= j:
            s = code.find('<', i)
            if s == -1:
                break
            e = code.find('>', s+1)
            if e == -1:
                return False

            candidate = code[s:e+1]
            m = re.fullmatch(tag_pat, candidate)

            if m:
                tag = m.groups()[1]

                # Opening tag
                if m.groups()[0] == '':
                    if not first_tag_seen and s != 0:
                        return False
                    stack.append(tag)
                    first_tag_seen = True

                # Closing tag
                else:
                    if not stack or stack[-1] != tag:
                        return False
                    if len(stack) == 1 and e != len(code) - 1:
                        return False
                    stack.pop()

                i = e + 1

            # CDATA Section
            elif code.startswith(open_cdata, s):
                k = code.find(close_cdata, s + len(open_cdata))
                if k == -1:
                    return False
                i = k + len(close_cdata)

            else:
                return False

        return not stack and first_tag_seen
```
