import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_3356_zero_array_transformation_ii/python'))

import pytest

from Solution3356_ZeroArrayTransformationIi_Approach2 import Solution3356_ZeroArrayTransformationIi_Approach2


def test_example1():
    assert Solution3356_ZeroArrayTransformationIi_Approach2().minZeroArray([2, 0, 2], [[0, 2, 1], [0, 2, 1], [1, 1, 3]]) == 2


def test_example2():
    assert Solution3356_ZeroArrayTransformationIi_Approach2().minZeroArray([4, 3, 2, 1], [[1, 3, 2], [0, 2, 1]]) == -1
