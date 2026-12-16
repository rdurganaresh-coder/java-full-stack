# Problem: Sum of Digits of String After Convert
# Approach: 💌💫BEATS 100% 💫[RUNTIME🧠✅] | SIMPLE EXPLANATION (C++/Python/Java/Js)
# Source: https://leetcode.com/problems/sum-of-digits-of-string-after-convert/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1945_SumOfDigitsOfStringAfterConvert_Approach3:
    def getLucky(self, s: str, k: int) -> int:
        res = ''

        for c in s: 
            res += str(ord(c) - ord('a') + 1)

        for i in range(k): 
            res = str(sum([int(c) for c in res]))
        return int(res)
