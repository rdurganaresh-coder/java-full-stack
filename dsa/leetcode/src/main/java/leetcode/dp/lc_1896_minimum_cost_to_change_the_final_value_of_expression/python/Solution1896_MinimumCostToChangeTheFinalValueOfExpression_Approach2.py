# Problem: Minimum Cost to Change the Final Value of Expression
# Approach: 1896. Minimum Cost to Change the Final Value of Expression
# Source: https://leetcode.com/problems/minimum-cost-to-change-the-final-value-of-expression/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1896_MinimumCostToChangeTheFinalValueOfExpression_Approach2:
    def minOperationsToFlip(self, expression: str):
        def create_parentheses_map(expression):
            stack, map_pairs = [], {}
            for idx, char in enumerate(expression):
                if char == "(":
                    stack.append(idx)
                elif char == ")":
                    open_idx = stack.pop()
                    map_pairs[idx] = open_idx
            return map_pairs

        def evaluate_expression(start, end):
            if start == end:
                return int(expression[start]), 1

            matching_start = map_pairs.get(end, end)
            if matching_start == start:
                return evaluate_expression(start + 1, end - 1)

            left_value, left_operations = evaluate_expression(start, matching_start - 2)
            right_value, right_operations = evaluate_expression(matching_start, end)
            operator = expression[matching_start - 1]

            operations_count = 1 if left_value + right_value == 1 else min(left_operations, right_operations) + (left_value ^ (operator == "&"))
            operation_result = {"|": lambda a, b: a | b, "&": lambda a, b: a & b}[operator](left_value, right_value)

            return operation_result, operations_count

        map_pairs = create_parentheses_map(expression)
        return evaluate_expression(0, len(expression) - 1)[1]
