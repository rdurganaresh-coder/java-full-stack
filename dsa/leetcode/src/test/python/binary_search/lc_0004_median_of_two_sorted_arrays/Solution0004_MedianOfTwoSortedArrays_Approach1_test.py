import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_0004_median_of_two_sorted_arrays/python'))

import pytest

from Solution0004_MedianOfTwoSortedArrays_Approach1 import Solution0004_MedianOfTwoSortedArrays_Approach1


def test_example1():
    assert Solution0004_MedianOfTwoSortedArrays_Approach1().findMedianSortedArrays([1, 3], [2]) == pytest.approx(2.0, abs=1e-5)


def test_example2():
    assert Solution0004_MedianOfTwoSortedArrays_Approach1().findMedianSortedArrays([1, 2], [3, 4]) == pytest.approx(2.5, abs=1e-5)
