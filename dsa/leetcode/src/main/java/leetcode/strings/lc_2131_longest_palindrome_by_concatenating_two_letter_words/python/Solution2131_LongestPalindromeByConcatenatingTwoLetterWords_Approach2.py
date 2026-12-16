# Problem: Longest Palindrome by Concatenating Two Letter Words
# Approach: 2D array/Counter Freq count C/C++/Py3||beats 100%
# Source: https://leetcode.com/problems/longest-palindrome-by-concatenating-two-letter-words/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach2:
    def longestPalindrome(self, words: List[str]) -> int:
        freq=Counter(words)
        pal=0
        hasDouble=False
        for key, val in freq.items():
            if key[0]==key[1]:
                pal+=val//2*4
                if val&1: hasDouble=True
            elif key[0]<key[1]:
                rev=key[1]+key[0]
                pal+=min(val, freq[rev] )*4
        return pal+hasDouble*2
