# Problem: Maximum Students Taking Exam
# Approach: Maximum Students Taking Exam — Bitmask DP & Seat Constraint Optimization.
# Source: https://leetcode.com/problems/maximum-students-taking-exam/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1349_MaximumStudentsTakingExam_Approach2:
    def maxStudents(self, seats: List[List[str]]) -> int:

        m,n = len(seats),len(seats[0])
        dp = {}

        def dfs(prev_row,cur_row,pos):
            r,c = pos//n,pos%n
            if r==m: return 0
            if c==0:
                prev_row = cur_row
                cur_row = 0

            if (prev_row,cur_row,pos) in dp: return dp[(prev_row,cur_row,pos)]

            seat,not_seat = 0,0
            not_seat = dfs(prev_row,cur_row,pos+1)

            if seats[r][c]==".":
                left = c>0 and cur_row&1<<(c-1)
                up_l = c>0 and r>0 and prev_row&1<<(c-1)
                up_r = c<n-1 and r>0 and prev_row&1<<(c+1)
                if not left and not up_l and not up_r: 
                    cur_row^=1<<c
                    seat = 1 + dfs(prev_row,cur_row,pos+1)
                    cur_row^=1<<c

            dp[(prev_row,cur_row,pos)] = max(seat,not_seat)
            return dp[(prev_row,cur_row,pos)]

        return dfs(0,0,0)
