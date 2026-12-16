# Problem: Count Good Meals
# Approach: Simple Two-Sum Approach with Python
# Source: https://leetcode.com/problems/count-good-meals/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import defaultdict
class Solution1711_CountGoodMeals:
    def countPairs(self, deliciousness: List[int]) -> int:
        #Create frequency dictionary
        counts = defaultdict(int)
        for num in deliciousness:
            counts[num] += 1

        #For each power of 2
        numSolutions = 0
        for i in range(22):
            twoPower = 2**i

            #Do the Two-Sum problem
            visited = set()
            for num in deliciousness:
                if num in visited:
                    continue

                complement = twoPower - num
                complementCount = counts[complement]
                if complementCount == 0:
                    continue  
                if num == complement:
                    numSolutions += (complementCount * (complementCount - 1)) // 2
                else:
                    numSolutions += complementCount * counts[num]
                numSolutions %= (10**9) + 7

                visited.add(num)
                visited.add(complement)

        return numSolutions
