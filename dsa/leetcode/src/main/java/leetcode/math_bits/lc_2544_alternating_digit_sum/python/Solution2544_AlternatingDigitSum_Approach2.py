# Problem: Alternating Digit Sum
# Approach: 💯 Beats 100% | No String Conversion | Beginner-Friendly Solution | Java | C++ | Python
# Source: https://leetcode.com/problems/alternating-digit-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2544_AlternatingDigitSum_Approach2(object):
    def alternateDigitSum(self, n):
        sum0, sum1, count = 0, 0, 0
        while n != 0:
            if count % 2 == 0:
                sum0 += n % 10
            else:
                sum1 += n % 10
            n //= 10
            count += 1
        return (sum1 - sum0) if count % 2 == 0 else (sum0 - sum1)
