[← Back to Strings](../../README.md)

# 🧩 #3498 — Reverse Degree of a String (Python)

## 📖 Problem Statement

Given a string `s`, calculate its **reverse degree**.

The **reverse degree** is calculated as follows:

  1. For each character, multiply its position in the _reversed_ alphabet (`'a'` = 26, `'b'` = 25, ..., `'z'` = 1) with its position in the string **(1-indexed)**.
  2. Sum these products for all characters in the string.



Return the **reverse degree** of `s`.

**Example 1:**

**Input:** s = "abc"

**Output:** 148

**Explanation:**

Letter | Index in Reversed Alphabet | Index in String | Product  
---|---|---|---  
`'a'` | 26 | 1 | 26  
`'b'` | 25 | 2 | 50  
`'c'` | 24 | 3 | 72  
  
The reversed degree is `26 + 50 + 72 = 148`.

**Example 2:**

**Input:** s = "zaza"

**Output:** 160

**Explanation:**

Letter | Index in Reversed Alphabet | Index in String | Product  
---|---|---|---  
`'z'` | 1 | 1 | 1  
`'a'` | 26 | 2 | 52  
`'z'` | 1 | 3 | 3  
`'a'` | 26 | 4 | 104  
  
The reverse degree is `1 + 52 + 3 + 104 = 160`.

**Constraints:**

  * `1 <= s.length <= 1000`
  * `s` contains only lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3498_ReverseDegreeOfAString_Approach1_test.py`](../../../../../../test/python/strings/lc_3498_reverse_degree_of_a_string/Solution3498_ReverseDegreeOfAString_Approach1_test.py) · [`Solution3498_ReverseDegreeOfAString_Approach2_test.py`](../../../../../../test/python/strings/lc_3498_reverse_degree_of_a_string/Solution3498_ReverseDegreeOfAString_Approach2_test.py) · [`Solution3498_ReverseDegreeOfAString_Approach3_test.py`](../../../../../../test/python/strings/lc_3498_reverse_degree_of_a_string/Solution3498_ReverseDegreeOfAString_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3498_ReverseDegreeOfAString_Approach1.py`](./Solution3498_ReverseDegreeOfAString_Approach1.py)

```python
class Solution3498_ReverseDegreeOfAString_Approach1:
    def reverseDegree(self, s: str) -> int:
        ans = 0
        for i, ch in enumerate(s, start=1):
            ans += (26 - (ord(ch) - ord("a"))) * i
        return ans
```

### 🐍 Python 2: Single loop vs 1-liner|0ms — [`Solution3498_ReverseDegreeOfAString_Approach2.py`](./Solution3498_ReverseDegreeOfAString_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
This problem is very easy which is done by a single loop
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Declare `int sum=0, n=s.size()`
2. Proceed the loop `for(int i=0; i<n; i++) sum+=(i+1)*('z'-s[i]+1)`
3. return `sum`
4. Python code is 1-line
5. Add a C++ "1-liner"
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code C++ 0ms**

**Python 1-liner**

**C++ 1-liner**

_Explanation source: [original post](https://leetcode.com/problems/reverse-degree-of-a-string/solutions/8530286/)_

```python
class Solution3498_ReverseDegreeOfAString_Approach2:
    def reverseDegree(self, s: str) -> int:
        return sum((i+1)*(ord('z')-ord(c)+1) for i, c in enumerate(s))
```

### 🐍 Python 3: Python3 ||  iteration      || T/S: 99% / 90% — [`Solution3498_ReverseDegreeOfAString_Approach3.py`](./Solution3498_ReverseDegreeOfAString_Approach3.py)

#### 📝 Explanation

[https://leetcode.com/problems/reverse-degree-of-a-string/submissions/1590244511/](https://leetcode.com/problems/reverse-degree-of-a-string/submissions/1590244511/)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(1), in which *N* ~ `len(s)`.

_Explanation source: [original post](https://leetcode.com/problems/reverse-degree-of-a-string/solutions/6593254/)_

```python
class Solution3498_ReverseDegreeOfAString_Approach3:
    def reverseDegree(self, s: str) -> int:

        ans, idx = 0, 1
        for ch in s:
            ans+= (123 - ord(ch)) * idx
            idx+= 1

        return ans
```
