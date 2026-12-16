# Problem: Maximum Deletions on a String
# Approach: Runtime beats 97% [EXPLAINED]
# Source: https://leetcode.com/problems/maximum-deletions-on-a-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2430_MaximumDeletionsOnAString_Approach1:
    def deleteString(self, s: str) -> int:
        dp = [(1, 0)]  # Start with the first valid operation
        for i in range(1, len(s)):  # Iterate through the string
            if s[i] != s[0]: continue  # Skip if the current char doesn't match the first char
            for x, j in reversed(dp):  # Check previous valid operations
                k = 2 * i - j  # Check the length for possible match
                if k <= len(s) and s[j:i] == s[i:k]:  # Valid match
                    dp.append((x + 1, i))  # Store the new operation
                    break
        return dp[-1][0]  # Return the max number of operations
