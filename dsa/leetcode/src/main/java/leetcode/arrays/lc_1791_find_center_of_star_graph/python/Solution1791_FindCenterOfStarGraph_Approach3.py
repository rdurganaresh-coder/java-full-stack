# Problem: Find Center of Star Graph
# Approach: Simple & Clean ✨ | Beats 100% 🚀 | Optimized ⚙️ | Easy Explanation 📘 | Beginner-Friendly 👶✅
# Source: https://leetcode.com/problems/find-center-of-star-graph/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1791_FindCenterOfStarGraph_Approach3(object):
    def findCenter(self, edges):
        degree = {}
        for i in edges:
            for j in i:
                if j not in degree:
                    degree[j] = 1
                else:
                    degree[j] += 1
        return  max(degree, key=degree.get)
