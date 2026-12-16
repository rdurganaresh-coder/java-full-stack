# Problem: Find Indices of Stable Mountains
# Approach: Clean & Simple ✅ | Beats 100% ⚡ | Efficient 🚀 | Easy Explanation 📖 | Beginner Friendly 🌟
# Source: https://leetcode.com/problems/find-indices-of-stable-mountains/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3285_FindIndicesOfStableMountains_Approach1(object):
    def stableMountains(self, height, threshold):
        l = []
        for i in range(1,len(height)):
            if height[i-1] > threshold :
                l.append(i)
        return l
