# Problem: Sort Vowels in a String
# Approach: Vowel mask+ freq count+ counting sort||0ms Beats 100%
# Source: https://leetcode.com/problems/sort-vowels-in-a-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2785_SortVowelsInAString_Approach2:
    def sortVowels(self, s: str) -> str:
        freq=Counter(s)
        vowel='AEIOUaeiou'
        count, v, j=0, freq['A'], 0
        s=list(s)
        for i, c in enumerate(s):
            if ((0x208222>>(ord(c)&31))&1)==0: continue
            while count>=v:
                j+=1
                v+=freq[vowel[j]]
            s[i]=vowel[j]
            count+=1
        return "".join(s)
