# Problem: Properties Graph
# Approach: ⚡EASY✅ AND SHORT CODE🍨|| BEATS 💯🚀||【C++/Java/Py3/JS】⌚CLEAN EXPLANATION ⌚
# Source: https://leetcode.com/problems/properties-graph/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3493_PropertiesGraph_Approach1:
    def find(self, x, parent):
        if parent[x] == x:
            return x
        parent[x] = self.find(parent[x], parent)  # Path compression
        return parent[x]

    def numberOfComponents(self, properties, k):
        n = len(properties)
        parent = [i for i in range(n)]
        cnt = [[0] * 101 for _ in range(n)]  # Presence array

        for i in range(n):
            for num in properties[i]:
                cnt[i][num] = 1

            for j in range(i):
                common_count = sum(1 for num in range(1, 101) if cnt[i][num] and cnt[j][num])

                if common_count >= k:
                    parent[self.find(j, parent)] = self.find(i, parent)

        return sum(1 for i in range(n) if self.find(i, parent) == i)
