# Problem: Rabbits in Forest
# Approach: ✅ Python | very easy solution | one line uwu
# Source: https://leetcode.com/problems/rabbits-in-forest/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import Counter
from math import ceil

class Solution0781_RabbitsInForest_Approach3:
    def numRabbits(self, answers):
        return sum(ceil(c / (x + 1)) * (x + 1) for x, c in Counter(answers).items())
