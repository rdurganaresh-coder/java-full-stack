import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_0363_max_sum_of_rectangle_no_larger_than_k/python'))

import pytest

from Solution0363_MaxSumOfRectangleNoLargerThanK_Approach1 import Solution0363_MaxSumOfRectangleNoLargerThanK_Approach1


def test_example1():
    assert Solution0363_MaxSumOfRectangleNoLargerThanK_Approach1().maxSumSubmatrix([[1, 0, 1], [0, -2, 3]], 2) == 2


def test_example2():
    assert Solution0363_MaxSumOfRectangleNoLargerThanK_Approach1().maxSumSubmatrix([[2, 2, -1]], 3) == 3
