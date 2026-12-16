# Problem: Largest Number After Mutating Substring
# Approach: Easy and Simple Solution for Beginners
# Source: https://leetcode.com/problems/largest-number-after-mutating-substring/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1946_LargestNumberAfterMutatingSubstring_Approach1:
    def maximumNumber(self, num: str, change: List[int]) -> str:
        a=list(num)
        flag=False
        for i in range(len(a)):
            b=int(a[i])
            if b<change[b]:
                a[i]=str(change[b])
                flag=True
            elif b==change[b] or not flag:
                continue
            else:
                break
        return "".join(a)
