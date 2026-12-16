# Problem: Find Resultant Array After Removing Anagrams
# Approach: Simple Explnation || Beats 100% || JAVA,C++,PYTHON
# Source: https://leetcode.com/problems/find-resultant-array-after-removing-anagrams/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach3:
    def removeAnagrams(self, words: List[str]) -> List[str]:
        ana = [''.join(sorted(w)) for w in words]
        ans = [words[0]]

        for i in range(1, len(words)):
            if ana[i] != ana[i - 1]:
                ans.append(words[i])

        return ans
