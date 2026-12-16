# Problem: Maximum Number of Words Found in Sentences
# Approach: Very Simple to understand | Easy Approach |  Count Spaces
# Source: https://leetcode.com/problems/maximum-number-of-words-found-in-sentences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2114_MaximumNumberOfWordsFoundInSentences:
    def mostWordsFound(self, s: List[str]) -> int:
        max_words = 0
        for sentence in s:
            cnt = len(sentence.split(" "))
            max_words = max(max_words, cnt)
        return max_words
