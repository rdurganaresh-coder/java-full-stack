# Problem: Maximum Total Damage With Spell Casting
# Approach: ⚔️ MAX DAMAGE STRATEGY || SMART DP SOLUTION || 🎯 SUPER SIMPLE || 📝 EASY & CLEAN
# Source: https://leetcode.com/problems/maximum-total-damage-with-spell-casting/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3186_MaximumTotalDamageWithSpellCasting_Approach3:
    def maximumTotalDamage(self, power):
        if not power:
            return 0

        power.sort()
        vals, earn = [], []

        i = 0
        while i < len(power):
            v = power[i]
            total = 0
            while i < len(power) and power[i] == v:
                total += v
                i += 1
            vals.append(v)
            earn.append(total)

        n = len(vals)
        dp = [0] * (n + 1)

        for i in range(n - 1, -1, -1):
            next_idx = bisect_left(vals, vals[i] + 3)
            take = earn[i] + dp[next_idx]
            skip = dp[i + 1]
            dp[i] = max(take, skip)

        return dp[0]
