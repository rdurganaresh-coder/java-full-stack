# Problem: Minimum Hours of Training to Win a Competition
# Approach: 2383. Minimum Hours of Training to Win a C... Time complexity: O(N + M), Space complexity: O(1)
# Source: https://leetcode.com/problems/minimum-hours-of-training-to-win-a-competition/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2383_MinimumHoursOfTrainingToWinACompetition_Approach1:
    def minNumberOfHours(self, initial_energy, initial_experience, opponent_energies, opponent_experiences):
        last_opponent_energy = opponent_energies[-1]
        ret_val = last_opponent_energy + 1
        last_opponent_energy_index = len(opponent_energies) - 1
        i = last_opponent_energy_index - 1
        while (i >= 0):
            ret_val += opponent_energies[i]
            i -= 1
        ret_val -= initial_energy
        if (ret_val < 0):
            ret_val = 0

        curr_experience = initial_experience
        for i, opponent_experience in enumerate(opponent_experiences):
            if opponent_experience>=curr_experience:
                ret_val+=opponent_experience - curr_experience + 1
                curr_experience += opponent_experience - curr_experience + 1
            curr_experience += opponent_experience

        return ret_val
