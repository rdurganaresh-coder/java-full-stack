# Problem: Number of Ways to Separate Numbers
# Approach: 1977. Number of Ways to Separate Numbers (Python Solution)
# Source: https://leetcode.com/problems/number-of-ways-to-separate-numbers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1977_NumberOfWaysToSeparateNumbers_Approach2:
    MOD = 1000000007

    def numberOfCombinations(self, num: str) -> int:
        n = len(num)  # length of the input string

        # If the entire string starts with '0',
        # then the first number would have a leading zero → invalid.
        if num[0] == '0':
            return 0

        # -------------------------------------------------------------------------- #
        # same[i][j] = LCP length of suffix starting at i and suffix starting at j   #
        # i.e., longest common prefix between:                                       #
        #   num[i:], num[j:]                                                         #
        #                                                                            #
        # This allows O(1) lexicographic comparison between two substrings.          #
        # -------------------------------------------------------------------------- #
        same = [[0 for _ in range(n + 1)] for _ in range(n + 1)]

        # Precompute LCP using bottom-up DP
        for i in range(n - 1, -1, -1):
            for j in range(n - 1, -1, -1):
                # Only need upper triangle (i <= j)
                # because we only compare previous segment with current segment
                # and previous always starts before current.
                if i <= j and num[i] == num[j]:
                    same[i][j] = same[i + 1][j + 1] + 1

        # ------------------------------------------------------------ #
        # True DP definition (conceptual):                             #
        #                                                              #
        # dp[i][j] = number of valid ways to split prefix num[0..j]    #
        #             such that the last number starts at index i      #
        #                                                              #
        # Instead of storing dp explicitly,                            #
        # we maintain prefix sums over i:                              #
        #                                                              #
        # pref[i][j] = dp[0][j] + dp[1][j] + ... + dp[i][j]            #
        #                                                              #
        # This lets us compute range sums in O(1).                     #
        # ------------------------------------------------------------ #
        pref = [[0 for _ in range(n)] for _ in range(n)]

        # Base case:
        # For j >= 0:
        # If last number starts at index 0,
        # there is exactly 1 way to form the prefix num[0..j]
        # (the whole substring itself).
        for j in range(n):
            pref[0][j] = 1

        # Iterate over possible start index of last number
        for i in range(1, n):

            # If num[i] == '0', we cannot start a number here
            # (leading zero not allowed).
            #
            # So dp[i][j] = 0 for all j.
            # Therefore pref[i][j] = pref[i-1][j].
            if num[i] == '0':
                for j in range(n):
                    pref[i][j] = pref[i - 1][j]
                continue

            # Now consider all possible end positions j >= i
            for j in range(i, n):

                length = j - i + 1   # length of current number
                prevStart = i - length  # start index of previous number (equal length case)

                count = 0  # this will compute dp[i][j]

                # --------------------------------------------------------- #
                # Case 1: previous number would start before index 0        #
                #                                                           #
                # That means current number is longer than entire prefix.   #
                # So all previous numbers are strictly shorter.             #
                #                                                           #
                # All shorter numbers are automatically smaller.            #
                # So sum over all dp[*][i-1].                               # 
                # --------------------------------------------------------- #
                if prevStart < 0:
                    count = pref[i - 1][i - 1]

                else:
                    # ----------------------------------------------------- #
                    # Case 2: previous number has strictly smaller length   #
                    #                                                       #
                    # Those are all numbers starting at indices:            #
                    # prevStart+1 ... i-1                                   #
                    #                                                       #
                    # Using prefix sums:                                    #
                    # pref[i-1][i-1] - pref[prevStart][i-1]                 #
                    # ----------------------------------------------------- #
                    count = (
                        (pref[i - 1][i - 1] - pref[prevStart][i - 1]) % self.MOD
                    )

                    # ------------------------------------------------ #
                    # Case 3: previous number has SAME length          #
                    #                                                  #
                    # Previous number = num[prevStart .. i-1]          #
                    # Current number  = num[i .. j]                    #
                    #                                                  # 
                    # Need to check:                                   #
                    # previous <= current                              #
                    #                                                  #
                    # Use LCP to compare in O(1)                       #
                    # ------------------------------------------------ #
                    commonLen = same[prevStart][i]

                    # If:
                    # 1) Entire length matches → numbers equal
                    # OR
                    # 2) First differing character makes previous smaller
                    if commonLen >= length or \
                       num[prevStart + commonLen] < num[i + commonLen]:

                        # Extract exactly dp[prevStart][i-1]
                        # from prefix sums.
                        #
                        # dp[prevStart][i-1] =
                        # pref[prevStart][i-1] -
                        # pref[prevStart-1][i-1]
                        #
                        if prevStart == 0:
                            cnt = pref[0][i - 1]
                        else:
                            cnt = (
                                (pref[prevStart][i - 1]
                                 - pref[prevStart - 1][i - 1]) % self.MOD
                            )

                        count = (count + cnt) % self.MOD

                # ---------------------------------------------------- #
                # Now update prefix sum:                               #
                #                                                      #
                # pref[i][j] = pref[i-1][j] + dp[i][j]                 #
                #                                                      #
                # where dp[i][j] = count                               #
                # ---------------------------------------------------- #
                pref[i][j] = (pref[i - 1][j] + count) % self.MOD

        # Final answer:
        # total ways to split entire string
        # = sum of dp[i][n-1] for all i
        # = pref[n-1][n-1]
        return pref[n - 1][n - 1]
