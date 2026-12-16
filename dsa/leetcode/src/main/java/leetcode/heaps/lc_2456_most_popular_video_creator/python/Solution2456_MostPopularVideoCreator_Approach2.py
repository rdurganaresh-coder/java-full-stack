# Problem: Most Popular Video Creator
# Approach: Python | C++ HashMap
# Source: https://leetcode.com/problems/most-popular-video-creator/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2456_MostPopularVideoCreator_Approach2:
    def mostPopularCreator(self, creators: List[str], ids: List[str], views: List[int]) -> List[List[str]]:
        videos: dict[str, int] = dict()
        authors: dict[str, int] = dict()
        bound: int = 0
        for i in range(len(creators)):
            authors[creators[i]] = authors.get(creators[i], 0) + views[i]
            bound = max(bound, authors[creators[i]])
            if creators[i] not in videos: videos[creators[i]] = i
            elif views[videos[creators[i]]] < views[i]: videos[creators[i]] = i
            elif views[videos[creators[i]]] == views[i] and ids[videos[creators[i]]] > ids[i]: videos[creators[i]] = i
        output: list[list[str]] = []
        for author, views in authors.items():
            if views != bound: continue
            output.append([author, ids[videos[author]]])
        return output
