import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1824_minimum_sideway_jumps/python'))

import pytest

from Solution1824_MinimumSidewayJumps_Approach2 import Solution1824_MinimumSidewayJumps_Approach2


def test_example1():
    assert Solution1824_MinimumSidewayJumps_Approach2().minSideJumps([0, 1, 2, 3, 0]) == 2


def test_example2():
    assert Solution1824_MinimumSidewayJumps_Approach2().minSideJumps([0, 1, 1, 3, 3, 0]) == 0


def test_example3():
    assert Solution1824_MinimumSidewayJumps_Approach2().minSideJumps([0, 2, 1, 0, 3, 0]) == 2
