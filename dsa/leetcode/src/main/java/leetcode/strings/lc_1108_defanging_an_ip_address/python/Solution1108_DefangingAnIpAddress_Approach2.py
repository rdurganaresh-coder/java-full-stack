# Problem: Defanging an IP Address
# Approach: Beats 87% 💯 | Clean & Simple ✨ | Easy Explanation 🧠 | Efficient ⚡
# Source: https://leetcode.com/problems/defanging-an-ip-address/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1108_DefangingAnIpAddress_Approach2(object):
    def defangIPaddr(self, address):
        s = ""
        for i in address:
            if i == ".":
                s += "[.]"
            else:
                s += i
        return s
