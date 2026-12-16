import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1401_circle_and_rectangle_overlapping/python'))

import pytest

from Solution1401_CircleAndRectangleOverlapping_Approach1 import Solution1401_CircleAndRectangleOverlapping_Approach1


def test_example1():
    assert Solution1401_CircleAndRectangleOverlapping_Approach1().checkOverlap(1, 0, 0, 1, -1, 3, 1) == True


def test_example2():
    assert Solution1401_CircleAndRectangleOverlapping_Approach1().checkOverlap(1, 1, 1, 1, -3, 2, -1) == False


def test_example3():
    assert Solution1401_CircleAndRectangleOverlapping_Approach1().checkOverlap(1, 0, 0, -1, 0, 0, 1) == True
