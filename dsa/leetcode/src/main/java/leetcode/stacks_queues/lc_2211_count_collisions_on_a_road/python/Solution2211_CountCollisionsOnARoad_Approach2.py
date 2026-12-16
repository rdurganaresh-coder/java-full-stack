# Problem: Count Collisions on a Road
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/count-collisions-on-a-road/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2211_CountCollisionsOnARoad_Approach2:
    def countCollisions(self, directions: str) -> int:
        dirs = directions.lstrip("L").rstrip("R")
        return len(dirs) - dirs.count("S")
