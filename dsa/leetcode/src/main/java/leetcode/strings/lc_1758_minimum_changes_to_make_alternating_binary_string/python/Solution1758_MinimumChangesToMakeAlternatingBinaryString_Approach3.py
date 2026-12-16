# Problem: Minimum Changes To Make Alternating Binary String
# Approach: several Iterative codes->branchless->1-line||Beats 100%
# Source: https://leetcode.com/problems/minimum-changes-to-make-alternating-binary-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach3:
    def minOperations(self, s: str) -> int:
        n=len(s)
        op=[0]*2

        for i in range(0, n, 2):
            op[ord(s[i])&1]+=1
            if i+1<n:
                op[1-(ord(s[i+1])&1)]+=1
        return min(op[0], op[1])
