import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0836_rectangle_overlap/python'))

import pytest

from Solution0836_RectangleOverlap_Approach1 import Solution0836_RectangleOverlap_Approach1


def test_example1():
    assert Solution0836_RectangleOverlap_Approach1().isRectangleOverlap([0, 0, 2, 2], [1, 1, 3, 3]) == True


def test_example2():
    assert Solution0836_RectangleOverlap_Approach1().isRectangleOverlap([0, 0, 1, 1], [1, 0, 2, 1]) == False


def test_example3():
    assert Solution0836_RectangleOverlap_Approach1().isRectangleOverlap([0, 0, 1, 1], [2, 2, 3, 3]) == False
