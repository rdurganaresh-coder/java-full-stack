import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0850_rectangle_area_ii/python'))

import pytest

from Solution0850_RectangleAreaIi_Approach1 import Solution0850_RectangleAreaIi_Approach1


def test_example1():
    assert Solution0850_RectangleAreaIi_Approach1().rectangleArea([[0, 0, 2, 2], [1, 0, 2, 3], [1, 0, 3, 1]]) == 6


def test_example2():
    assert Solution0850_RectangleAreaIi_Approach1().rectangleArea([[0, 0, 1000000000, 1000000000]]) == 49
