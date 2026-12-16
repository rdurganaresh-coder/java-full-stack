# Problem: Sum of Total Strength of Wizards
# Approach: 🚀 [C++/Python] Optimal O(N) Monotonic Stack + Prefix² | Contribution per Minimum |
# Source: https://leetcode.com/problems/sum-of-total-strength-of-wizards/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2281_SumOfTotalStrengthOfWizards:
    def totalStrength(self, strength):
        MOD = 10**9+7; n = len(strength)
        P = [0]*(n+1); PP = [0]*(n+2)
        for i in range(n): P[i+1] = (P[i]+strength[i])%MOD
        for i in range(n+1): PP[i+1] = (PP[i]+P[i])%MOD
        left, right = [-1]*n, [n]*n; st = []
        for i in range(n):
            while st and strength[st[-1]]>=strength[i]: st.pop()
            if st: left[i]=st[-1]; st.append(i)
        st = []
        for i in range(n-1,-1,-1):
            while st and strength[st[-1]]>strength[i]: st.pop()
            if st: right[i]=st[-1]; st.append(i)
        ans = 0
        for i in range(n):
            L,R = left[i],right[i]; lc,rc = i-L,R-i
            a = lc*(PP[R+1]-PP[i+1])%MOD
            b = rc*(PP[i+1]-PP[L+1])%MOD
            ans = (ans+strength[i]*(a-b))%MOD
        return ans%MOD
