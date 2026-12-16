# Problem: Taking Maximum Energy From the Mystic Dungeon
# Approach: Taking Maximum Energy From Mystic Dungeon | Beat 100% | Java | C++ | C | C# | Python3 | Go | JS | TS
# Source: https://leetcode.com/problems/taking-maximum-energy-from-the-mystic-dungeon/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3147_TakingMaximumEnergyFromTheMysticDungeon_Approach2:
    def maximumEnergy(self, energy: List[int], k: int) -> int:
        n = len(energy)
        dp = [0] * n
        result = float('-inf')
        for i in range(n - 1, -1, -1):
            dp[i] = energy[i] + (dp[i + k] if i + k < n else 0)
            result = max(result, dp[i])
        return result
