# Problem: Longest Palindrome by Concatenating Two Letter Words
# Approach: ✅ Three Simple Lines of Code
# Source: https://leetcode.com/problems/longest-palindrome-by-concatenating-two-letter-words/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach3:
    def longestPalindrome(self, a: List[str]) -> int:
        z = Counter(a)
        return (sum((min(z[s],z[s[::-1]]),z[s]//2*2)[s[0]==s[1]] for s in z)
            +any(f&1 for s,f in z.items() if s[0]==s[1]))*2
