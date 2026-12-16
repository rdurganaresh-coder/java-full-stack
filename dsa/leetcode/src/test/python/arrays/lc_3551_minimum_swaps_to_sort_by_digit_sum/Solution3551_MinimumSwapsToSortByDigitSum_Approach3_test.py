import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3551_minimum_swaps_to_sort_by_digit_sum/python'))

import pytest

from Solution3551_MinimumSwapsToSortByDigitSum_Approach3 import Solution3551_MinimumSwapsToSortByDigitSum_Approach3


def test_example1():
    assert Solution3551_MinimumSwapsToSortByDigitSum_Approach3().minSwaps([37, 100]) == 1


def test_example2():
    assert Solution3551_MinimumSwapsToSortByDigitSum_Approach3().minSwaps([22, 14, 33, 7]) == 0


def test_example3():
    assert Solution3551_MinimumSwapsToSortByDigitSum_Approach3().minSwaps([18, 43, 34, 16]) == 2
