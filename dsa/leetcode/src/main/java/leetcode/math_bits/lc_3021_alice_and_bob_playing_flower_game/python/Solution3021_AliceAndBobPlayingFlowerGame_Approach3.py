# Problem: Alice and Bob Playing Flower Game
# Approach: ✔️ Easy Solution & ENG + HING Explained ✔️ | 🔥PARITY 🔥 | 🌟 0 MS & O(1) 🌟 | 🔥 4 LINER 🔥
# Source: https://leetcode.com/problems/alice-and-bob-playing-flower-game/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3021_AliceAndBobPlayingFlowerGame_Approach3:
    def flowerGame(self, n: int, m: int) -> int:
        # Step 1: Count odds and evens in range [1, n]
        oddX = (n + 1) // 2
        evenX = n // 2

        # Step 2: Count odds and evens in range [1, m]
        oddY = (m + 1) // 2
        evenY = m // 2

        # Step 3: Alice wins when x+y is odd
        # Case 1: x odd & y even
        # Case 2: x even & y odd

        # Step 4: Count total winning pairs
        return oddX * evenY + evenX * oddY
