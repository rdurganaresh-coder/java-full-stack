# Problem: Shuffle the Array
# Approach: [Beats 100%🔥] | Easy Explanation🚀 | Java, C++, Python, JavaScript
# Source: https://leetcode.com/problems/shuffle-the-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1470_ShuffleTheArray:
    def shuffle(self, nums: List[int], n: int) -> List[int]:
        ans = [0] * (2 * n)
        for i in range(2 * n):
            if i % 2 == 0:
                ans[i] = nums[i // 2]
            else:
                ans[i] = nums[n + i // 2]
        return ans
