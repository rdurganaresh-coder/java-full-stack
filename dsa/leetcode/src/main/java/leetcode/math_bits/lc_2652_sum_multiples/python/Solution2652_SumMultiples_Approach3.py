# Problem: Sum Multiples
# Approach: Simple ✅ | Clean ✨ | Beats 93% 🔥 | Optimized ⚙️ | Easy to Understand 📘 
# Source: https://leetcode.com/problems/sum-multiples/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2652_SumMultiples_Approach3:
    def sumOfMultiples(self, n):
        count = 0
        for i in range(1, n+1):
            if i % 3 == 0 or i % 5 == 0 or i % 7 == 0:
                count += i
        return count
