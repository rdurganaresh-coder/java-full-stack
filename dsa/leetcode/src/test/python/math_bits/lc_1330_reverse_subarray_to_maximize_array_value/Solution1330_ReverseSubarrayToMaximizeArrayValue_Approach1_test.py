import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1330_reverse_subarray_to_maximize_array_value/python'))

import pytest

from Solution1330_ReverseSubarrayToMaximizeArrayValue_Approach1 import Solution1330_ReverseSubarrayToMaximizeArrayValue_Approach1


def test_example1():
    assert Solution1330_ReverseSubarrayToMaximizeArrayValue_Approach1().maxValueAfterReverse([2, 3, 1, 5, 4]) == 10


def test_example2():
    assert Solution1330_ReverseSubarrayToMaximizeArrayValue_Approach1().maxValueAfterReverse([2, 4, 9, 24, 2, 1, 10]) == 68
