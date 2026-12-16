import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_1703_minimum_adjacent_swaps_for_k_consecutive_ones/python'))

import pytest

from Solution1703_MinimumAdjacentSwapsForKConsecutiveOnes_Approach1 import Solution1703_MinimumAdjacentSwapsForKConsecutiveOnes_Approach1


def test_example1():
    assert Solution1703_MinimumAdjacentSwapsForKConsecutiveOnes_Approach1().minMoves([1, 0, 0, 1, 0, 1], 2) == 1


def test_example2():
    assert Solution1703_MinimumAdjacentSwapsForKConsecutiveOnes_Approach1().minMoves([1, 0, 0, 0, 0, 0, 1, 1], 3) == 5


def test_example3():
    assert Solution1703_MinimumAdjacentSwapsForKConsecutiveOnes_Approach1().minMoves([1, 1, 0, 1], 2) == 0
