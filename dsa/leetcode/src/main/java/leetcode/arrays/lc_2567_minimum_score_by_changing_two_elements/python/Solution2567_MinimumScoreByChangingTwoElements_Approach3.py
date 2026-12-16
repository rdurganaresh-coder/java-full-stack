# Problem: Minimum Score by Changing Two Elements
# Approach: ✅ Trim the Ends: Left, Right or Both | O(n) | Beats 100%
# Source: https://leetcode.com/problems/minimum-score-by-changing-two-elements/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2567_MinimumScoreByChangingTwoElements_Approach3:
    def minimizeSum(self, nums: List[int]) -> int:
        small = nsmallest(3, nums)
        large = nlargest(3, nums)
        return min(large[0] - small[2], large[1] - small[1], large[2] - small[0])
