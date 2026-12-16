# Problem: Minimum Deletions to Make Array Beautiful
# Approach: 🔁✨ "Minimum Deletions to Make Array Beautiful" ✨🔁 || C++ || JAVA || PYTHON
# Source: https://leetcode.com/problems/minimum-deletions-to-make-array-beautiful/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2216_MinimumDeletionsToMakeArrayBeautiful_Approach1:
    def minDeletion(self, nums: List[int]) -> int:
        stack = []
        deletions = 0

        for num in nums:
            if len(stack) % 2 == 0:
                stack.append(num)
            else:
                if stack[-1] == num:
                    deletions += 1
                else:
                    stack.append(num)

        if len(stack) % 2 != 0:
            deletions += 1

        return deletions
