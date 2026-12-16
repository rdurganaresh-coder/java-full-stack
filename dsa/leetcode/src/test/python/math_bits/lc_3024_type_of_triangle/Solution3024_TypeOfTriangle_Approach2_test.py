import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3024_type_of_triangle/python'))

import pytest

from Solution3024_TypeOfTriangle_Approach2 import Solution3024_TypeOfTriangle_Approach2


def test_example1():
    assert Solution3024_TypeOfTriangle_Approach2().triangleType([3, 3, 3]) == 'equilateral'


def test_example2():
    assert Solution3024_TypeOfTriangle_Approach2().triangleType([3, 4, 5]) == 'scalene'
