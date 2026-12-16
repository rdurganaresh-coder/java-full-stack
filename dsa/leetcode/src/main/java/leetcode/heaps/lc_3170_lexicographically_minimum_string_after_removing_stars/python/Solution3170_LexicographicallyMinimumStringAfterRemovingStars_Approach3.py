# Problem: Lexicographically Minimum String After Removing Stars
# Approach: 🔥BEATS 💯%🎯 | WITHOUT HEAP  |✨SUPER EASY BEGINNERS👏| JAVA | JS | C | C++ | PYTHON | DART
# Source: https://leetcode.com/problems/lexicographically-minimum-string-after-removing-stars/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach3:
    def clearStars(self, s: str) -> str:
        from collections import defaultdict

        freq = defaultdict(list)
        a_ord = ord('a')

        for i, ch in enumerate(s):
            if ch == '*':
                for j in range(26):
                    if freq[chr(a_ord + j)]:
                        freq[chr(a_ord + j)].pop()
                        break
            else:
                freq[ch].append(i)

        keep = [False] * len(s)
        for indices in freq.values():
            for idx in indices:
                keep[idx] = True

        return ''.join(s[i] for i in range(len(s)) if keep[i])
