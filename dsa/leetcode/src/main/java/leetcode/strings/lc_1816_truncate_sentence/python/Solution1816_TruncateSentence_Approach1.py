# Problem: Truncate Sentence
# Approach: Truncate Sentence | Very Easy Approach | 100% beat time🤩 | Just 2 Lines of Code✨🔥
# Source: https://leetcode.com/problems/truncate-sentence/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1816_TruncateSentence_Approach1:
    def truncateSentence(self, s: str, k: int) -> str:
        s=s.split(" ")[:k]
        return " ".join(s)
