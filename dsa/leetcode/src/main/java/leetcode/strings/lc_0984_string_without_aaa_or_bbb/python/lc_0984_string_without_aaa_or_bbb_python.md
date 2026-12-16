[← Back to Strings](../../README.md)

# 🧩 #984 — String Without AAA or BBB (Python)

## 📖 Problem Statement

Given two integers `a` and `b`, return **any** string `s` such that:

  * `s` has length `a + b` and contains exactly `a` `'a'` letters, and exactly `b` `'b'` letters,
  * The substring `'aaa'` does not occur in `s`, and
  * The substring `'bbb'` does not occur in `s`.



**Example 1:**
    
    
    **Input:** a = 1, b = 2
    **Output:** "abb"
    **Explanation:** "abb", "bab" and "bba" are all correct answers.
    

**Example 2:**
    
    
    **Input:** a = 4, b = 1
    **Output:** "aabaa"
    

**Constraints:**

  * `0 <= a, b <= 100`
  * It is guaranteed such an `s` exists for the given `a` and `b`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0984_StringWithoutAaaOrBbb_Approach1_test.py`](../../../../../../test/python/strings/lc_0984_string_without_aaa_or_bbb/Solution0984_StringWithoutAaaOrBbb_Approach1_test.py) · [`Solution0984_StringWithoutAaaOrBbb_Approach2_test.py`](../../../../../../test/python/strings/lc_0984_string_without_aaa_or_bbb/Solution0984_StringWithoutAaaOrBbb_Approach2_test.py) · [`Solution0984_StringWithoutAaaOrBbb_Approach3_test.py`](../../../../../../test/python/strings/lc_0984_string_without_aaa_or_bbb/Solution0984_StringWithoutAaaOrBbb_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0984_StringWithoutAaaOrBbb_Approach1.py`](./Solution0984_StringWithoutAaaOrBbb_Approach1.py)

```python
class Solution0984_StringWithoutAaaOrBbb_Approach1(object):
    def strWithout3a3b(self, A, B):
        ans = []

        while A or B:
            if len(ans) >= 2 and ans[-1] == ans[-2]:
                writeA = ans[-1] == 'b'
            else:
                writeA = A >= B

            if writeA:
                A -= 1
                ans.append('a')
            else:
                B -= 1
                ans.append('b')

        return "".join(ans)
```

### 🐍 Python 2: String Without AAA or BBB-Easy Python solution beats 96% — [`Solution0984_StringWithoutAaaOrBbb_Approach2.py`](./Solution0984_StringWithoutAaaOrBbb_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/string-without-aaa-or-bbb/solutions/6258115/)_

```python
class Solution0984_StringWithoutAaaOrBbb_Approach2(object):
    def strWithout3a3b(self, a, b):
        """
        :type a: int
        :type b: int
        :rtype: str
        """
        s=''
        while a>0 and b>0:
            if a==b:
                s=s+'a'*1+'b'*1
                a=a-1
                b=b-1
            elif a>b:
                s=s+'a'*2+'b'*1
                a=a-2
                b=b-1
            else:
                s=s+'b'*2+'a'*1
                a=a-1
                b=b-2
        if a>0:
            s=s+'a'*a
        elif b>0:
            s=s+'b'*b

        return s
```

### 🐍 Python 3: python3 — [`Solution0984_StringWithoutAaaOrBbb_Approach3.py`](./Solution0984_StringWithoutAaaOrBbb_Approach3.py)

```python
class Solution0984_StringWithoutAaaOrBbb_Approach3:
    def strWithout3a3b(self, a: int, b: int) -> str:
        res = ""
        prev_a = prev_b = 0

        while a > 0 or b > 0:
            if prev_a == 2 and b > 0:
                res += "b"
                b -= 1
                prev_b += 1
                prev_a = 0
            elif prev_b == 2 and a > 0:
                res += "a"
                a -= 1
                prev_a += 1
                prev_b = 0
            elif a > b and a > 0:
                res += "a"
                a -= 1
                prev_a += 1
            elif b > 0:
                res += "b"
                b -= 1
                prev_b += 1
        return res
```
