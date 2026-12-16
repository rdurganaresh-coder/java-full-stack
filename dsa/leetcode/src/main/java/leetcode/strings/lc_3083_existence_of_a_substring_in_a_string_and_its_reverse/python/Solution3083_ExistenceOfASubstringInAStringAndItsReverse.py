# Problem: Existence of a Substring in a String and Its Reverse
# Approach: ✅ One Line Solution
# Source: https://leetcode.com/problems/existence-of-a-substring-in-a-string-and-its-reverse/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3083_ExistenceOfASubstringInAStringAndItsReverse:
    def isSubstringPresent(self, s: str) -> bool:
        return search(r'(?=(.)(.)).*\2\1',s)
