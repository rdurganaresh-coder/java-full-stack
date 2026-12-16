[← Back to Design & Data Structures](../../README.md)

# 🧩 #271 — Encode and Decode Strings (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/encode-and-decode-strings/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution0271_EncodeAndDecodeStrings_test.py`](../../../../../../test/python/design/lc_0271_encode_and_decode_strings/Solution0271_EncodeAndDecodeStrings_test.py)

### 🐍 Python 1: NeetCode Python — [`Solution0271_EncodeAndDecodeStrings.py`](./Solution0271_EncodeAndDecodeStrings.py)

```python
class Solution0271_EncodeAndDecodeStrings:
    def encode(self, strs):
        res = []
        for s in strs:
            res.append(str(len(s)))
            res.append("#")
            res.append(s)
        return "".join(res)

    def decode(self, s):
        res = []
        i = 0
        
        while i < len(s):
            j = i
            while s[j] != '#':
                j += 1
            length = int(s[i:j])
            i = j + 1
            j = i + length
            res.append(s[i:j])
            i = j
            
        return res
```
