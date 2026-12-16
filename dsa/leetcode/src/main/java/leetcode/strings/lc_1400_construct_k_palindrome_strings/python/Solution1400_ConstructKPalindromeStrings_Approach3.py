# Problem: Construct K Palindrome Strings
# Approach: ✅🔥BEATS 99%🔥 || 3 UNIQUE APPROACHES TO Construct K Palindrome Strings 💡|| CONCISE CODE ✅
# Source: https://leetcode.com/problems/construct-k-palindrome-strings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1400_ConstructKPalindromeStrings_Approach3:
    def canConstruct(self, s: str, k: int) -> bool:
        if len(s) < k:
            return False
        sorted_s = sorted(s)

        odd_count = 0
        i = 0

        while i < len(sorted_s):
            char = sorted_s[i]
            count = 0
            while i < len(sorted_s) and sorted_s[i] == char:
                count += 1
                i += 1
            if count % 2 == 1:
                odd_count += 1

        return odd_count <= k
