# Problem: Find Longest Awesome Substring
# Approach: Easy to understand | LC 1371 and LC 1542 and LC 1915 | These questions help you to build intution
# Source: https://leetcode.com/problems/find-longest-awesome-substring/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1542_FindLongestAwesomeSubstring_Approach2:
    def longestAwesome(self, s: str) -> int:
        mp = {0:-1}
        xr=0
        ans = 0
        for j,ch in enumerate(s):
            bit = 1<<(ord(ch)-ord('0'))
            xr^=bit
            if xr in mp:
                ans = max(ans,j-mp.get(xr,0))

            for i in range(10):
                bit = 1<<i
                check = xr^bit
                if check in mp:
                    ans = max(ans,j-mp.get(check,0))

            if xr not in mp:
                mp[xr] = j
        return ans
