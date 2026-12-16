# Problem: Sentence Similarity III
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/sentence-similarity-iii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1813_SentenceSimilarityIii_Approach1:
    def areSentencesSimilar(self, s1: str, s2: str) -> bool:
        deque1 = deque(s1.split())
        deque2 = deque(s2.split())
        # Compare the prefixes or beginning of the strings.
        while deque1 and deque2 and deque1[0] == deque2[0]:
            deque1.popleft()
            deque2.popleft()
        # Compare the suffixes or ending of the strings.
        while deque1 and deque2 and deque1[-1] == deque2[-1]:
            deque1.pop()
            deque2.pop()
        return not deque1 or not deque2
