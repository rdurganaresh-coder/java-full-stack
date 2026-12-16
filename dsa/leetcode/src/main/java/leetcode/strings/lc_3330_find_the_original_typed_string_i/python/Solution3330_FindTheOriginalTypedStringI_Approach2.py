# Problem: Find the Original Typed String I
# Approach: 🔥🍥 NARUTO - HOW IT’S DONE? 🔥🍥 - STEP BY STEP SIMPLE EASIEST EXPLANATION 🧠
# Source: https://leetcode.com/problems/find-the-original-typed-string-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3330_FindTheOriginalTypedStringI_Approach2:
    def possibleStringCount(self, word: str) -> int:
        ans = 1         # flawless case
        i, n = 0, len(word)

        while i < n:
            j = i
            while j < n and word[j] == word[i]:
                j += 1              # walk to block end
            ans += (j - i - 1)      # add (L‑1) extra originals
            i = j                   # jump to next block
        return ans
