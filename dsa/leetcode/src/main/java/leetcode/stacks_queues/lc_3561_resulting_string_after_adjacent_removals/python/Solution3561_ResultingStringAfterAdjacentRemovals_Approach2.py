# Problem: Resulting String After Adjacent Removals
# Approach: ✅ Don't Start Over, Step Back | No Arithmetic
# Source: https://leetcode.com/problems/resulting-string-after-adjacent-removals/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


# the two neighbours of every letter
near = {ch: {ascii_lowercase[i - 1], ascii_lowercase[i - 25]} for i, ch in enumerate(ascii_lowercase)}


class Solution3561_ResultingStringAfterAdjacentRemovals_Approach2:
    def resultingString(self, s: str) -> str:
        stack = ['']
        for ch in s:
            if stack[-1] in near[ch]:
                stack.pop()
            else:
                stack.append(ch)
        return ''.join(stack)
