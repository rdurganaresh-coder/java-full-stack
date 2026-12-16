# Problem: Convert Binary Number in a Linked List to Integer
# Approach: Your Normal Intuitive Code || Binary Basics + Diagram Dry Run, Beats 100%
# Source: https://leetcode.com/problems/convert-binary-number-in-a-linked-list-to-integer/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1290_ConvertBinaryNumberInALinkedListToInteger_Approach2:
    def getDecimalValue(self, head: ListNode) -> int:
        num = 0
        length = 0

        tmp = head
        while tmp:
            length += 1
            tmp = tmp.next

        tmp = head
        while tmp:
            length -= 1
            if tmp.val == 1:
                num += (1 << length)
            tmp = tmp.next

        return num
