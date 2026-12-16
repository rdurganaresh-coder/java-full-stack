# Problem: Determine the Winner of a Bowling Game
# Approach: Python Elegant & Short
# Source: https://leetcode.com/problems/determine-the-winner-of-a-bowling-game/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2660_DetermineTheWinnerOfABowlingGame_Approach2:
    def isWinner(self, player_a: list[int], player_b: list[int]) -> int:
        score_a = self.get_score(player_a)
        score_b = self.get_score(player_b)

        if score_a > score_b:
            return 1
        elif score_a < score_b:
            return 2
        else:
            return 0

    @staticmethod
    def get_score(player: list[int]) -> int:
        total_score = 0

        for i, score in enumerate(player):
            if i > 0 and player[i - 1] == 10:
                total_score += 2 * score
            elif i > 1 and player[i - 2] == 10:
                total_score += 2 * score
            else:
                total_score += score

        return total_score
