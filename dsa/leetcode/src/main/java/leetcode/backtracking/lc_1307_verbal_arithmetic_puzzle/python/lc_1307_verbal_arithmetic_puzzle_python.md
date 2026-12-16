[← Back to Backtracking](../../README.md)

# 🧩 #1307 — Verbal Arithmetic Puzzle (Python)

## 📖 Problem Statement

Given an equation, represented by `words` on the left side and the `result` on the right side.

You need to check if the equation is solvable under the following rules:

  * Each character is decoded as one digit (0 - 9).
  * No two characters can map to the same digit.
  * Each `words[i]` and `result` are decoded as one number **without** leading zeros.
  * Sum of numbers on the left side (`words`) will equal to the number on the right side (`result`).



Return `true` _if the equation is solvable, otherwise return_ `false`.

**Example 1:**
    
    
    **Input:** words = ["SEND","MORE"], result = "MONEY"
    **Output:** true
    **Explanation:** Map 'S'-> 9, 'E'->5, 'N'->6, 'D'->7, 'M'->1, 'O'->0, 'R'->8, 'Y'->'2'
    Such that: "SEND" + "MORE" = "MONEY" ,  9567 + 1085 = 10652

**Example 2:**
    
    
    **Input:** words = ["SIX","SEVEN","SEVEN"], result = "TWENTY"
    **Output:** true
    **Explanation:** Map 'S'-> 6, 'I'->5, 'X'->0, 'E'->8, 'V'->7, 'N'->2, 'T'->1, 'W'->'3', 'Y'->4
    Such that: "SIX" + "SEVEN" + "SEVEN" = "TWENTY" ,  650 + 68782 + 68782 = 138214

**Example 3:**
    
    
    **Input:** words = ["LEET","CODE"], result = "POINT"
    **Output:** false
    **Explanation:** There is no possible mapping to satisfy the equation, so we return false.
    Note that two different characters cannot map to the same digit.
    

**Constraints:**

  * `2 <= words.length <= 5`
  * `1 <= words[i].length, result.length <= 7`
  * `words[i], result` contain only uppercase English letters.
  * The number of different characters used in the expression is at most `10`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1307_VerbalArithmeticPuzzle_test.py`](../../../../../../test/python/backtracking/lc_1307_verbal_arithmetic_puzzle/Solution1307_VerbalArithmeticPuzzle_test.py)

### 🐍 Python 1: python3 — [`Solution1307_VerbalArithmeticPuzzle.py`](./Solution1307_VerbalArithmeticPuzzle.py)

```python
class Solution1307_VerbalArithmeticPuzzle:
    def isSolvable(self, wL: List[str], res: str) -> bool:
        zeroes=set()
        m=0 
        for word in wL:
            if len(word)>1:
                zeroes.add(word[0])
            m=max(m,len(word))
        if m>len(res): return False
        d={i:-1 for word in wL+[res] for i in word}
        wL=[word[::-1] for word in wL]
        res=res[::-1]
        R=len(res)
        N=len(wL)
        visited={1,2,3,4,5,6,7,8,9,0}
        def rec(wi,ri,rem):
            if ri==R:
                return rem==0 and (len(res)==1 or d[res[R-1]]!=0)
            if wi==N:
                if d[res[ri]]!=-1:
                    if d[res[ri]]!=rem%10 : return False
                    else: return rec(0,ri+1,rem//10)
                elif rem%10 in visited:
                    val=rem%10
                    visited.remove(val)
                    d[res[ri]]=val
                    ret=rec(wi,ri,rem)
                    d[res[ri]]=-1
                    visited.add(val)
                    if ret: return True
                return False
            if len(wL[wi])<=ri:
                return rec(wi+1,ri,rem)
            if d[wL[wi][ri]]!=-1:
                return rec(wi+1,ri,rem+d[wL[wi][ri]])
            for val in range(0,10):
                if val in visited and (val!=0 or wL[wi][ri] not in zeroes):
                    visited.remove(val)
                    d[wL[wi][ri]]=val
                    ret=rec(wi+1,ri,rem+val)
                    d[wL[wi][ri]]=-1
                    visited.add(val)
                    if ret: return True
            return False
        return rec(0,0,0)
```
