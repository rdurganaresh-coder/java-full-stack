[← Back to Dynamic Programming](../../README.md)

# 🧩 #1220 — Count Vowels Permutation (Python)

## 📖 Problem Statement

Given an integer `n`, your task is to count how many strings of length `n` can be formed under the following rules:

  * Each character is a lower case vowel (`'a'`, `'e'`, `'i'`, `'o'`, `'u'`)
  * Each vowel `'a'` may only be followed by an `'e'`.
  * Each vowel `'e'` may only be followed by an `'a'` or an `'i'`.
  * Each vowel `'i'` **may not** be followed by another `'i'`.
  * Each vowel `'o'` may only be followed by an `'i'` or a `'u'`.
  * Each vowel `'u'` may only be followed by an `'a'`.



Since the answer may be too large, return it modulo `10^9 + 7`.

**Example 1:**
    
    
    **Input:** n = 1
    **Output:** 5
    **Explanation:** All possible strings are: "a", "e", "i" , "o" and "u".
    

**Example 2:**
    
    
    **Input:** n = 2
    **Output:** 10
    **Explanation:** All possible strings are: "ae", "ea", "ei", "ia", "ie", "io", "iu", "oi", "ou" and "ua".
    

**Example 3:**
    
    
    **Input:** n = 5
    **Output:** 68

**Constraints:**

  * `1 <= n <= 2 * 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1220_CountVowelsPermutation_test.py`](../../../../../../test/python/dp/lc_1220_count_vowels_permutation/Solution1220_CountVowelsPermutation_test.py)

### 🐍 Python 1: NeetCode Python — [`Solution1220_CountVowelsPermutation.py`](./Solution1220_CountVowelsPermutation.py)

```python
class Solution1220_CountVowelsPermutation:    
    Memo = {}    
    def countVowelPermutation(self, n, c = '') -> int:        
        if (c, n) in self.Memo:            
            return self.Memo[(c, n)]
        if n == 1:
            if c == 'a':
                return 1 
            if c == 'e':
                return 2 
            if c == 'i':
                return 4 
            if c == 'o':
                return 2 
            if c == 'u':
                return 1            
            if c == '':                
                return 5
        else:
            if c == 'a':
                self.Memo[('a', n)] = self.countVowelPermutation(n - 1, 'e')                
                return self.Memo[('a', n)]
            if c == 'e':
                self.Memo[('e', n)] = self.countVowelPermutation(n - 1, 'a') + self.countVowelPermutation(n - 1, 'i')                
                return self.Memo[('e', n)]
            if c == 'i':
                self.Memo[('i', n)] = self.countVowelPermutation(n - 1, 'a') + self.countVowelPermutation(n - 1, 'e') + self.countVowelPermutation(n - 1, 'o') + self.countVowelPermutation(n - 1, 'u')          
                return self.Memo[('i', n)]
            if c == 'o':
                self.Memo[('o', n)] = self.countVowelPermutation(n - 1, 'i') + self.countVowelPermutation(n - 1, 'u')                
                return self.Memo[('o', n)]
            if c == 'u':
                self.Memo[('u', n)] = self.countVowelPermutation(n - 1, 'a')                
                return self.Memo[('u', n)]
            if c == '':
                Tot = 0
                for i in ['a', 'e', 'i', 'o', 'u']:
                    Tot = Tot + self.countVowelPermutation(n - 1, i);                    
                return Tot % 1000000007
```
