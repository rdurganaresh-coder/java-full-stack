import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_1040_moving_stones_until_consecutive_ii/python'))

import pytest

from Solution1040_MovingStonesUntilConsecutiveIi_Approach2 import Solution1040_MovingStonesUntilConsecutiveIi_Approach2


def test_example1():
    assert Solution1040_MovingStonesUntilConsecutiveIi_Approach2().numMovesStonesII([7, 4, 9]) == [1, 2]


def test_example2():
    assert Solution1040_MovingStonesUntilConsecutiveIi_Approach2().numMovesStonesII([6, 5, 4, 3, 10]) == [2, 3]
