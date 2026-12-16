# Problem: Friends Of Appropriate Ages
# Approach: ✅ Two Simple Lines of Code
# Source: https://leetcode.com/problems/friends-of-appropriate-ages/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0825_FriendsOfAppropriateAges_Approach1:
    def numFriendRequests(self, a: List[int]) -> int:
        z = itemgetter(*range(max(a)+1))(Counter(a))
        return sum(fx*(fy-(x==y)) for x,fx in enumerate(z) 
            for y,fy in enumerate(z) if not (y<=0.5*x+7 or y>x))
