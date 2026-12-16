# Problem: Defanging an IP Address
# Approach: 😼 6 Major Languages + A little secret
# Source: https://leetcode.com/problems/defanging-an-ip-address/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1108_DefangingAnIpAddress_Approach1:
    def defangIPaddr(self, address):
        return address.replace(".", "[.]")
