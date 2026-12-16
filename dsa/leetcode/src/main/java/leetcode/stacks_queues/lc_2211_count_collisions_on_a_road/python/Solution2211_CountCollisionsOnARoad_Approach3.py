# Problem: Count Collisions on a Road
# Approach:  Prefix–Suffix Trimming | Python | with Illustration 
# Source: https://leetcode.com/problems/count-collisions-on-a-road/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2211_CountCollisionsOnARoad_Approach3:
    def countCollisions(self, directions: str) -> int:
        directions = directions.lstrip("L")
        directions = directions.rstrip("R")

        return directions.count("R") + directions.count("L")
