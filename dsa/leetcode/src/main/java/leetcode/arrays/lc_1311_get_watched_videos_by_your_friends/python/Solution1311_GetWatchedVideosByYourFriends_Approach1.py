# Problem: Get Watched Videos by Your Friends
# Approach: python3
# Source: https://leetcode.com/problems/get-watched-videos-by-your-friends/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1311_GetWatchedVideosByYourFriends_Approach1:
    def watchedVideosByFriends(self, watchedVideos: List[List[str]],
                 friends: List[List[int]], id: int, level: int) -> List[str]:

        unseen = set(range(len(watchedVideos))) - (row:={id})

        for _ in range(level):
            unseen-= row
            row = set(chain(*[friends[r] for r in row])) & unseen

        ctr = Counter(chain(*[watchedVideos[r] for r in row]))
        return sorted(ctr.keys(), key = lambda x: (ctr[x],x))
