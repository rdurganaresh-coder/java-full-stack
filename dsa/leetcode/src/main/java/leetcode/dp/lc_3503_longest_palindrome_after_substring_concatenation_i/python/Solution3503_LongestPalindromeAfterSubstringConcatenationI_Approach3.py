# Problem: Longest Palindrome After Substring Concatenation I
# Approach: Very easy approach with basic idea 
# Source: https://leetcode.com/problems/longest-palindrome-after-substring-concatenation-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach3:
    def longestPalindrome(self, s: str, t: str) -> int:
        max_len=0
        for i in range(len(s)):
            for j in range(i,len(s)+1):
                st1=s[i:j]
                for k in range(len(t)):
                    for l in range(k,len(t)+1):
                        st2=t[k:l]
                        combined=st1+st2
                        if(combined==combined[::-1]):
                            max_len=max(max_len,len(combined))
        return max_len
