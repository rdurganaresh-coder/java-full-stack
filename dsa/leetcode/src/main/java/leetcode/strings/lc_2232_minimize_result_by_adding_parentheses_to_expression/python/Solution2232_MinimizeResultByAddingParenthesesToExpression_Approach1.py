# Problem: Minimize Result by Adding Parentheses to Expression
# Approach: Two for loop, truly O(N^2), not using eval or expression
# Source: https://leetcode.com/problems/minimize-result-by-adding-parentheses-to-expression/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2232_MinimizeResultByAddingParenthesesToExpression_Approach1:
    def minimizeResult(self, expression: str) -> str:
        left, right = expression.split("+")
        left_in = 0
        left_out = int(left)
        min_num = int(left) + int(right)
        res = (len(left), len(right))
        left_10 = 10**(-1) # (10**(left_in_size-1))
        for left_in_size in range(1, len(left)+1):
            left_10 *= 10
            left_in += int(left[-left_in_size])*left_10
            left_out = max(left_out // 10, 1)
            right_in = 0
            right_out = int(right)
            right_10 = (10**(len(right))) # (10**(len(right)-right_in_size))
            for right_in_size in range(1, len(right)+1):
                right_10 /= 10
                right_in = right_in*10 + int(right[right_in_size-1])
                right_out = max(right_out % right_10, 1)
                this_num = left_out * (left_in + right_in) * right_out
                if this_num < min_num:
                    res = (left_in_size, right_in_size)
                    min_num = this_num
        return left[:(len(left)-res[0])] + "(" + left[len(left)-res[0]:] + "+" + right[:res[1]] + ")" + right[res[1]:]
