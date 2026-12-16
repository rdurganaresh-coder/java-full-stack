# Problem: Goat Latin
# Approach: Beats 100%
# Source: https://leetcode.com/problems/goat-latin/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0824_GoatLatin_Approach2(object):
    def toGoatLatin(self, sentence):
        """
        :type sentence: str
        :rtype: str
        """
        a='a'
        words=sentence.split()
        for i in range(len(words)):
            if words[i][0] in "aeiouAEIOU":
                words[i]+="ma"
            else:
                words[i]=words[i][1:]+words[i][0]+"ma"
            words[i]+=a
            a+='a'
        return ' '.join(words)
