# Problem: Put Marbles in Bags
# Approach: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART 
# Source: https://leetcode.com/problems/put-marbles-in-bags/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from typing import List

class Solution2551_PutMarblesInBags_Approach3:
    def putMarbles(self, weights: List[int], k: int) -> int:
        splits = [weights[i] + weights[i + 1] for i in range(len(weights) - 1)]

        # Min Partition Sum
        splits.sort()
        minSplit = sum(splits[:k - 1])

        # Max Partition Sum
        maxSplit = sum(splits[-(k - 1):])

        return maxSplit - minSplit
