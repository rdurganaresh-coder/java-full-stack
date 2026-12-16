# Problem: Maximum Number of Vowels in a Substring of Given Length
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/maximum-number-of-vowels-in-a-substring-of-given-length/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1456_MaximumNumberOfVowelsInASubstringOfGivenLength_Approach2:
    def maxVowels(self, s: str, k: int) -> int:
        l, res, total = 0, 0, 0
        vowels = "aeiou"

        for r in range(len(s)):
            if s[r] in vowels:
                total += 1
            if (r - l + 1) > k:
                if s[l] in vowels:
                    total -= 1
                l += 1
            res = max(res, total)
        return res
