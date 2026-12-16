# Problem: Construct the Longest New String
# Approach: Best Simple Solution|| Full Explanation|| O(1) time complexity|| O(1) Space Complexity|| 
# Source: https://leetcode.com/problems/construct-the-longest-new-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2745_ConstructTheLongestNewString:
    def longestString(self, x: int, y: int, z: int) -> int:
        return 2*z + (min(x,y)*2 + 1)*2 if x != y else 2*z + (min(x,y)*2 )*2
