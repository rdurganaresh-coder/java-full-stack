# Problem: Generate Tag for Video Caption
# Approach: Python3 || 3 lines,  title() and lower() || T/S: 99% / 97%
# Source: https://leetcode.com/problems/generate-tag-for-video-caption/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3582_GenerateTagForVideoCaption_Approach3:
    def generateTag(self, caption: str) -> str:

        s = caption.title().split()
        if not s: return '#'

        return ''.join('#' + s[0].lower() + ''.join(s[1:]))[:100]
