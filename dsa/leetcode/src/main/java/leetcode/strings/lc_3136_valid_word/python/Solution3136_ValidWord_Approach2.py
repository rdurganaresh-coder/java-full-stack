# Problem: Valid Word
# Approach: Regular Expressions  || Beats 100%
# Source: https://leetcode.com/problems/valid-word/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3136_ValidWord_Approach2:
    def isValid(self, word: str) -> bool:
        regex = r"(?i)(?=^.*[b-df-hj-np-tv-z])(?=.*[aieou])^[a-z0-9]{3,}$"
        return re.search(regex, word) is not None
