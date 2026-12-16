# Problem: Design Parking System
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/design-parking-system/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class ParkingSystem:

    def __init__(self, big: int, medium: int, small: int):

        # Number of empty slots for each type of car
        self.empty = [big, medium, small]

    def addCar(self, carType: int) -> bool:

        # If space is available, allocate and return True
        if self.empty[carType - 1] > 0:
            self.empty[carType - 1] -= 1
            return True

        # Else, return False
        return False
