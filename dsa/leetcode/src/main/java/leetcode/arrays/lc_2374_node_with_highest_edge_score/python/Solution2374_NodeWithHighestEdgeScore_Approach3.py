# Problem: Node With Highest Edge Score
# Approach: simple solution using hashmap in python
# Source: https://leetcode.com/problems/node-with-highest-edge-score/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from typing import List
from collections import defaultdict

class Solution2374_NodeWithHighestEdgeScore_Approach3:
    def edgeScore(self, edges: List[int]) -> int:
        hash = defaultdict(int)

        for i, n in enumerate(edges):
            hash[n] += i

        sortedhash = sorted(hash.items(), key=lambda x: (-x[1], x[0]))
        return sortedhash[0][0]
