# Problem: Copy List with Random Pointer
# Approach: 【Video】Solution with HashMap - Python, JavaScript, Java, C++
# Source: https://leetcode.com/problems/copy-list-with-random-pointer/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0138_CopyListWithRandomPointer_Approach1:
    def copyRandomList(self, head: 'Optional[Node]') -> 'Optional[Node]':    
        hash = {None:None}
        cur = head

        while cur:
            hash[cur] = Node(cur.val)
            cur = cur.next

        cur = head

        while cur:
            copy = hash[cur]
            copy.next = hash[cur.next]
            copy.random = hash[cur.random]
            cur = cur.next

        return hash[head]
