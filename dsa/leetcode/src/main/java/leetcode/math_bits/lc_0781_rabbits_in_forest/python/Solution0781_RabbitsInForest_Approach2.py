# Problem: Rabbits in Forest
# Approach: 100% 💡||🧠 Minimum Rabbits in the Forest – Explained with Python, Java, and JavaScript 🐇
# Source: https://leetcode.com/problems/rabbits-in-forest/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0781_RabbitsInForest_Approach2:
    def numRabbits(self, answers):
        answers.sort()
        res = 0
        count = 0

        for i in range(len(answers)):
            if answers[i] == 0:
                res += 1  
            elif i == 0 or answers[i] != answers[i - 1] or count == 0:
                res += answers[i] + 1  
                count = answers[i]
            else:
                count -= 1 
        return res
