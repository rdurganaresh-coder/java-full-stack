# Problem: Reaching Points
# Approach: [Python] Easy to understand recursion solution
# Source: https://leetcode.com/problems/reaching-points/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0780_ReachingPoints:
    def reachingPoints(self, sx: int, sy: int, tx: int, ty: int) -> bool:
        # Base case: we've reached the target coordinates
        if sx == tx and sy == ty:
            return True

        # Early termination conditions:
        # 1. If tx == ty, we can't make progress (both coordinates equal)
        # 2. If we've overshot the target (sx > tx or sy > ty), impossible to reach
        elif tx == ty or sx > tx or sy > ty:
            return False

        # Work backwards from (tx, ty) to (sx, sy)
        # We determine which coordinate was larger in the previous step
        elif tx > ty:
            # tx was created by: previous_tx + k * ty = tx
            # So: previous_tx = tx - k * ty
            # We want the largest k such that previous_tx >= sx
            # This gives us: tx - k * ty >= sx, so k <= (tx - sx) / ty
            # We use max(1, ...) to ensure we make at least one step of progress
            subtract = max(1, (tx - sx) // ty)
            return self.reachingPoints(sx, sy, tx - subtract * ty, ty)
        else:
            # ty > tx case (symmetric to above)
            # ty was created by: previous_ty + k * tx = ty
            # So: previous_ty = ty - k * tx
            # We want the largest k such that previous_ty >= sy
            subtract = max(1, (ty - sy) // tx)
            return self.reachingPoints(sx, sy, tx, ty - subtract * tx)
