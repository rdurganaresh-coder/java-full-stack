import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0976_largest_perimeter_triangle/python'))

import pytest

from Solution0976_LargestPerimeterTriangle_Approach2 import Solution0976_LargestPerimeterTriangle_Approach2


def test_example1():
    assert Solution0976_LargestPerimeterTriangle_Approach2().largestPerimeter([2, 1, 2]) == 5


def test_example2():
    assert Solution0976_LargestPerimeterTriangle_Approach2().largestPerimeter([1, 2, 1, 10]) == 0
