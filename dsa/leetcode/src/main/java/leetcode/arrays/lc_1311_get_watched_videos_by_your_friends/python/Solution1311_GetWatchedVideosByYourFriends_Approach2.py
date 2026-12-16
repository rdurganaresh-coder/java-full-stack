# Problem: Get Watched Videos by Your Friends
# Approach: Simple Solution
# Source: https://leetcode.com/problems/get-watched-videos-by-your-friends/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import deque, Counter
class Solution1311_GetWatchedVideosByYourFriends_Approach2:
    def watchedVideosByFriends(self, watchedVideos: List[List[str]], friends: List[List[int]], id: int, level: int) -> List[str]:
        n = len(friends)

        visited = [False] * n
        q = deque([(id, 0)])
        visited[id] = True

        target_people = []

        while q:
            person, dist = q.popleft()

            if dist == level:
                target_people.append(person)
                continue

            for f in friends[person]:
                if not visited[f]:
                    visited[f] = True
                    q.append((f, dist + 1))

        freq = Counter()
        for p in target_people:
            for vid in watchedVideos[p]:
                freq[vid] += 1

        return sorted(freq.keys(), key=lambda x: (freq[x], x))
