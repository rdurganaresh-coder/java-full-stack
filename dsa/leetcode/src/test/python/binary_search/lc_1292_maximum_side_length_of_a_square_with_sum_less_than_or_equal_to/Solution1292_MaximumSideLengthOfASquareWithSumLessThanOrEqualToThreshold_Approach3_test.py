import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_1292_maximum_side_length_of_a_square_with_sum_less_than_or_equal_to/python'))

import pytest

from Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach3 import Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach3


def test_example1():
    assert Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach3().maxSideLength([[1, 1, 3, 2, 4, 3, 2], [1, 1, 3, 2, 4, 3, 2], [1, 1, 3, 2, 4, 3, 2]], 4) == 2


def test_example2():
    assert Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach3().maxSideLength([[2, 2, 2, 2, 2], [2, 2, 2, 2, 2], [2, 2, 2, 2, 2], [2, 2, 2, 2, 2], [2, 2, 2, 2, 2]], 1) == 0
