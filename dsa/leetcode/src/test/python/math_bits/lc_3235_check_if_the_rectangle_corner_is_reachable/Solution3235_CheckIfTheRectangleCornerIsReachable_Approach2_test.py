import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3235_check_if_the_rectangle_corner_is_reachable/python'))

import pytest

from Solution3235_CheckIfTheRectangleCornerIsReachable_Approach2 import Solution3235_CheckIfTheRectangleCornerIsReachable_Approach2


def test_example1():
    assert Solution3235_CheckIfTheRectangleCornerIsReachable_Approach2().canReachCorner(3, 4, [[2, 1, 1]]) == True


def test_example2():
    assert Solution3235_CheckIfTheRectangleCornerIsReachable_Approach2().canReachCorner(3, 3, [[1, 1, 2]]) == False


def test_example3():
    assert Solution3235_CheckIfTheRectangleCornerIsReachable_Approach2().canReachCorner(3, 3, [[2, 1, 1], [1, 2, 1]]) == False


def test_example4():
    assert Solution3235_CheckIfTheRectangleCornerIsReachable_Approach2().canReachCorner(4, 4, [[5, 5, 1]]) == True
