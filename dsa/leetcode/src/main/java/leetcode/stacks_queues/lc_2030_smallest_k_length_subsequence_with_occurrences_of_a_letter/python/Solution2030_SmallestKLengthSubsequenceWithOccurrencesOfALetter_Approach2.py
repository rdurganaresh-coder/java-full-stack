# Problem: Smallest K-Length Subsequence With Occurrences of a Letter
# Approach: 14 lines easy stack
# Source: https://leetcode.com/problems/smallest-k-length-subsequence-with-occurrences-of-a-letter/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2030_SmallestKLengthSubsequenceWithOccurrencesOfALetter_Approach2:
    def smallestSubsequence(self, s: str, k: int, letter: str, repetition: int) -> str:
        stk = []
        cnt = Counter(s)
        instk = Counter()
        n = len(s)
        for i, c in enumerate(s):
            while stk and n - i >= k - len(stk) + 1 and \
            ((stk[-1] > c and (stk[-1] != letter or (stk[-1] == letter and instk[letter] + cnt[letter] > repetition))) or \
            (stk[-1] <= c and c == letter and k - len(stk) < repetition - instk[letter])): 
                instk[stk[-1]] -= 1
                stk.pop()
            cnt[c] -= 1
            instk[c] += 1
            stk.append(c)
        return "".join(stk)[:k]
