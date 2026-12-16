import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1866_number_of_ways_to_rearrange_sticks_with_k_sticks_visible/python'))

import pytest

from Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach1 import Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach1


def test_example1():
    assert Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach1().rearrangeSticks(3, 2) == 3


def test_example2():
    assert Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach1().rearrangeSticks(5, 5) == 1


def test_example3():
    assert Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach1().rearrangeSticks(20, 11) == 647427950
