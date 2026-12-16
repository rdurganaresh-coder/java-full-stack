# Problem: Rearrange Characters to Make Target String
# Approach: easiest two liner - Python
# Source: https://leetcode.com/problems/rearrange-characters-to-make-target-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2287_RearrangeCharactersToMakeTargetString:
    def rearrangeCharacters(self, s: str, target: str) -> int:
        counter = collections.Counter(s)
        return min([counter[t]//count for t,count in Counter(target).items()])
