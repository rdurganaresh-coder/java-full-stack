# Problem: Group Anagrams
# Approach: 【Video】Create keys for group of strings - 2 solutions
# Source: https://leetcode.com/problems/group-anagrams/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0049_GroupAnagrams_Approach1:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:    
        ans = defaultdict(list)

        for s in strs:
            key = "".join(sorted(s))
            ans[key].append(s)

        return list(ans.values())
