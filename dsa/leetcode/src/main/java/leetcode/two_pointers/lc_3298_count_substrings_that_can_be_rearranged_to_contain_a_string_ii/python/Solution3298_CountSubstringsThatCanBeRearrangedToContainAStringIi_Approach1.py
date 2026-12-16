# Problem: Count Substrings That Can Be Rearranged to Contain a String II
# Approach: O(n), not O(26n)
# Source: https://leetcode.com/problems/count-substrings-that-can-be-rearranged-to-contain-a-string-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import Counter


class Solution3298_CountSubstringsThatCanBeRearrangedToContainAStringIi_Approach1:
    def validSubstringCount(self, word1: str, word2: str) -> int:
        ans = l = k = 0
        cnt = Counter(word2)
        cnt1 = Counter()
        for r in range(len(word1)):
            cnt1[word1[r]] += 1
            if cnt1[word1[r]] == cnt[word1[r]]: k+=1

            while k == len(cnt):
                cnt1[word1[l]]-=1
                if cnt1[word1[l]] == cnt[word1[l]]-1:
                    k-=1
                l+=1
            ans+=l
        return ans
