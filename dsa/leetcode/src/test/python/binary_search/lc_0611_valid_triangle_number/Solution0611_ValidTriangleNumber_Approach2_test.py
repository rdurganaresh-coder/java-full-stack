import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_0611_valid_triangle_number/python'))

import pytest

from Solution0611_ValidTriangleNumber_Approach2 import Solution0611_ValidTriangleNumber_Approach2


def test_example1():
    assert Solution0611_ValidTriangleNumber_Approach2().triangleNumber([2, 2, 3, 4]) == 3


def test_example2():
    assert Solution0611_ValidTriangleNumber_Approach2().triangleNumber([4, 2, 3, 4]) == 4
