# Problem: Video Stitching
# Approach: Python 3   ||   11 lines,  w/ explanation   ||   T/S: 99% / 69%
# Source: https://leetcode.com/problems/video-stitching/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1024_VideoStitching_Approach1:
    def videoStitching(self, clips: List[List[int]], time: int) -> int:

        clips = deque(sorted(clips, key = lambda x: (x[0],-x[1])))

        t, cSet, ans = 0, set(), 0

        while clips:
            while clips and clips[0][1] <= t: clips.popleft()
            while clips and clips[0][0] <= t: cSet.add(clips.popleft()[1])

            if clips and not cSet: return -1
            t = max(cSet, default = t)
            ans+= 1
            if t >= time: return ans 
            cSet.clear()

        return -1
