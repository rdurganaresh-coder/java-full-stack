# Problem: Replace Question Marks in String to Minimize Its Value
# Approach:  minimizeStringValue
# Source: https://leetcode.com/problems/replace-question-marks-in-string-to-minimize-its-value/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3081_ReplaceQuestionMarksInStringToMinimizeItsValue:
    def minimizeStringValue(self, s: str) -> str:

        freq = [0]*26
        q_idx = []

        for i, c in enumerate(s):
            if c == '?':
                q_idx.append(i)
            else:
                freq[ord(c)-97] += 1

        heap = [(freq[i], i) for i in range(26)]
        heapq.heapify(heap)

        assigned = []
        for _ in q_idx:
            f, ch = heapq.heappop(heap)
            assigned.append(ch)
            heapq.heappush(heap, (f+1, ch))

        assigned.sort()

        ans = list(s)
        for i, idx in enumerate(q_idx):
            ans[idx] = chr(assigned[i] + 97)

        return "".join(ans)
