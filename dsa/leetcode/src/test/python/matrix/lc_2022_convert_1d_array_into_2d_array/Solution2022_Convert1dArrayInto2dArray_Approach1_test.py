import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_2022_convert_1d_array_into_2d_array/python'))

import pytest

from Solution2022_Convert1dArrayInto2dArray_Approach1 import Solution2022_Convert1dArrayInto2dArray_Approach1


def test_example1():
    assert Solution2022_Convert1dArrayInto2dArray_Approach1().construct2DArray([1, 2, 3, 4], 2, 2) == [[1, 2], [3, 4]]


def test_example2():
    assert Solution2022_Convert1dArrayInto2dArray_Approach1().construct2DArray([1, 2, 3], 1, 3) == [[1, 2, 3]]


def test_example3():
    assert Solution2022_Convert1dArrayInto2dArray_Approach1().construct2DArray([1, 2], 1, 1) == []
