# Problem: Check If a String Contains All Binary Codes of Size K
# Approach:  Easy C++ | Optimal Solution | You DON’T Need to Generate 2^k Strings! 🤯 | C++, Java & Python
# Source: https://leetcode.com/problems/check-if-a-string-contains-all-binary-codes-of-size-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1461_CheckIfAStringContainsAllBinaryCodesOfSizeK_Approach2:
    def hasAllCodes(self, s: str, k: int) -> bool:
        st = set()

        for i in range(len(s) - k + 1):
            st.add(s[i:i+k])

        return len(st) == 2**k
