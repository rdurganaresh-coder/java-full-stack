# Problem: Find All Duplicates in an Array
# Approach: ✅ One Line Solution
# Source: https://leetcode.com/problems/find-all-duplicates-in-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0442_FindAllDuplicatesInAnArray_Approach1:
    def findDuplicate(self, a: List[int]) -> int:
        return [q+1 for v in a if a[q:=abs(v)-1]<0 or setitem(a,q,-a[q])]
