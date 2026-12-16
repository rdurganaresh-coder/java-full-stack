[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #1960 — Maximum Product of the Length of Two Palindromic Substrings (Python)

## 📖 Problem Statement

You are given a **0-indexed** string `s` and are tasked with finding two **non-intersecting palindromic** substrings of **odd** length such that the product of their lengths is maximized.

More formally, you want to choose four integers `i`, `j`, `k`, `l` such that `0 <= i <= j < k <= l < s.length` and both the substrings `s[i...j]` and `s[k...l]` are palindromes and have odd lengths. `s[i...j]` denotes a substring from index `i` to index `j` **inclusive**.

Return _the**maximum** possible product of the lengths of the two non-intersecting palindromic substrings._

A **palindrome** is a string that is the same forward and backward. A **substring** is a contiguous sequence of characters in a string.

**Example 1:**
    
    
    **Input:** s = "ababbb"
    **Output:** 9
    **Explanation:** Substrings "aba" and "bbb" are palindromes with odd length. product = 3 * 3 = 9.
    

**Example 2:**
    
    
    **Input:** s = "zaaaxbbby"
    **Output:** 9
    **Explanation:** Substrings "aaa" and "bbb" are palindromes with odd length. product = 3 * 3 = 9.
    

**Constraints:**

  * `2 <= s.length <= 10^5`
  * `s` consists of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1960_MaximumProductOfTheLengthOfTwoPalindromicSubstrings_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_1960_maximum_product_of_the_length_of_two_palindromic_substrings/Solution1960_MaximumProductOfTheLengthOfTwoPalindromicSubstrings_Approach1_test.py) · [`Solution1960_MaximumProductOfTheLengthOfTwoPalindromicSubstrings_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_1960_maximum_product_of_the_length_of_two_palindromic_substrings/Solution1960_MaximumProductOfTheLengthOfTwoPalindromicSubstrings_Approach2_test.py) · [`Solution1960_MaximumProductOfTheLengthOfTwoPalindromicSubstrings_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_1960_maximum_product_of_the_length_of_two_palindromic_substrings/Solution1960_MaximumProductOfTheLengthOfTwoPalindromicSubstrings_Approach3_test.py)

### 🐍 Python 1: Maximum Product of the Length of Two Palindromic Substrings — [`Solution1960_MaximumProductOfTheLengthOfTwoPalindromicSubstrings_Approach1.py`](./Solution1960_MaximumProductOfTheLengthOfTwoPalindromicSubstrings_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-of-the-length-of-two-palindromic-substrings/solutions/8592095/)_

```python
class Solution1960_MaximumProductOfTheLengthOfTwoPalindromicSubstrings_Approach1:
    def maxProduct(self, s: str) -> int:
        n = len(s)
        hlen = [0] * n
        center = right = 0

        # Manacher (odd radii only)
        for i in range(n):
            if i < right:
                hlen[i] = min(right - i, hlen[2 * center - i])
            while (0 <= i - 1 - hlen[i]
                   and i + 1 + hlen[i] < n
                   and s[i - 1 - hlen[i]] == s[i + 1 + hlen[i]]):
                hlen[i] += 1
            if right < i + hlen[i]:
                center, right = i, i + hlen[i]

        prefix = [0] * n
        suffix = [0] * n

        # place maximal odd palindromes
        for i in range(n):
            prefix[i + hlen[i]] = max(prefix[i + hlen[i]], 2 * hlen[i] + 1)
            suffix[i - hlen[i]] = max(suffix[i - hlen[i]], 2 * hlen[i] + 1)

        # expand shorter concentric candidates (length decreases by 2)
        for i in range(1, n):
            prefix[n - i - 1] = max(prefix[n - i - 1], prefix[n - i] - 2)
            suffix[i] = max(suffix[i], suffix[i - 1] - 2)

        # prefix / suffix maxima
        for i in range(1, n):
            prefix[i] = max(prefix[i - 1], prefix[i])
            suffix[n - i - 1] = max(suffix[n - i - 1], suffix[n - i])

        return max(prefix[i - 1] * suffix[i] for i in range(1, n))
```

### 🐍 Python 2: Maximum Product of the Length of Two Palindromic Substrings. — [`Solution1960_MaximumProductOfTheLengthOfTwoPalindromicSubstrings_Approach2.py`](./Solution1960_MaximumProductOfTheLengthOfTwoPalindromicSubstrings_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-of-the-length-of-two-palindromic-substrings/solutions/8142731/)_

```python
class Solution1960_MaximumProductOfTheLengthOfTwoPalindromicSubstrings_Approach2:
    def maxProduct(self, s: str) -> int:
        n = len(s)

        # Manacher's algo
        hlen = [0]*n # half-length
        center = right = 0 
        for i in range(n): 
            if i < right: hlen[i] = min(right - i, hlen[2*center - i])
            while 0 <= i-1-hlen[i] and i+1+hlen[i] < len(s) and s[i-1-hlen[i]] == s[i+1+hlen[i]]: 
                hlen[i] += 1
            if right < i+hlen[i]: center, right = i, i+hlen[i]

        prefix = [0]*n
        suffix = [0]*n
        for i in range(n): 
            prefix[i+hlen[i]] = max(prefix[i+hlen[i]], 2*hlen[i]+1)
            suffix[i-hlen[i]] = max(suffix[i-hlen[i]], 2*hlen[i]+1)

        for i in range(1, n): 
            prefix[~i] = max(prefix[~i], prefix[~i+1]-2)
            suffix[i] = max(suffix[i], suffix[i-1]-2)

        for i in range(1, n): 
            prefix[i] = max(prefix[i-1], prefix[i])
            suffix[~i] = max(suffix[~i], suffix[~i+1])

        return max(prefix[i-1]*suffix[i] for i in range(1, n))
```

### 🐍 Python 3: MANACHER +Prefix+ Suffix +TWEAKS + HARDEST Q on planet  — [`Solution1960_MaximumProductOfTheLengthOfTwoPalindromicSubstrings_Approach3.py`](./Solution1960_MaximumProductOfTheLengthOfTwoPalindromicSubstrings_Approach3.py)

#### 📝 Explanation

<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-of-the-length-of-two-palindromic-substrings/solutions/7606659/)_

```python
class Solution1960_MaximumProductOfTheLengthOfTwoPalindromicSubstrings_Approach3:
    def maxProduct(self, s: str) -> int:
        #MANACHER O(n)---------------------------------------------------------------------------------------------------------------------

        #transforing the string s adddding # in it to make it of odd legnth
        t = '#'+ "#".join(s) +'#' #t is the transformed string with hastags
        n = len(t)

        P = [0]*n  #to store the palindromic shits
        #one thing to not that at even values it will be sotring the palindromic radiuses of hashtags which we don care about

        #BOX variables_________________________
        center = 0     #Index of center of box 
        right  = 0     #Right boundary of box 

        max_len = 0      #Max band in room length till now 
        max_center = 0   #It's index

        #MAIN LOOP___________________________________________________________________________________________________

        for i in range(n):

            mirror = 2*center-i

            if i<right: 
                #reuse then
                P[i]= min(P[mirror], (right-i))


            #EXPAND IN ALL CASE 
            l = i - (P[i]+1) 
            r = i + (P[i]+1)
            while l>=0 and r<n and t[l]==t[r]:
                P[i]+=1
                l-=1#--
                r+=1#++


            #Update the box 
            if right< i+P[i] : #Update the box center and boundary. 
                right = i+P[i]
                center = i 


            #update answer variable
            if max_len < P[i]: #Update the box center and boundary. 
                max_len = P[i]
                max_center = i
        #-----------------------------------------------------------------------------------
        #FOUND OUT LPS
        # HastaggedLPS = t[ max_center - max_len : max_center+max_len+1 ]

        # cleanLPS = HastaggedLPS.replace('#', "")

        # len_LPS = len(cleanLPS)
        #-----------------------------------------------------------------------------------
    #========================================================================================================================



        # P array is already filled  by above code

        #Note that for the filled p array,at all the even indices filled in the p array 
        #denotes the radius of the hashtag characters only, so we don't need them.
        # We only care about the odd positions. 

        # t = "#z#a#a#a#x#b#b#b#y#"
        # s = "zaaaxbbby"
        Pclean = []
        for i in range(n):
            if i%2==1:
                Pclean.append((P[i]+1)//2)
        #print(Pclean) #[1, 1, 2, 1, 1, 1, 2, 1, 1]
        #index.          0  1  2  3  4  5  6  7  8
        N = len(Pclean)


#PREFIXARR===========================================================
        prefix = [0]*N

        for i in range(N):
            radius = Pclean[i]
            length = 2*radius - 1
            end = i + radius - 1
            if end < N:
                prefix[end] = max(prefix[end], length)

        # Shrink RIGHT-TO-LEFT: palindrome of len L ending at i+1
        # => sub-palindrome of len L-2 ending at i
        for i in range(N-2, -1, -1):
            prefix[i] = max(prefix[i], prefix[i+1] - 2)

        # Carry forward the best seen so far
        for i in range(1, N):
            prefix[i] = max(prefix[i], prefix[i-1])


    #SUFFIX===========================================================
        suffix = [0]*N

        for i in range(N):
            radius = Pclean[i]
            length = 2*radius - 1
            start = i - radius + 1
            if 0 <= start < N:
                suffix[start] = max(suffix[start], length)

        # Shrink LEFT-TO-RIGHT: palindrome of len L starting at i-1
        # => sub-palindrome of len L-2 starting at i
        for i in range(1, N):
            suffix[i] = max(suffix[i], suffix[i-1] - 2)

        # Carry backward the best seen so far
        for i in range(N-2, -1, -1):
            suffix[i] = max(suffix[i], suffix[i+1])


    #ANSWER===========================================================
        ans = 0
        for i in range(N-1):
            ans = max(ans, prefix[i] * suffix[i+1])

        return ans
#============================================================================================================================================
```
