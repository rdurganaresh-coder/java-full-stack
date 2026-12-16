# Problem: Longest Chunked Palindrome Decomposition
# Approach: Most Easiest Approach Without DP and Rolling Hash , Works 100 % 
# Source: https://leetcode.com/problems/longest-chunked-palindrome-decomposition/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1147_LongestChunkedPalindromeDecomposition:
    def longestDecomposition(self, text: str) -> int:
        n=len(text);k=0;totallen=0
        str1_start=0
        str1_end=0
        str2_start=n-1
        str2_end=n
        while str1_end<str2_start:
            if text[str1_start:str1_end+1]==text[str2_start:str2_end]:
                totallen+=len(text[str2_start:str2_end]*2)
                k+=1;str1_start=str1_end+1;str2_end=str2_start
            str1_end+=1;str2_start-=1
        if(totallen<n):
            return (k*2)+1
        return k*2
