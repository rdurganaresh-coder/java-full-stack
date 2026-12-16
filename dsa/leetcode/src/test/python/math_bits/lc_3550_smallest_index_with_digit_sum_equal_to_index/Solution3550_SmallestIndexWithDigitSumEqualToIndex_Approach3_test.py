import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3550_smallest_index_with_digit_sum_equal_to_index/python'))

import pytest

from Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach3 import Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach3


def test_example1():
    assert Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach3().smallestIndex([1, 3, 2]) == 2


def test_example2():
    assert Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach3().smallestIndex([1, 10, 11]) == 1


def test_example3():
    assert Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach3().smallestIndex([1, 2, 3]) == -1
