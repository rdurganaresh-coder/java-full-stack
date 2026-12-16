# Problem: Greatest English Letter in Upper and Lower Case
# Approach: 2309. Greatest English Letter in Upper and Lower Case
# Source: https://leetcode.com/problems/greatest-english-letter-in-upper-and-lower-case/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2309_GreatestEnglishLetterInUpperAndLowerCase:
    def greatestLetter(self, s: str) -> str:
        for c in range(25, -1, -1):  # Iterate from 'Z' to 'A'
            upper = chr(c + 65)  # Uppercase letter
            lower = chr(c + 97)  # Lowercase letter
            if upper in s and lower in s:
                return upper
        return ""
