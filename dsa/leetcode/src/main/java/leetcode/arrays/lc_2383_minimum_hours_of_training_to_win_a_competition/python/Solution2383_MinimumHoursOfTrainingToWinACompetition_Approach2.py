# Problem: Minimum Hours of Training to Win a Competition
# Approach: Beats 100%
# Source: https://leetcode.com/problems/minimum-hours-of-training-to-win-a-competition/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2383_MinimumHoursOfTrainingToWinACompetition_Approach2:
    def minNumberOfHours(self, initialEnergy: int, initialExperience: int, energy: List[int], experience: List[int]) -> int:
        res=0
        val=sum(energy)+1-initialEnergy #find minimum energy that we required
        if val>0:
            res+=val

        for i in experience: #now calculate experience
            if i>=initialExperience: #if don't have sufficent experience take time for gain experience
                val=i-(initialExperience-1)
                res+=val
                initialExperience+=val
            initialExperience+=i

        return res
