# Problem: Lexicographically Minimum String After Removing Stars
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/lexicographically-minimum-string-after-removing-stars/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach1:
    def clearStars(self, s: str) -> str:
        cnt = [[] for _ in range(26)]
        arr = list(s)
        for i, c in enumerate(arr):
            if c != "*":
                cnt[ord(c) - ord("a")].append(i)
            else:
                for j in range(26):
                    if cnt[j]:
                        arr[cnt[j].pop()] = "*"
                        break
        return "".join(c for c in arr if c != "*")
