# Problem: Booking Concert Tickets in Groups
# Approach: Typed Python Solution with a standalone Segment Tree (and problem statement clarifications)
# Source: https://leetcode.com/problems/booking-concert-tickets-in-groups/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from typing import NamedTuple, Optional, TypeAlias

STMaxVal: TypeAlias = int
STSum: TypeAlias = int
STPosition: TypeAlias = int


class STValue(NamedTuple):
    max: STMaxVal
    sum: STSum


class STInterval(NamedTuple):
    l: int
    r: int

    @property
    def is_leaf(self) -> bool:
        return self.l == self.r

    @property
    def m(self) -> int:
        return (self.l + self.r) // 2

    @property
    def lm(self) -> "STInterval":
        return STInterval(self.l, self.m)

    @property
    def mr(self) -> "STInterval":
        return STInterval(self.m + 1, self.r)


STMap: TypeAlias = dict[STInterval, STValue]


class SegTree:
    n: int
    m: int
    root: STInterval
    tree: STMap
    parent: dict[STInterval, STInterval]

    def __init__(self, n: int, m: int):
        self.n = n
        self.m = m

        self.root = STInterval(0, n - 1)
        self.tree = {}
        self.parent = {}

        def build(interval: STInterval) -> STValue:
            if interval.is_leaf:
                value = STValue(
                    max=self.m,
                    sum=self.m,
                )
                self.tree[interval] = value
                return value

            self.parent[interval.lm] = interval
            self.parent[interval.mr] = interval

            lm = build(interval.lm)
            mr = build(interval.mr)

            value = STValue(
                max=max(lm.max, mr.max),
                sum=lm.sum + mr.sum,
            )
            self.tree[interval] = value
            return value

        build(self.root)

    def find_smallest(
        self,
        needle: int,
        max_row: int,
        interval: Optional[STInterval] = None,
    ) -> Optional[tuple[STPosition, STMaxVal]]:
        if interval is None:
            interval = self.root

        if interval.l > max_row:
            return None

        value = self.tree[interval]

        if value.max < needle:
            return None

        if interval.is_leaf:
            return interval.l, value.max

        found = self.find_smallest(
            needle,
            max_row,
            interval.lm,
        )

        if found is not None:
            return found

        return self.find_smallest(
            needle,
            max_row,
            interval.mr,
        )

    def update(
        self,
        interval: STInterval,
        new_value: int,
    ) -> None:
        assert interval.is_leaf

        self.tree[interval] = STValue(
            max=new_value,
            sum=new_value,
        )

        curr = interval

        while curr != self.root:
            curr = self.parent[curr]

            lm = self.tree[curr.lm]
            mr = self.tree[curr.mr]

            self.tree[curr] = STValue(
                max=max(lm.max, mr.max),
                sum=lm.sum + mr.sum,
            )

    def sum_prefix(
        self,
        max_row: int,
        interval: Optional[STInterval] = None,
    ) -> int:
        if interval is None:
            interval = self.root

        if interval.l > max_row:
            return 0

        if interval.r <= max_row:
            return self.tree[interval].sum

        return (
            self.sum_prefix(max_row, interval.lm)
            + self.sum_prefix(max_row, interval.mr)
        )


class BookMyShow:
    def __init__(self, n: int, m: int):
        self.n = n
        self.m = m
        self.st = SegTree(n, m)
        self.known_full_prefix_right = -1

    def gather(self, k: int, maxRow: int) -> list[int]:
        found = self.st.find_smallest(k, maxRow)

        if found is None:
            return []

        row, free = found
        start_seat = self.m - free

        self.st.update(
            STInterval(row, row),
            free - k,
        )

        return [row, start_seat]

    def scatter(self, k: int, maxRow: int) -> bool:
        if self.st.sum_prefix(maxRow) < k:
            return False

        while k > 0:
            row = self.known_full_prefix_right + 1
            interval = STInterval(row, row)
            free = self.st.tree[interval].sum

            # gather may have filled this row before scatter reached it
            if free == 0:
                self.known_full_prefix_right += 1
                continue

            take = min(k, free)

            self.st.update(
                interval,
                free - take,
            )

            k -= take

        return True
