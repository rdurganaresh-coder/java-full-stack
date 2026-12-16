# Problem: Design an ATM Machine
# Approach: Easy Python Solution
# Source: https://leetcode.com/problems/design-an-atm-machine/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class ATM:

    def __init__(self):
        self.notes = [0 for _ in range(5)]

    def deposit(self, banknotesCount: List[int]) -> None:
        for i in range(5):
            self.notes[i] += banknotesCount[i]

    def withdraw(self, amount: int) -> List[int]:
        rq = [0 for _ in range(5)]
        if amount >= 500:
            nr = amount // 500
            rq[4] = min(nr, self.notes[4])
            amount -= rq[4]*500
        if amount >= 200:
            nr = amount // 200
            rq[3] = min(nr, self.notes[3])
            amount -= rq[3]*200
        if amount >= 100:
            nr = amount // 100
            rq[2] = min(nr, self.notes[2])
            amount -= rq[2]*100
        if amount >= 50:
            nr = amount // 50
            rq[1] = min(nr, self.notes[1])
            amount -= rq[1]*50
        if amount >= 20:
            nr = amount // 20
            rq[0] = min(nr, self.notes[0])
            amount -= rq[0]*20
        if amount > 0:
            return [-1]
        for i in range(5):
            self.notes[i] -= rq[i]
        return rq


# Your ATM object will be instantiated and called as such:
# obj = ATM()
# obj.deposit(banknotesCount)
# param_2 = obj.withdraw(amount)
