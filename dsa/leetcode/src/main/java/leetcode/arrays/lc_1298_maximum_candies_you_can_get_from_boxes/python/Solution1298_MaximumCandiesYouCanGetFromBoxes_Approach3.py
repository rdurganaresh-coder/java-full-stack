# Problem: Maximum Candies You Can Get from Boxes
# Approach: 🔙Using Deque lets solve this One || Easy Beginner Explanation || Beats100%
# Source: https://leetcode.com/problems/maximum-candies-you-can-get-from-boxes/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import deque
class Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach3:
    def maxCandies(self, stat, choco, keys, containedBoxes, curBoxes):
        dq = deque()

        for box_ind in curBoxes:
            for key in keys[box_ind]:
                stat[key] = 1

            if stat[box_ind] == 0:
                dq.append(box_ind)
            else:
                dq.appendleft(box_ind)

        ans = 0

        while dq:
            ind = dq.popleft()

            if stat[ind] == 0:
                break
            elif stat[ind] == 1:
                ans += choco[ind]
                for key in keys[ind]:
                    stat[key] = 1

            for new_box_ind in containedBoxes[ind]:
                if stat[new_box_ind] == 0:
                    dq.append(new_box_ind)
                else:
                    dq.appendleft(new_box_ind)

        return ans
