[← Back to Strings](../../README.md)

# 🧩 #1410 — HTML Entity Parser (Python)

## 📖 Problem Statement

**HTML entity parser** is the parser that takes HTML code as input and replace all the entities of the special characters by the characters itself.

The special characters and their entities for HTML are:

  * **Quotation Mark:** the entity is `&quot;` and symbol character is `"`.
  * **Single Quote Mark:** the entity is `&apos;` and symbol character is `'`.
  * **Ampersand:** the entity is `&amp;` and symbol character is `&`.
  * **Greater Than Sign:** the entity is `&gt;` and symbol character is `>`.
  * **Less Than Sign:** the entity is `&lt;` and symbol character is `<`.
  * **Slash:** the entity is `&frasl;` and symbol character is `/`.



Given the input `text` string to the HTML parser, you have to implement the entity parser.

Return _the text after replacing the entities by the special characters_.

**Example 1:**
    
    
    **Input:** text = "&amp; is an HTML entity but &ambassador; is not."
    **Output:** "& is an HTML entity but &ambassador; is not."
    **Explanation:** The parser will replace the &amp; entity by &
    

**Example 2:**
    
    
    **Input:** text = "and I quote: &quot;...&quot;"
    **Output:** "and I quote: \"...\""
    

**Constraints:**

  * `1 <= text.length <= 10^5`
  * The string may contain any possible characters out of all the 256 ASCII characters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1410_HtmlEntityParser_test.py`](../../../../../../test/python/strings/lc_1410_html_entity_parser/Solution1410_HtmlEntityParser_test.py)

### 🐍 Python 1: 🎯 Regex Magic: One-Pass HTML Entity Parser — [`Solution1410_HtmlEntityParser.py`](./Solution1410_HtmlEntityParser.py)

#### 📝 Explanation

**1410. HTML Entity Parser**

**Problem Description**

An HTML entity parser takes an HTML string and replaces special character entities with their corresponding characters.

The supported entities are:

| Entity    | Character |
| --------- | --------- |
| `&quot;`  | `"`       |
| `&apos;`  | `'`       |
| `&amp;`   | `&`       |
| `&gt;`    | `>`       |
| `&lt;`    | `<`       |
| `&frasl;` | `/`       |

Given a string `text`, return the parsed string after replacing all valid HTML entities.

---

**Approach**

**Key Idea**

Process the string **once**, replacing only valid entities and never reprocessing replaced content. This avoids bugs with nested entities like `&amp;gt;`.

**Strategy**

* **Pattern recognition**: Match substrings that start with `&` and end with `;`
* **Single-pass replacement**: Replace matches directly in the original string
* **Dictionary lookup**: Convert only known entities, leave unknown ones unchanged

Regex-based solutions do this naturally. Languages without regex support use a sliding window to simulate the same behavior.

---

**Complexity Analysis**

* **Time Complexity**: `O(n)` where `n` is the length of `text`
* **Space Complexity**: `O(n)` for the output string

---

**Python Solution**

---

**Why This Solution Works**

* **Single-pass processing** prevents accidental double replacement
* **Unknown entities are preserved**, as required
* **Handles tricky cases** like `&amp;gt;` correctly
* **Optimal runtime** with clean, predictable behavior

If someone tries to “just keep replacing until nothing changes,” they’ll break correctness. This approach doesn’t.

_Explanation source: [original post](https://leetcode.com/problems/html-entity-parser/solutions/7474696/)_

```python
import re

class Solution1410_HtmlEntityParser:
    def entityParser(self, text: str) -> str:
        entities = {
            "&quot": '"',
            "&apos": "'",
            "&amp": "&",
            "&gt": ">",
            "&lt": "<",
            "&frasl": "/"
        }

        pattern = r'&[^;&\s]+;'

        def replacer(match):
            entity = match.group(0)[:-1]  # remove trailing ';'
            return entities.get(entity, match.group(0))

        return re.sub(pattern, replacer, text)
```
