# Problem: Lexicographically Minimum String After Removing Stars
# Approach: CPP / JAVA / PYTHON ||🫅GREEDY ||👍100% beats ||😊easy to understand
# Source: https://leetcode.com/problems/lexicographically-minimum-string-after-removing-stars/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import heapq
from collections import defaultdict, deque

class Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach2(object):
    def clearStars(self, s):
        n = len(s)
        pq = []  # Min-heap to store characters
        m = defaultdict(deque)  # Map character -> deque of indices
        keep = [True] * n  # Marks whether to keep character at index

        for i in range(n):
            if s[i] == '*':
                smallest = heapq.heappop(pq)  # Get smallest character
                idx = m[smallest].pop()      # Remove last occurrence index
                keep[i] = False              # Mark '*' for removal
                keep[idx] = False            # Mark smallest char for removal
            else:
                heapq.heappush(pq, s[i])
                m[s[i]].append(i)

        # Build result from characters not marked for removal
        return ''.join(s[i] for i in range(n) if keep[i])
