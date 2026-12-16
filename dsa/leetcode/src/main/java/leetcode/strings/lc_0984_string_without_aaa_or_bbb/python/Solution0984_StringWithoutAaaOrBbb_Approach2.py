# Problem: String Without AAA or BBB
# Approach: String Without AAA or BBB-Easy Python solution beats 96%
# Source: https://leetcode.com/problems/string-without-aaa-or-bbb/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0984_StringWithoutAaaOrBbb_Approach2(object):
    def strWithout3a3b(self, a, b):
        """
        :type a: int
        :type b: int
        :rtype: str
        """
        s=''
        while a>0 and b>0:
            if a==b:
                s=s+'a'*1+'b'*1
                a=a-1
                b=b-1
            elif a>b:
                s=s+'a'*2+'b'*1
                a=a-2
                b=b-1
            else:
                s=s+'b'*2+'a'*1
                a=a-1
                b=b-2
        if a>0:
            s=s+'a'*a
        elif b>0:
            s=s+'b'*b

        return s
