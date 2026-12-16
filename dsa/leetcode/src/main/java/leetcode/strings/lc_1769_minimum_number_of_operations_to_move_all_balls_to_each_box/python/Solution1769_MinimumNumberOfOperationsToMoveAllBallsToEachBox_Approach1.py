# Problem: Minimum Number of Operations to Move All Balls to Each Box
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/minimum-number-of-operations-to-move-all-balls-to-each-box/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1769_MinimumNumberOfOperationsToMoveAllBallsToEachBox_Approach1:
    def minOperations(self, boxes: str) -> List[int]:
        answer = [0] * len(boxes)
        for current_box in range(len(boxes)):
            # If the current box contains a ball, calculate the number of moves for every box.
            if boxes[current_box] == "1":
                for new_position in range(len(boxes)):
                    answer[new_position] += abs(new_position - current_box)
        return answer
