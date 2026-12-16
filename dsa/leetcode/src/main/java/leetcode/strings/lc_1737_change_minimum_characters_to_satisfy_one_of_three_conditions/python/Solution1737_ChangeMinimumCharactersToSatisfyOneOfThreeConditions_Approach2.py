# Problem: Change Minimum Characters to Satisfy One of Three Conditions
# Approach: Easy Python Solution
# Source: https://leetcode.com/problems/change-minimum-characters-to-satisfy-one-of-three-conditions/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach2:
    def minCharacters(self, a: str, b: str) -> int:
        answer = float('inf')

        for char in range(ord('a'), ord('z') + 1):
            c = chr(char)

            # first, making both arrays equal to char
            curr = 0
            for i in a:
                if i == c:
                    continue
                curr += 1
            for j in b:
                if j == c:
                    continue
                curr += 1

            answer = min(answer, curr)

            # the two operations below this line wont work for z
            if c == 'z':
                break

            curr = 0

            # second, making every character in a <= c and in b > c
            for i in a:
                if i <= c:
                    continue
                curr += 1
            for j in b:
                if j > c:
                    continue
                curr += 1

            answer = min(answer, curr)

            curr = 0

            # third, making every character in b <= c and in a > c
            for i in a:
                if i > c:
                    continue
                curr += 1
            for j in b:
                if j <= c:
                    continue
                curr += 1

            answer = min(answer, curr)

        return answer
