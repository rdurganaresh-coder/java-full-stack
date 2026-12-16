# Problem: The Score of Students Solving Math Expression
# Approach: Easy Recursive Python Solution
# Source: https://leetcode.com/problems/the-score-of-students-solving-math-expression/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from typing import List

class Solution2019_TheScoreOfStudentsSolvingMathExpression_Approach2:
    def scoreOfStudents(self, s: str, answers: List[int]) -> int:
        def compute_correct(s):
            nums= []
            i = 0
            while i < len(s):
                if s[i].isdigit():
                    nums.append(int(s[i]))
                else:
                    if s[i] == '*':
                        nums[-1] = nums[-1] * int(s[i + 1])
                    else:
                        nums.append(int(s[i + 1]))
                    i += 1
                i += 1
            return sum(nums)

        correct = compute_correct(s)
        memo = {}

        def compute_all(l, r):
            if (l, r) in memo:
                return memo[(l, r)]
            if l == r:
                return {int(s[l])}

            results = set()
            for i in range(l + 1, r, 2):
                op = s[i]
                left_vals = compute_all(l, i - 1)
                right_vals = compute_all(i + 1, r)
                for a in left_vals:
                    for b in right_vals:
                        val = a * b if op == '*' else a + b
                        if 0 <= val <= 1000: 
                            results.add(val)
            memo[(l, r)] = results
            return results

        all_answers = compute_all(0, len(s) - 1)
        total = 0
        for ans in answers:
            if ans == correct:
                total += 5
            elif ans in all_answers:
                total += 2
        return total
