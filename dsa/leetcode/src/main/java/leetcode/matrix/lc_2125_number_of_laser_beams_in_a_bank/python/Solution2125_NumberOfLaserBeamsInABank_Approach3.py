# Problem: Number of Laser Beams in a Bank
# Approach: 🔥 String.count() + Consecutive Row Multiplication | Laser Beams Explained in Python 💥
# Source: https://leetcode.com/problems/number-of-laser-beams-in-a-bank/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2125_NumberOfLaserBeamsInABank_Approach3:
    def numberOfBeams(self, bank: List[str]) -> int:

        interList = []

        for element in bank:

            if (element.count('1') != 0):
                interList.append(element.count('1'))

        beamCount = 0

        if (len(interList) == 1):
            return beamCount
        else:

            i = 0
            while (i < len(interList) - 1):

                beamCount += interList[i] * interList[i + 1]
                i += 1

        return beamCount
