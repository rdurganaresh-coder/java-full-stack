import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1033_moving_stones_until_consecutive/python'))

import pytest

from Solution1033_MovingStonesUntilConsecutive_Approach2 import Solution1033_MovingStonesUntilConsecutive_Approach2


def test_example1():
    assert Solution1033_MovingStonesUntilConsecutive_Approach2().numMovesStones(1, 2, 5) == [1, 2]


def test_example2():
    assert Solution1033_MovingStonesUntilConsecutive_Approach2().numMovesStones(4, 3, 2) == [0, 0]


def test_example3():
    assert Solution1033_MovingStonesUntilConsecutive_Approach2().numMovesStones(3, 5, 1) == [1, 2]
