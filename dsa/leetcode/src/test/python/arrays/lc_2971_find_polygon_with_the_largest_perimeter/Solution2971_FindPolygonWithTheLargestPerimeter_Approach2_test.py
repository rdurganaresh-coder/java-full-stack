import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2971_find_polygon_with_the_largest_perimeter/python'))

import pytest

from Solution2971_FindPolygonWithTheLargestPerimeter_Approach2 import Solution2971_FindPolygonWithTheLargestPerimeter_Approach2


def test_example1():
    assert Solution2971_FindPolygonWithTheLargestPerimeter_Approach2().largestPerimeter([5, 5, 5]) == 15


def test_example2():
    assert Solution2971_FindPolygonWithTheLargestPerimeter_Approach2().largestPerimeter([1, 12, 1, 2, 5, 50, 3]) == 12


def test_example3():
    assert Solution2971_FindPolygonWithTheLargestPerimeter_Approach2().largestPerimeter([5, 5, 50]) == -1
