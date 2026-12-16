# Problem: Rabbits in Forest
# Approach: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART 
# Source: https://leetcode.com/problems/rabbits-in-forest/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import Counter
from math import ceil

class Solution0781_RabbitsInForest_Approach1:
    def numRabbits(self, answers: List[int]) -> int:
        freq = Counter(answers)
        total = 0
        for k, v in freq.items():
            group_size = k + 1
            groups = ceil(v / group_size)
            total += groups * group_size
        return total
