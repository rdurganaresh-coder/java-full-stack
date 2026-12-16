# Problem: Ransom Note
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/ransom-note/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import Counter

class Solution0383_RansomNote_Approach2:
    def canConstruct(self, ransomNote: str, magazine: str) -> bool:
        r_counter = Counter(ransomNote)
        m_counter = Counter(magazine)
        # magazine contains (>=) ransomNote
        for c in ransomNote:
            if m_counter[c] < r_counter[c]:
                return False
        return True
