# Problem: Maximize the Confusion of an Exam
# Approach: ✅CLEAN CODE✅| BEATS 💯 [C++/JAVA/PYTHON/JS]⚡| OPTIMAL SOLUTION with EXPLANATION🗝️
# Source: https://leetcode.com/problems/maximize-the-confusion-of-an-exam/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2024_MaximizeTheConfusionOfAnExam:
    def maxConsecutiveAnswers(self, answerKey: str, k: int) -> int:
        l = 0
        r = 0
        falseCnt = 0
        trueCnt = 0
        result = 0
        n = len(answerKey)
        while r < n:
            if answerKey[r] == 'T':
                trueCnt += 1
            if answerKey[r] == 'F':
                falseCnt += 1
            while trueCnt > k and falseCnt > k:
                if answerKey[l] == 'T':
                    trueCnt -= 1
                if answerKey[l] == 'F':
                    falseCnt -= 1
                l += 1
            result = max(result, r - l + 1)
            r += 1
        return result
