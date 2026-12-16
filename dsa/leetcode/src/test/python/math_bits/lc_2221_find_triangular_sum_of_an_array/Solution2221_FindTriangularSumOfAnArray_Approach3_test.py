import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2221_find_triangular_sum_of_an_array/python'))

import pytest

from Solution2221_FindTriangularSumOfAnArray_Approach3 import Solution2221_FindTriangularSumOfAnArray_Approach3


def test_example1():
    assert Solution2221_FindTriangularSumOfAnArray_Approach3().triangularSum([1, 2, 3, 4, 5]) == 8


def test_example2():
    assert Solution2221_FindTriangularSumOfAnArray_Approach3().triangularSum([5]) == 5
