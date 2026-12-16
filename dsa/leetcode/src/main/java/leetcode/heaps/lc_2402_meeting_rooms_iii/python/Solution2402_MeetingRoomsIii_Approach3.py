# Problem: Meeting Rooms III
# Approach: ✅ BEATS 💯 ✅  LOGICAL EXPLANATION 
# Source: https://leetcode.com/problems/meeting-rooms-iii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2402_MeetingRoomsIii_Approach3(object):
    def mostBooked(self, n, meetings):
        meetings.sort()

        count = [0] * n
        timer = [0] * n

        itr = 0

        while itr < len(meetings):
            start, end = meetings[itr]
            dur = end - start

            room = -1
            earliest = float('inf')
            earliestRoom = -1

            for i in range(n):
                if timer[i] < earliest:
                    earliest = timer[i]
                    earliestRoom = i
                if timer[i] <= start:
                    room = i
                    break

            if room != -1:
                timer[room] = end
                count[room] += 1
            else:
                timer[earliestRoom] += dur
                count[earliestRoom] += 1

            itr += 1

        maxv = 0
        idx = 0
        for i in range(n):
            if count[i] > maxv:
                maxv = count[i]
                idx = i

        return idx
