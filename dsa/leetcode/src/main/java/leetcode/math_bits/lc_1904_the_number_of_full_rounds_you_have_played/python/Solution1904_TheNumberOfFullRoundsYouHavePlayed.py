# Problem: The Number of Full Rounds You Have Played
# Approach: Python3
# Source: https://leetcode.com/problems/the-number-of-full-rounds-you-have-played/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1904_TheNumberOfFullRoundsYouHavePlayed:
    def numberOfRounds(self, loginTime: str, logoutTime: str) -> int:
        loginHour, loginMin   = (int(x) for x in loginTime.split(":"))
        logoutHour, logoutMin = (int(x) for x in logoutTime.split(":"))

        # adjust logoutHour
        if loginHour > logoutHour or ((loginHour == logoutHour) and (loginMin > logoutMin)):
            logoutHour += 24
        # adjust logoutMin
        logoutMin = (int(logoutMin) // 15) * 15
        # adjust loginMin
        if loginMin % 15 > 0:
            loginMin = ((loginMin // 15) + 1) * 15

        totalTime = (((logoutHour*60)+logoutMin)-((loginHour*60)+loginMin))
        if totalTime < 15:
            return 0
        else:
            return totalTime//15
