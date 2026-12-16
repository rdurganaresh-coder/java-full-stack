# Problem: Using a Robot to Print the Lexicographically Smallest String
# Approach: I will give you idea, You Code || Most Easy Explanation + Dry Runs
# Source: https://leetcode.com/problems/using-a-robot-to-print-the-lexicographically-smallest-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2434_UsingARobotToPrintTheLexicographicallySmallestString_Approach3:
    def robotWithString(self, s: str) -> str:
        from collections import Counter

        ans = []
        t = []
        freq = Counter(s)
        sml = 'a'

        for c in s:
            if c == sml:
                ans.append(c)
            else:
                t.append(c)

            freq[c] -= 1
            if freq[c] == 0:
                del freq[c]

            while sml <= 'z' and sml not in freq:
                sml = chr(ord(sml) + 1)

            while t and t[-1] <= sml:
                ans.append(t.pop())

        while t:
            ans.append(t.pop())

        return ''.join(ans)
