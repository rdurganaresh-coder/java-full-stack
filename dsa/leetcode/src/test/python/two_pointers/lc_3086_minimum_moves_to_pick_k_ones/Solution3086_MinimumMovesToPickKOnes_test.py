import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_3086_minimum_moves_to_pick_k_ones/python'))

import pytest

from Solution3086_MinimumMovesToPickKOnes import Solution3086_MinimumMovesToPickKOnes


def test_example1():
    assert Solution3086_MinimumMovesToPickKOnes().minimumMoves([1, 1, 0, 0, 0, 1, 1, 0, 0, 1], 3, 1) == 3


def test_example2():
    assert Solution3086_MinimumMovesToPickKOnes().minimumMoves([0, 0, 0, 0], 2, 3) == 4
