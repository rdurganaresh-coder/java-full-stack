# Problem: Number of Visible People in a Queue
# Approach: 🔥🚀 Beats 100% | Easy to Understand 👍
# Source: https://leetcode.com/problems/number-of-visible-people-in-a-queue/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


# Python
class Solution1944_NumberOfVisiblePeopleInAQueue:
    def canSeePersonsCount(self, heights: List[int]) -> List[int]:
        ans = []
        st = []

        for i in range(len(heights) - 1, -1, -1):
            if not st:
                st.append(heights[i])
                ans.append(0)
            else:
                count = 0

                while st and st[-1] <= heights[i]:
                    st.pop()
                    count += 1

                if st:
                    count += 1

                st.append(heights[i])
                ans.append(count)

        return ans[::-1]
