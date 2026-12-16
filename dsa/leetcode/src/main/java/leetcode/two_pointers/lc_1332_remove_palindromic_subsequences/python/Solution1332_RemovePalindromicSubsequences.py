# Problem: Remove Palindromic Subsequences
# Approach: ✅ Clean & Simple | One-Liner 💡 | Beats 100% 🚀 | Easy Explanation 📘 | Beginner-Friendly 👶
# Source: https://leetcode.com/problems/remove-palindromic-subsequences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1332_RemovePalindromicSubsequences:
    def removePalindromeSub(self, s: str) -> int:
        if s == s[::-1]:
            return 1
        else:
            return 2
