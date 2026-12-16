# Problem: Generate Tag for Video Caption
# Approach: Beats 100% || Very Easy Solution || Beginner Friendly
# Source: https://leetcode.com/problems/generate-tag-for-video-caption/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3582_GenerateTagForVideoCaption_Approach2:
    def generateTag(self, caption: str) -> str:
        if (caption.strip() == ""):
            return "#"

        res = ""
        arr = caption.split()

        first_word = arr[0].lower() # converting complete first word as lower

        # Modifying First Word
        res = "#" + first_word

        #Modifying rest words
        for i in range(1,len(arr)):
            res += arr[i][0].upper() + arr[i][1:].lower()
        return res[:100]
