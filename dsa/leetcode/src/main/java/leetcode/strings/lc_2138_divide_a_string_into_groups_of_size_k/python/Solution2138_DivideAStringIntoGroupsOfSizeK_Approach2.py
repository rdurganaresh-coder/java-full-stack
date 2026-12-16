# Problem: Divide a String Into Groups of Size k
# Approach: division with mod, divide s & fill the last substring|C++ C Py3 beats 100%
# Source: https://leetcode.com/problems/divide-a-string-into-groups-of-size-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2138_DivideAStringIntoGroupsOfSizeK_Approach2:
    def divideString(self, s: str, k: int, fill: str) -> List[str]:
        q, r =divmod(len(s), k)
        ans=[""]*(q+(r>0))
        for i in range(q):
            ans[i]=s[i*k:(i+1)*k]
        if r>0:
            ans[-1]=s[q*k:]
            ans[-1]+=fill*(k-r)
        return ans
