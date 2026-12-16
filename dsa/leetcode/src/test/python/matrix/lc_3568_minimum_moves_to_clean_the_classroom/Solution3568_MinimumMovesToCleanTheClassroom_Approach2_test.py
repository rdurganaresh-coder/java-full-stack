import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_3568_minimum_moves_to_clean_the_classroom/python'))

import pytest

from Solution3568_MinimumMovesToCleanTheClassroom_Approach2 import Solution3568_MinimumMovesToCleanTheClassroom_Approach2


def test_example1():
    assert Solution3568_MinimumMovesToCleanTheClassroom_Approach2().minMoves(['S.', 'XL'], 2) == 2


def test_example2():
    assert Solution3568_MinimumMovesToCleanTheClassroom_Approach2().minMoves(['LS', 'RL'], 4) == 3


def test_example3():
    assert Solution3568_MinimumMovesToCleanTheClassroom_Approach2().minMoves(['L.S', 'RXL'], 3) == -1
