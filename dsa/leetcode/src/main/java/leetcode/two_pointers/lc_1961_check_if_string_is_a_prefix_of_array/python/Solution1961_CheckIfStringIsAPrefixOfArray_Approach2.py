# Problem: Check If String Is a Prefix of Array
# Approach: ⚡ Beats 100% | 🧩 Prefix String | 💡 Simple String + Array Approach 🚀
# Source: https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1961_CheckIfStringIsAPrefixOfArray_Approach2:
    def isPrefixString(self, s: str, words: List[str]) -> bool:
        result = ""

        for word in words:
            result += word
            if result == s:
                return True

        return False
