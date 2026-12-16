# Problem: Camelcase Matching
# Approach: ✅ Two Simple Lines of Code
# Source: https://leetcode.com/problems/camelcase-matching/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1023_CamelcaseMatching:
    def camelMatch(self, q: List[str], p: str) -> List[bool]:
        p = '[a-z]*'+'[a-z]*'.join(p)+'[a-z]*$'
        return [bool(match(p,q)) for q in q]
