# Problem: Check If String Is a Prefix of Array
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1961_CheckIfStringIsAPrefixOfArray_Approach1:
    def isPrefixString(self, s: str, words: List[str]) -> bool:
        i = 0
        n = len(s)
        for word in words:
            for ch in word:
                if i < n and ch == s[i]:
                    i += 1
                else:
                    # s ended early or the current character does not match
                    return False
            if i == n:
                # The prefix condition is satisfied
                return True
        # s still has characters left after all words have been traversed
        return False
