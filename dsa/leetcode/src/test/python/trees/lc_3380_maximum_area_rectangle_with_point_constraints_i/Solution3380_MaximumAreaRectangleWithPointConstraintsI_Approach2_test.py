import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3380_maximum_area_rectangle_with_point_constraints_i/python'))

import pytest

from Solution3380_MaximumAreaRectangleWithPointConstraintsI_Approach2 import Solution3380_MaximumAreaRectangleWithPointConstraintsI_Approach2


def test_example1():
    assert Solution3380_MaximumAreaRectangleWithPointConstraintsI_Approach2().maxRectangleArea([[1, 1], [1, 3], [3, 1], [3, 3]]) == 4


def test_example2():
    assert Solution3380_MaximumAreaRectangleWithPointConstraintsI_Approach2().maxRectangleArea([[1, 1], [1, 3], [3, 1], [3, 3], [2, 2]]) == -1


def test_example3():
    assert Solution3380_MaximumAreaRectangleWithPointConstraintsI_Approach2().maxRectangleArea([[1, 1], [1, 3], [3, 1], [3, 3], [1, 2], [3, 2]]) == 2
