# Problem: The Score of Students Solving Math Expression
# Approach: DP, MCM
# Source: https://leetcode.com/problems/the-score-of-students-solving-math-expression/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2019_TheScoreOfStudentsSolvingMathExpression_Approach3:

    def __init__(self):
        self.mem = {}

    def findVals(self, s, i, j):
        if j - 1 == i:
            return {int(s[i])}
        if (i, j) in self.mem:
            return self.mem[(i, j)]
        arr = set()
        for k in range(i + 1, j, 2):
            left = self.findVals(s, i, k) 
            right = self.findVals(s, k + 1, j)
            for x in left:
                for y in right:
                    num = x + y if s[k] == '+' else x * y
                    if num <= 1000:
                        arr.add(num)
        self.mem[(i, j)] = arr
        return arr

    def scoreOfStudents(self, s: str, answers: list[int]) -> int:
        n = len(s)
        m = len(answers)
        vals = self.findVals(s, 0, n)
        terms = s.split('+')
        correctVal = 0
        for x in terms:
            nums = x.split('*')
            num = 1
            for z in nums:
                num *= int(z)
            correctVal += num
        ans = 0
        for i in range(m):
            if answers[i] == correctVal:
                ans += 5
            elif answers[i] in vals:
                ans += 2
        return ans
