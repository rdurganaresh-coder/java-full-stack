# Problem: Count Substrings With K-Frequency Characters I
# Approach: O(n)
# Source: https://leetcode.com/problems/count-substrings-with-k-frequency-characters-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import Counter


class Solution3325_CountSubstringsWithKFrequencyCharactersI_Approach1:
    def numberOfSubstrings(self, s: str, k: int) -> int:
        cnt = Counter()
        l = ans = 0
        nk = 0
        for r in range(len(s)):
            cnt[s[r]] += 1
            if cnt[s[r]] == k: nk+=1
            while nk > 0:
                cnt[s[l]] -= 1
                if cnt[s[l]] == k-1:nk-=1
                l+=1
            ans += l
        return ans
