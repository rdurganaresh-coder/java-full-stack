# Problem: Find Palindrome With Fixed Length
# Approach: [Python3] Math solution with explanation
# Source: https://leetcode.com/problems/find-palindrome-with-fixed-length/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2217_FindPalindromeWithFixedLength_Approach1:
    def kthPalindrome(self, queries: List[int], intLength: int) -> List[int]:
        ans = []
        limit = [10, 19]

        for i in range(3, intLength + 1):
            limit.append(limit[-1] + 9 * (10 ** int((i - 1) / 2)))

        def helper(num):
            left = str(num)

            if intLength % 2 == 0:
                right = str(num)[::-1]
            else:
                right = str(num)[:-1][::-1]

            return int(left + right)

        if intLength % 2 == 0:
            digits = intLength // 2 - 1
        else:
            digits = intLength // 2

        for i in queries:
            if i <= limit[intLength - 1]:
                half = 10 ** digits + i - 1
                tmp = helper(half)

                if len(str(tmp)) <= intLength:
                    ans.append(tmp)
                else:
                    ans.append(-1)
            else:
                ans.append(-1)

        return ans
