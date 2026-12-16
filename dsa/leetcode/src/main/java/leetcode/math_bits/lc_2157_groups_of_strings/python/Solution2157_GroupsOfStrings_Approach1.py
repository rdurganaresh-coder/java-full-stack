# Problem: Groups of Strings
# Approach: 🚀 TS RECORD SPEED. Bitmask DFS for Groups of Strings. Beats 100%🏆| Hash Table Inspired
# Source: https://leetcode.com/problems/groups-of-strings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2157_GroupsOfStrings_Approach1:
    def groupStrings(self, words: List[str]) -> List[int]:
        def to_mask(word: str) -> int:
            mask = 0
            for char in word:
                mask |= 1 << (ord(char) - ord("a"))
            return mask

        masks = [to_mask(w) for w in words]
        mask_count = Counter(masks)
        visited = set()

        def dfs(cur: int) -> int:
            stack = [cur]
            size = 0
            while stack:
                node = stack.pop()
                if node in visited:
                    continue
                visited.add(node)
                size += mask_count[node]

                for i in range(26):
                    if node & (1 << i):
                        neighbor = node ^ (1 << i)
                        if neighbor in mask_count and neighbor not in visited:
                            stack.append(neighbor)
                for i in range(26):
                    if not (node & (1 << i)):
                        neighbor = node | (1 << i)
                        if neighbor in mask_count and neighbor not in visited:
                            stack.append(neighbor)
                for i in range(26):
                    if node & (1 << i):
                        for j in range(26):
                            if not (node & (1 << j)):
                                neighbor = (node ^ (1 << i)) | (1 << j)
                                if neighbor in mask_count and neighbor not in visited:
                                    stack.append(neighbor)
            return size

        groups, max_group = 0, 0
        for m in mask_count:
            if m not in visited:
                groups += 1
                max_group = max(max_group, dfs(m))

        return [groups, max_group]
