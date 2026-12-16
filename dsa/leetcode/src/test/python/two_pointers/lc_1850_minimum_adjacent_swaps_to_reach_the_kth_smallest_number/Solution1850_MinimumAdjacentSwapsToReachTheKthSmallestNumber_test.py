import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_1850_minimum_adjacent_swaps_to_reach_the_kth_smallest_number/python'))

import pytest

from Solution1850_MinimumAdjacentSwapsToReachTheKthSmallestNumber import Solution1850_MinimumAdjacentSwapsToReachTheKthSmallestNumber


def test_example1():
    assert Solution1850_MinimumAdjacentSwapsToReachTheKthSmallestNumber().getMinSwaps('5489355142', 4) == 2


def test_example2():
    assert Solution1850_MinimumAdjacentSwapsToReachTheKthSmallestNumber().getMinSwaps('11112', 4) == 4


def test_example3():
    assert Solution1850_MinimumAdjacentSwapsToReachTheKthSmallestNumber().getMinSwaps('00123', 1) == 1
