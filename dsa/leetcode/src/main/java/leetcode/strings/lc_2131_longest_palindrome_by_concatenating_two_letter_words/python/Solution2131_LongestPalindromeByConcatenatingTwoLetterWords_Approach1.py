# Problem: Longest Palindrome by Concatenating Two Letter Words
# Approach: 🔥SIMPLE💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART 
# Source: https://leetcode.com/problems/longest-palindrome-by-concatenating-two-letter-words/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import Counter

class Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach1:
    def longestPalindrome(self, words):
        freq = Counter(words)
        ans = 0
        has_center = False

        for word in list(freq.keys()):
            rev = word[::-1]
            if word == rev:
                pairs = freq[word] // 2
                ans += pairs * 4
                freq[word] -= pairs * 2
                if freq[word] == 1:
                    has_center = True
            else:
                if rev in freq:
                    pairs = min(freq[word], freq[rev])
                    ans += pairs * 4
                    freq[word] -= pairs
                    freq[rev] -= pairs

        if has_center:
            ans += 2

        return ans
