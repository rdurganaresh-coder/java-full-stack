# Problem: Minimize Result by Adding Parentheses to Expression
# Approach: Intuitive python solution
# Source: https://leetcode.com/problems/minimize-result-by-adding-parentheses-to-expression/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2232_MinimizeResultByAddingParenthesesToExpression_Approach3:
    def minimizeResult(self, expression: str) -> str:
        operand = "+"
        split_expression = expression.split(operand)
        left_term, right_term = split_expression[0], split_expression[1]

        min_result = float('inf')
        min_expression = ''


        for i in range(len(right_term), 0, -1):
            right_r =  right_term[i:]
            left_r = right_term[0:i]

            for j in range(len(left_term)):
                left_l = left_term[:j]
                right_l =  left_term[j:]


                curr_res = int(left_l or "1") * (int(right_l or "1") + int(left_r or "1")) * int(right_r or "1")

                if curr_res < min_result:
                    min_result = curr_res
                    min_expression = f"{left_l}({right_l}+{left_r}){right_r}"




        return min_expression




        return min_expression
