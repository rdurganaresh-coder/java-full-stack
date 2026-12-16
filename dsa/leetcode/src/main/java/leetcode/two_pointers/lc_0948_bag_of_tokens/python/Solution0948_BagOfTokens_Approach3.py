# Problem: Bag of Tokens
# Approach: Python3.  ||  12 lines, iterative, deque ||  T/S: 71% / 68%
# Source: https://leetcode.com/problems/bag-of-tokens/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0948_BagOfTokens_Approach3:
    def bagOfTokensScore(self, tokens: List[int], power: int) -> int:

        tokens, ans, score = deque(sorted(tokens)), 0, 0

        while tokens:
            if tokens[0] <= power:
                power-= tokens.popleft()
                score+= 1
                ans = max(ans, score)

            elif score > 0:
                power+= tokens.pop()
                score-= 1

            else:
                return ans

        return ans
