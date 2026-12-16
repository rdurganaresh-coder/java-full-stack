# Problem: Masking Personal Information
# Approach: Simple Solution
# Source: https://leetcode.com/problems/masking-personal-information/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0831_MaskingPersonalInformation_Approach3:
    def maskPII(self, s: str) -> str:
        if '@' in s:
            name, domain = s.split('@')
            name = name.lower()
            domain = domain.lower()
            return name[0] + "*****" + name[-1] + "@" + domain
        else:
            digits = [c for c in s if c.isdigit()]
            local = digits[-10:]
            country_len = len(digits) - 10

            masked = "***-***-" + "".join(local[-4:])

            if country_len == 0:
                return masked
            else:
                return "+" + "*" * country_len + "-" + masked
