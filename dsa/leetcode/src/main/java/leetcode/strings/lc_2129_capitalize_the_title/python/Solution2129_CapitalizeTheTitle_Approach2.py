# Problem: Capitalize the Title
# Approach: Simple & Clean ✨ | Beats 💯% | Easy to Understand 📚 | Beginner-Friendly 👶 | Efficient ⚡
# Source: https://leetcode.com/problems/capitalize-the-title/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2129_CapitalizeTheTitle_Approach2:
    def capitalizeTitle(self, title: str) -> str:
        words = title.split()
        for i in range(len(words)):
            word_len = len(words[i])

            if word_len <= 2:
                words[i] = words[i].lower()
            else:
                words[i] = words[i].capitalize()

        return " ".join(words)
