[← Back to Trees & Tries](../../README.md)

# 🧩 #1023 — Camelcase Matching (Python)

## 📖 Problem Statement

Given an array of strings `queries` and a string `pattern`, return a boolean array `answer` where `answer[i]` is `true` if `queries[i]` matches `pattern`, and `false` otherwise.

A query word `queries[i]` matches `pattern` if you can insert lowercase English letters into the pattern so that it equals the query. You may insert a character at any position in pattern or you may choose not to insert any characters **at all**.

**Example 1:**
    
    
    **Input:** queries = ["FooBar","FooBarTest","FootBall","FrameBuffer","ForceFeedBack"], pattern = "FB"
    **Output:** [true,false,true,true,false]
    **Explanation:** "FooBar" can be generated like this "F" + "oo" + "B" + "ar".
    "FootBall" can be generated like this "F" + "oot" + "B" + "all".
    "FrameBuffer" can be generated like this "F" + "rame" + "B" + "uffer".
    

**Example 2:**
    
    
    **Input:** queries = ["FooBar","FooBarTest","FootBall","FrameBuffer","ForceFeedBack"], pattern = "FoBa"
    **Output:** [true,false,true,false,false]
    **Explanation:** "FooBar" can be generated like this "Fo" + "o" + "Ba" + "r".
    "FootBall" can be generated like this "Fo" + "ot" + "Ba" + "ll".
    

**Example 3:**
    
    
    **Input:** queries = ["FooBar","FooBarTest","FootBall","FrameBuffer","ForceFeedBack"], pattern = "FoBaT"
    **Output:** [false,true,false,false,false]
    **Explanation:** "FooBarTest" can be generated like this "Fo" + "o" + "Ba" + "r" + "T" + "est".
    

**Constraints:**

  * `1 <= pattern.length, queries.length <= 100`
  * `1 <= queries[i].length <= 100`
  * `queries[i]` and `pattern` consist of English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1023_CamelcaseMatching_test.py`](../../../../../../test/python/trees/lc_1023_camelcase_matching/Solution1023_CamelcaseMatching_test.py)

### 🐍 Python 1: ✅ Two Simple Lines of Code — [`Solution1023_CamelcaseMatching.py`](./Solution1023_CamelcaseMatching.py)

#### 📝 Explanation

(Disclaimer: this is not an example to follow in a real project - it is written for fun and training mostly)

**Code #1 - Using Regular Expressions**

**Code #2 - Ordinary Solution**

_Explanation source: [original post](https://leetcode.com/problems/camelcase-matching/solutions/3838486/)_

```python
class Solution1023_CamelcaseMatching:
    def camelMatch(self, q: List[str], p: str) -> List[bool]:
        p = '[a-z]*'+'[a-z]*'.join(p)+'[a-z]*$'
        return [bool(match(p,q)) for q in q]
```
