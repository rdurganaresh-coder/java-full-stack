# Problem: Largest Number After Mutating Substring
# Approach: 🔥 Greedy + Dry Run | Simple Python Solution
# Source: https://leetcode.com/problems/largest-number-after-mutating-substring/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1946_LargestNumberAfterMutatingSubstring_Approach3:
    def maximumNumber(self, num: str, change: List[int]) -> str:
        num=list(num)
        c=False
        for i in range(len(num)):
            a=int(num[i])
            if change[a]>a:
                num[i]=str(change[a])
                c=True
            elif change[a]==a and c:
                continue
            elif c:
                break
        return "".join(num)
