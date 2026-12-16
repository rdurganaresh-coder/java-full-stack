# Problem: Maximum Population Year
# Approach: Python3 || Beats 100% 🌟🔥|| Prefix Sum || Line sweep algorithm 💡
# Source: https://leetcode.com/problems/maximum-population-year/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1854_MaximumPopulationYear_Approach2:
    def maximumPopulation(self, logs: List[List[int]]) -> int:
        # Create an array to track population changes
        people = [0] * 101  # 1950 to 2050 = 101 years

        # Mark population changes for each log
        for birth, death in logs:
            people[birth - 1950] += 1  # A person is born
            people[death - 1950] -= 1  # A person dies

        # Calculate the total population for each year
        for i in range(1, 101):
            people[i] += people[i - 1]

        # Find the year with the maximum population
        max_population = max(people)
        return people.index(max_population) + 1950
