import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_0994_rotting_oranges/python'))

import pytest

from Solution0994_RottingOranges_Approach1 import Solution0994_RottingOranges_Approach1


def test_example1():
    assert Solution0994_RottingOranges_Approach1().orangesRotting([[2, 1, 1], [1, 1, 0], [0, 1, 1]]) == 4


def test_example2():
    assert Solution0994_RottingOranges_Approach1().orangesRotting([[2, 1, 1], [0, 1, 1], [1, 0, 1]]) == -1


def test_example3():
    assert Solution0994_RottingOranges_Approach1().orangesRotting([[0, 2]]) == 0
