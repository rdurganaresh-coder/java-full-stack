import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_3411_maximum_subarray_with_equal_products/python'))

import pytest

from Solution3411_MaximumSubarrayWithEqualProducts_Approach1 import Solution3411_MaximumSubarrayWithEqualProducts_Approach1


def test_example1():
    assert Solution3411_MaximumSubarrayWithEqualProducts_Approach1().maxLength([1, 2, 1, 2, 1, 1, 1]) == 5


def test_example2():
    assert Solution3411_MaximumSubarrayWithEqualProducts_Approach1().maxLength([2, 3, 4, 5, 6]) == 3


def test_example3():
    assert Solution3411_MaximumSubarrayWithEqualProducts_Approach1().maxLength([1, 2, 3, 1, 4, 5, 1]) == 5
