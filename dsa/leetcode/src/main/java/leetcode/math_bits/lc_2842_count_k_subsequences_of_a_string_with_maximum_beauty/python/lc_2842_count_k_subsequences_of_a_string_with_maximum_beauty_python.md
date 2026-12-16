[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2842 — Count K-Subsequences of a String With Maximum Beauty (Python)

## 📖 Problem Statement

You are given a string `s` and an integer `k`.

A **k-subsequence** is a **subsequence** of `s`, having length `k`, and all its characters are **unique** , **i.e**., every character occurs once.

Let `f(c)` denote the number of times the character `c` occurs in `s`.

The **beauty** of a **k-subsequence** is the **sum** of `f(c)` for every character `c` in the k-subsequence.

For example, consider `s = "abbbdd"` and `k = 2`:

  * `f('a') = 1`, `f('b') = 3`, `f('d') = 2`
  * Some k-subsequences of `s` are: 
    * `"_**ab**_ bbdd"` -> `"ab"` having a beauty of `f('a') + f('b') = 4`
    * `"_**a**_ bbb** _d_** d"` -> `"ad"` having a beauty of `f('a') + f('d') = 3`
    * `"a** _b_** bb _**d**_ d"` -> `"bd"` having a beauty of `f('b') + f('d') = 5`



Return _an integer denoting the number of k-subsequences_ _whose**beauty** is the **maximum** among all **k-subsequences**_. Since the answer may be too large, return it modulo `10^9 + 7`.

A subsequence of a string is a new string formed from the original string by deleting some (possibly none) of the characters without disturbing the relative positions of the remaining characters.

**Notes**

  * `f(c)` is the number of times a character `c` occurs in `s`, not a k-subsequence.
  * Two k-subsequences are considered different if one is formed by an index that is not present in the other. So, two k-subsequences may form the same string.



**Example 1:**
    
    
    **Input:** s = "bcca", k = 2
    **Output:** 4
    **Explanation:** From s we have f('a') = 1, f('b') = 1, and f('c') = 2.
    The k-subsequences of s are: 
    **_bc_** ca having a beauty of f('b') + f('c') = 3 
    **_b_** c _**c**_ a having a beauty of f('b') + f('c') = 3 
    **_b_** cc** _a_** having a beauty of f('b') + f('a') = 2 
    b** _c_** c _**a**_**** having a beauty of f('c') + f('a') = 3
    bc** _ca_** having a beauty of f('c') + f('a') = 3 
    There are 4 k-subsequences that have the maximum beauty, 3. 
    Hence, the answer is 4. 
    

**Example 2:**
    
    
    **Input:** s = "abbcd", k = 4
    **Output:** 2
    **Explanation:** From s we have f('a') = 1, f('b') = 2, f('c') = 1, and f('d') = 1. 
    The k-subsequences of s are: 
    _**ab**_ b** _cd_** having a beauty of f('a') + f('b') + f('c') + f('d') = 5
    _**a**_ b _**bcd**_ having a beauty of f('a') + f('b') + f('c') + f('d') = 5 
    There are 2 k-subsequences that have the maximum beauty, 5. 
    Hence, the answer is 2. 
    

**Constraints:**

  * `1 <= s.length <= 2 * 10^5`
  * `1 <= k <= s.length`
  * `s` consists only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2842_CountKSubsequencesOfAStringWithMaximumBeauty_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2842_count_k_subsequences_of_a_string_with_maximum_beauty/Solution2842_CountKSubsequencesOfAStringWithMaximumBeauty_Approach1_test.py) · [`Solution2842_CountKSubsequencesOfAStringWithMaximumBeauty_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2842_count_k_subsequences_of_a_string_with_maximum_beauty/Solution2842_CountKSubsequencesOfAStringWithMaximumBeauty_Approach2_test.py)

### 🐍 Python 1: Python 3   ||   10 lines, combinatorics,  Counter   ||   T/S:  99%  /  74% — [`Solution2842_CountKSubsequencesOfAStringWithMaximumBeauty_Approach1.py`](./Solution2842_CountKSubsequencesOfAStringWithMaximumBeauty_Approach1.py)

#### 📝 Explanation

[https://leetcode.com/problems/count-k-subsequences-of-a-string-with-maximum-beauty/submissions/1963966035/](https://leetcode.com/problems/count-k-subsequences-of-a-string-with-maximum-beauty/submissions/1963966035/)

I could be wrong, but I think that time complexity is *O*(*N* + *K*log*K*) and space complexity is *O*(*N*), in which *N* ~ `len(s)` and *K* ~ `k`.

_Explanation source: [original post](https://leetcode.com/problems/count-k-subsequences-of-a-string-with-maximum-beauty/solutions/3994315/)_

```python
class Solution2842_CountKSubsequencesOfAStringWithMaximumBeauty_Approach1:
    def countKSubsequencesWithMaxBeauty(self, s: str, k: int) -> int:

        mod = 1_000_000_007
        ctr = Counter(s)
        if len(ctr) < k: return 0

        _, cnt = zip(*ctr.most_common(k))
        mn = cnt[-1]
        needed, numMn = cnt.count(mn), list(ctr.values()).count(mn)

        ans = reduce(mul,filter(lambda x: x != mn, cnt), 1) %mod
        ans*= pow(mn, needed) * comb(numMn, needed) %mod

        return ans %mod
```

### 🐍 Python 2: [Python] DP solution, clean & concise: TC O(N) — [`Solution2842_CountKSubsequencesOfAStringWithMaximumBeauty_Approach2.py`](./Solution2842_CountKSubsequencesOfAStringWithMaximumBeauty_Approach2.py)

#### 📝 Explanation

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-k-subsequences-of-a-string-with-maximum-beauty/solutions/5225675/)_

```python
class Solution2842_CountKSubsequencesOfAStringWithMaximumBeauty_Approach2:
    def countKSubsequencesWithMaxBeauty(self, s: str, k: int) -> int:
        MOD = 10 ** 9 + 7
        frequency = Counter(s)
        uniqueChars = list(frequency.keys())

        @cache
        #return (maxBeauty, count of maxBeauty sequences)
        def dp(charIndex, k): 
            if k == 0:
                return 0, 1
            if k > charIndex + 1: #k is greater than the number of remaining unique characters
                return 0, 0

            #not take the current character
            beauty, count = dp(charIndex - 1, k)

            #take the current character
            charFre = frequency[uniqueChars[charIndex]]
            subBeauty, subCount = dp(charIndex - 1, k - 1)
            beautyIfTake, countIfTake = subBeauty + charFre, subCount * charFre
            if beautyIfTake > beauty:
                beauty, count = beautyIfTake, countIfTake
            elif beautyIfTake == beauty:
                count += countIfTake

            return beauty, count % MOD 


        return dp(len(uniqueChars) - 1, k)[1]
```
