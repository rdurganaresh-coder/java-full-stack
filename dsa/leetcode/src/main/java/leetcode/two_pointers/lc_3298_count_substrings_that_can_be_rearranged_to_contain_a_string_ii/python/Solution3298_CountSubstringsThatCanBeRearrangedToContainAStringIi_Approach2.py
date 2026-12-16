# Problem: Count Substrings That Can Be Rearranged to Contain a String II
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/count-substrings-that-can-be-rearranged-to-contain-a-string-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3298_CountSubstringsThatCanBeRearrangedToContainAStringIi_Approach2:
    def validSubstringCount(self, word1: str, word2: str) -> int:
        need = [0]*26
        a = ord('a')
        for c in word2:
            need[ord(c)-a] += 1
        curr = [0]*26
        miss = len(word2)
        cnt, left = 0, 0
        for right, ch in enumerate(word1):
            j = ord(ch)-a
            curr[j] += 1
            if need[j] and curr[j] <= need[j]:
                miss -= 1
            while left <= right and miss == 0 and curr[ord(word1[left])-a] > need[ord(word1[left])-a]:
                curr[ord(word1[left])-a] -= 1
                left += 1
            if miss == 0:
                cnt += left+1
        return cnt
