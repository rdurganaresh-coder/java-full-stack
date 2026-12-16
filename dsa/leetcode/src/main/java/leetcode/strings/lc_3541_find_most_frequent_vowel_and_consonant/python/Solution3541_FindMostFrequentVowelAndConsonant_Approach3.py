# Problem: Find Most Frequent Vowel and Consonant
# Approach: vowel mask+freq  no if|beats 100%
# Source: https://leetcode.com/problems/find-most-frequent-vowel-and-consonant/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3541_FindMostFrequentVowelAndConsonant_Approach3:
    def maxFreqSum(self, s: str) -> int:
        freq=Counter(s)
        maxCV=[0]*2
        for i, f in freq.items():
            idx=((1<<(ord(i)-97)) & 0x104111)!=0
            maxCV[idx]=max(maxCV[idx], f)
        return maxCV[0]+maxCV[1]
