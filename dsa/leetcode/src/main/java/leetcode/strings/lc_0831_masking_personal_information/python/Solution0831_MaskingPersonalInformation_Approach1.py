# Problem: Masking Personal Information
# Approach: ✅🔥BEATS 100%🔥 ||CONCISE CODE ✅
# Source: https://leetcode.com/problems/masking-personal-information/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0831_MaskingPersonalInformation_Approach1:
    def maskPII(self, s: str) -> str:
        if "@" in s:
            name,domain=s.split("@")
            name=name.lower()
            domain=domain.lower()
            name=name[0]+"*****"+name[-1]
            return name+"@"+domain  
        else:
            gg=""
            for x in s:
                if x.isdigit():
                    gg+=x
            l=len(gg)
            if l>10:
                return "+"+"*"*(l-10)+"-***-***-"+gg[-4:]
            return "***-***-"+gg[-4:]
