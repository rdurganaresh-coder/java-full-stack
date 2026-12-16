# Problem: Number of Black Blocks
# Approach: Beginner Friendly Python Code
# Source: https://leetcode.com/problems/number-of-black-blocks/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2768_NumberOfBlackBlocks_Approach2:
    def countBlackBlocks(self, m: int, n: int, coordinates: List[List[int]]) -> List[int]:
        hashmap = {}

        for x, y in coordinates:
            dirs = [(0,0), (-1,0), (0,-1), (-1,-1)]
            for i, j in dirs:
                if 0 <= x+i < (m-1)  and 0 <= y+j < (n-1):
                    if (x+i, y+j) in hashmap:
                        hashmap[(x+i, y+j)] += 1
                    else:
                        hashmap[(x+i, y+j)] = 1

        num_blocks = (m-1)*(n-1)
        out = [0]*5

        total = 0
        for key in hashmap:
            out[hashmap[key]] += 1
            total += 1

        out[0] = num_blocks - total
        return out
