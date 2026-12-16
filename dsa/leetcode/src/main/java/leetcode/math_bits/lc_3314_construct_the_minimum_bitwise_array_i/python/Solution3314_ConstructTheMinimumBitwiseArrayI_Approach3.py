# Problem: Construct the Minimum Bitwise Array I
# Approach: B K's Solution(100% Beats🚀|| Single Loop🎯|| Bitwise Magic Tricks😎)
# Source: https://leetcode.com/problems/construct-the-minimum-bitwise-array-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3314_ConstructTheMinimumBitwiseArrayI_Approach3:
    def minBitwiseArray(self, nums: List[int]) -> List[int]:
        ans = []
        for n in nums:
            if n != 2:
                ans.append(n - ((n + 1) & (-n - 1)) // 2)
            else:
                ans.append(-1)
        return ans
