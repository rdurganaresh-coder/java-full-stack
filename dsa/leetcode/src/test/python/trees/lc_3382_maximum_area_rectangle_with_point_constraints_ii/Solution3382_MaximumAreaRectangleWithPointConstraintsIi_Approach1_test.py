import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3382_maximum_area_rectangle_with_point_constraints_ii/python'))

import pytest

from Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach1 import Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach1


def test_example1():
    assert Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach1().maxRectangleArea([1, 1, 3, 3], [1, 3, 1, 3]) == 4


def test_example2():
    assert Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach1().maxRectangleArea([1, 1, 3, 3, 2], [1, 3, 1, 3, 2]) == -1


def test_example3():
    assert Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach1().maxRectangleArea([1, 1, 3, 3, 1, 3], [1, 3, 1, 3, 2, 2]) == 2
