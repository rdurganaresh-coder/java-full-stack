# Problem: Minimum Hours of Training to Win a Competition
# Approach: Clean Linear Solution
# Source: https://leetcode.com/problems/minimum-hours-of-training-to-win-a-competition/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2383_MinimumHoursOfTrainingToWinACompetition_Approach3:
    def minNumberOfHours(self, myEn: int, myXp: int, opEn: List[int], opXp: List[int]) -> int:
        neededEn = neededXp = 0
        for i in range(len(opEn)):
            if myEn <= opEn[i]:
                neededEn += opEn[i] - myEn + 1
                myEn = opEn[i] + 1
            myEn -= opEn[i]
            if myXp <= opXp[i]:
                neededXp += opXp[i] - myXp + 1
                myXp = opXp[i] + 1
            myXp += opXp[i]
        return neededEn + neededXp
