# Problem: Find the Maximum Number of Elements in Subset
# Approach: divide nums wrt 3, 13,177,31622 & Py3 fast code|beats 100%
# Source: https://leetcode.com/problems/find-the-maximum-number-of-elements-in-subset/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach3:
    def maximumLength(self, nums: List[int]) -> int:
        M=31622
        freq=Counter(nums)
        ans=1
        if (f1:=freq[1])>0:
            ans=f1-((f1&1)==0)
            freq.pop(1)
        if ans>=9: return ans

        for x,f in freq.items():
            if x>M: continue
            cnt=0
            y=x
            while y<=M and freq[y]>=2:
                cnt+=2
                y*=y
            cnt+=(freq[y]>=1)*2-1
            ans=max(ans, cnt)
            if ans==9: break
        return ans
