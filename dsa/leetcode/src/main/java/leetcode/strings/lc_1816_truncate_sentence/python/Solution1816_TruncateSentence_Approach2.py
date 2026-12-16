# Problem: Truncate Sentence
# Approach: Clean ✅ | Simple ✨ | Beats 💯% | 2-Liner 📝| Easy to Understand 💡 
# Source: https://leetcode.com/problems/truncate-sentence/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1816_TruncateSentence_Approach2:
    def truncateSentence(self, s: str, k: int) -> str:
        words = s.split()
        news = ""
        for i in range(k):
            news += words[i]
            if i != k-1:
                news += " "
        return news
