# Problem: Binary Watch
# Approach: 🌟 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥
# Source: https://leetcode.com/problems/binary-watch/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0401_BinaryWatch_Approach3:
    def readBinaryWatch(self, turnedOn: int) -> List[str]:
        result = []

        for hour in range(12):

            for minute in range(60):

                if (bin(hour).count('1') + bin(minute).count('1')) == turnedOn:

                    time = f"{hour}:{minute:02d}"
                    result.append(time)

        return result
