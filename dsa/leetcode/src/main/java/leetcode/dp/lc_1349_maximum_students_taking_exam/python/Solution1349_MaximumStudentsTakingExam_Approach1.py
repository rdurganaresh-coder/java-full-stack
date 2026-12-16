# Problem: Maximum Students Taking Exam
# Approach: python3
# Source: https://leetcode.com/problems/maximum-students-taking-exam/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1349_MaximumStudentsTakingExam_Approach1:
    def maxStudents(self, seats: List[List[str]]) -> int:
        m, n = len(seats), len(seats[0])

        broken = []

        for row in seats:
            mask = 0

            for c in range(n):
                if row[c] == '#':
                    mask |= 1 << c

            broken.append(mask)

        dp = {0: 0}

        for r in range(m):
            next_dp = {}

            for curr in range(1 << n):
                if curr & broken[r]:
                    continue

                if curr & (curr >> 1):
                    continue

                students = curr.bit_count()

                for prev, count in dp.items():
                    if curr & (prev >> 1):
                        continue

                    if curr & (prev << 1):
                        continue

                    next_dp[curr] = max(
                        next_dp.get(curr, 0),
                        count + students
                    )

            dp = next_dp

        return max(dp.values())
