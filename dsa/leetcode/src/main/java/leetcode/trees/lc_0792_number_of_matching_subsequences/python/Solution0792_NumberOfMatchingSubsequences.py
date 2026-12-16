# Problem: Number of Matching Subsequences
# Approach: 🚀 Fast Match Tracker: Count Matching Subsequences in One Pass!
# Source: https://leetcode.com/problems/number-of-matching-subsequences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import defaultdict, deque

class Solution0792_NumberOfMatchingSubsequences:
    def numMatchingSubseq(self, s: str, words: List[str]) -> int:
        buckets = defaultdict(deque)
        for word in words:
            buckets[word[0]].append((word, 0))

        count = 0
        for c in s:
            queue = buckets[c]
            for _ in range(len(queue)):
                word, i = queue.popleft()
                i += 1
                if i == len(word):
                    count += 1
                else:
                    buckets[word[i]].append((word, i))
        return count
