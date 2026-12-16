# Problem: Generate Tag for Video Caption
# Approach: ✅ C++ | Beats 100% | Clean & Simple | CamelCase Tag Generator
# Source: https://leetcode.com/problems/generate-tag-for-video-caption/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3582_GenerateTagForVideoCaption_Approach1:
    def generateTag(self, s: str) -> str:
        result = "#"
        words = s.split()
        first_word = True

        for word in words:
            filtered = ''.join(c.lower() for c in word if c.isalpha())
            if not filtered:
                continue
            if first_word:
                result += filtered
                first_word = False
            else:
                result += filtered.capitalize()

        return result[:100]
