# Problem: Merge Similar Items
# Approach: 🌟 Simplest Solution For Beginners | 100% Beats 💯🔥🗿
# Source: https://leetcode.com/problems/merge-similar-items/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2363_MergeSimilarItems:
    def mergeSimilarItems(self, items1: List[List[int]], items2: List[List[int]]) -> List[List[int]]:
        my_dict = dict(items1)
        for k, v in items2:
            if k in my_dict:
                my_dict[k] += v
            else:
                my_dict[k] = v
        return sorted(my_dict.items())
