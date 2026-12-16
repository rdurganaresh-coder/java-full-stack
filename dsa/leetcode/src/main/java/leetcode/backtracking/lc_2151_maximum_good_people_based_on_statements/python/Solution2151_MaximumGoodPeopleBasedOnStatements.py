# Problem: Maximum Good People Based on Statements
# Approach: python bitmasking enumerating all possible assignments
# Source: https://leetcode.com/problems/maximum-good-people-based-on-statements/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2151_MaximumGoodPeopleBasedOnStatements:
    def maximumGood(self, statements: List[List[int]]) -> int:
        n = len(statements)

        # bitmask represents 1 assignment
        # bit i = 1 -> person i is good
        # bit i = 0 -> person i is bad

        max_good = 0
        for assignment in range(1 << n):
            valid_assignment = True 

            # check all good people in this assignment
            for person in range(n):
                person_good = (assignment >> person) & 1
                if person_good:
                    statement = statements[person]

                    for other_person in range(n):
                        if statement[other_person] != 2:
                            other_good = (assignment >> other_person) & 1
                            if statement[other_person] != other_good:
                                valid_assignment = False
                                break
                    if not valid_assignment:
                        break

            # after checking everyone
            if valid_assignment:
                # count how many people are good in this assignment
                # and update max
                count = bin(assignment).count('1')
                max_good = max(max_good, count)

        return max_good
