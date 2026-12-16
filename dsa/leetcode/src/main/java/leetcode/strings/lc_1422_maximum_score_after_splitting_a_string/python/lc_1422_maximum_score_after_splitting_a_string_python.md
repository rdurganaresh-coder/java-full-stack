[← Back to Strings](../../README.md)

# 🧩 #1422 — Maximum Score After Splitting a String (Python)

## 📖 Problem Statement

Given a string `s` of zeros and ones, _return the maximum score after splitting the string into two**non-empty** substrings_ (i.e. **left** substring and **right** substring).

The score after splitting a string is the number of **zeros** in the **left** substring plus the number of **ones** in the **right** substring.

**Example 1:**
    
    
    **Input:** s = "011101"
    **Output:** 5 
    **Explanation:** 
    All possible ways of splitting s into two non-empty substrings are:
    left = "0" and right = "11101", score = 1 + 4 = 5 
    left = "01" and right = "1101", score = 1 + 3 = 4 
    left = "011" and right = "101", score = 1 + 2 = 3 
    left = "0111" and right = "01", score = 1 + 1 = 2 
    left = "01110" and right = "1", score = 2 + 1 = 3
    

**Example 2:**
    
    
    **Input:** s = "00111"
    **Output:** 5
    **Explanation:** When left = "00" and right = "111", we get the maximum score = 2 + 3 = 5
    

**Example 3:**
    
    
    **Input:** s = "1111"
    **Output:** 3
    

**Constraints:**

  * `2 <= s.length <= 500`
  * The string `s` consists of characters `'0'` and `'1'` only.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1422_MaximumScoreAfterSplittingAString_Approach1_test.py`](../../../../../../test/python/strings/lc_1422_maximum_score_after_splitting_a_string/Solution1422_MaximumScoreAfterSplittingAString_Approach1_test.py) · [`Solution1422_MaximumScoreAfterSplittingAString_Approach2_test.py`](../../../../../../test/python/strings/lc_1422_maximum_score_after_splitting_a_string/Solution1422_MaximumScoreAfterSplittingAString_Approach2_test.py) · [`Solution1422_MaximumScoreAfterSplittingAString_Approach3_test.py`](../../../../../../test/python/strings/lc_1422_maximum_score_after_splitting_a_string/Solution1422_MaximumScoreAfterSplittingAString_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1422_MaximumScoreAfterSplittingAString_Approach1.py`](./Solution1422_MaximumScoreAfterSplittingAString_Approach1.py)

```python
class Solution1422_MaximumScoreAfterSplittingAString_Approach1:
    def maxScore(self, s: str) -> int:
        ans = 0

        for i in range(len(s) - 1):
            curr = 0
            for j in range(i + 1):
                if s[j] == "0":
                    curr += 1

            for j in range(i + 1, len(s)):
                if s[j] == "1":
                    curr += 1

            ans = max(ans, curr)

        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1422_MaximumScoreAfterSplittingAString_Approach2.py`](./Solution1422_MaximumScoreAfterSplittingAString_Approach2.py)

```python
class Solution1422_MaximumScoreAfterSplittingAString_Approach2:
    def maxScore(self, s: str) -> int:
        ones = s.count("1")
        zeros = 0
        ans = 0 

        for i in range(len(s) - 1):
            if s[i] == "1":
                ones -= 1
            else:
                zeros += 1

            ans = max(ans, zeros + ones)

        return ans
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1422_MaximumScoreAfterSplittingAString_Approach3.py`](./Solution1422_MaximumScoreAfterSplittingAString_Approach3.py)

```python
class Solution1422_MaximumScoreAfterSplittingAString_Approach3:
    def maxScore(self, s: str) -> int:
        ones = 0
        zeros = 0
        best = -inf

        for i in range(len(s) - 1):
            if s[i] == "1":
                ones += 1
            else:
                zeros += 1

            best = max(best, zeros - ones)

        if s[-1] == "1":
            ones += 1

        return best + ones
```
