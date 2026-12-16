# Problem: Validate IP Address
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/validate-ip-address/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from ipaddress import ip_address, IPv6Address


class Solution0468_ValidateIpAddress_Approach1:
    def validIPAddress(self, IP: str) -> str:
        try:
            return "IPv6" if type(ip_address(IP)) is IPv6Address else "IPv4"
        except ValueError:
            return "Neither"
