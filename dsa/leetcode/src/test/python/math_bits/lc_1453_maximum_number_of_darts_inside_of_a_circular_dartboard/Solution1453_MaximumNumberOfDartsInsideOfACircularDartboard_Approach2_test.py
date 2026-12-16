import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1453_maximum_number_of_darts_inside_of_a_circular_dartboard/python'))

import pytest

from Solution1453_MaximumNumberOfDartsInsideOfACircularDartboard_Approach2 import Solution1453_MaximumNumberOfDartsInsideOfACircularDartboard_Approach2


def test_example1():
    assert Solution1453_MaximumNumberOfDartsInsideOfACircularDartboard_Approach2().numPoints([[-2, 0], [2, 0], [0, 2], [0, -2]], 2) == 4


def test_example2():
    assert Solution1453_MaximumNumberOfDartsInsideOfACircularDartboard_Approach2().numPoints([[-3, 0], [3, 0], [2, 6], [5, 4], [0, 9], [7, 8]], 5) == 5
