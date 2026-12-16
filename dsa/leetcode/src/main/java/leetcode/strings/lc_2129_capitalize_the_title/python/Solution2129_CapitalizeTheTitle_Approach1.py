# Problem: Capitalize the Title
# Approach: 2129. Capitalize the Title, Time complexity: O(N), Space complexity: O(N)
# Source: https://leetcode.com/problems/capitalize-the-title/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2129_CapitalizeTheTitle_Approach1:
    def capitalizeTitle(self, title):
        words = title.split(' ')

        ret_val_list = []
        for i, word in enumerate(words):
            if (len(word) <= 2):
                ret_val_list.append(word.lower())
            else:
                ret_val_list.append(word[0].upper() + word[1:].lower())

        return ' '.join(ret_val_list)
