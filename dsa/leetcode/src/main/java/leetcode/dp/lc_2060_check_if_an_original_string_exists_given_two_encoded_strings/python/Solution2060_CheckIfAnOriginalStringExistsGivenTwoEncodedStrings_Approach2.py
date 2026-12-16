# Problem: Check if an Original String Exists Given Two Encoded Strings
# Approach: Optimized DP with Memoization with Explanation 
# Source: https://leetcode.com/problems/check-if-an-original-string-exists-given-two-encoded-strings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach2:
    def possiblyEquals(self, s1: str, s2: str) -> bool:
        def try_digits_s1(i, j, diff):
            nonlocal m
            step = 0
            # slide over s1 till you have a digit 
            while i + step < m and s1[i + step].isdigit():
                # get the digit
                digit = int(s1[i: i + step + 1])

                # return True if dfs starting at i + step + 1 for s1 is valid
                if dfs(i + step + 1, j, diff + digit):
                    return True

                # move step pointer
                step += 1

            return False

        def try_digits_s2(i, j, diff):
            nonlocal n
            step = 0

            # slide over s1 till you have a digit 
            while j + step < n and s2[j + step].isdigit():
                # get the digit
                digit = int(s2[j: j + step + 1])

                # return True if dfs starting at j + step + 1 for s2 is valid
                if dfs(i, j + step + 1, diff - digit):
                    return True

                # move step pointer
                step += 1

            return False

        def dfs(i, j, diff):
            nonlocal m, n

            # base1
            if i == m and j == n:
                return True if diff == 0 else False

            # base2; not feasible
            if i > m or j > n:
                return False

            # seen before
            if (i, j, diff) in memo:
                return memo[(i, j, diff)]

            # otherwise; compute memo[(i, j, diff)]

            res = False

            # try with s1
            if i < m and s1[i].isdigit():
                temp = try_digits_s1(i, j, diff)
                res = res or temp

            # try with s2
            elif j < n and s2[j].isdigit():
                temp = try_digits_s2(i, j, diff)
                res = res or temp

            # move s1 pointer one step
            elif diff < 0:
                temp = dfs(i + 1, j, diff + 1)
                res = res or temp

            # move s2 pointer one step
            elif diff > 0:
                temp = dfs(i, j + 1, diff - 1)
                res = res or temp

            # found a match move s1 and s2 pointers 
            elif i < m and j < n and s1[i] == s2[j]:
                temp =  dfs(i + 1, j + 1, diff)
                res = res or temp

            # update
            memo[(i, j, diff)] = res

            return memo[(i, j, diff)]

        m, n = len(s1), len(s2)

        # memo[(i, j, j)] := True/False if we can match s1[i:] and s2[j:] with total diff s.t. diff := count the total mismatch s1 - s2
        memo = dict()

        return dfs(0, 0, 0)
