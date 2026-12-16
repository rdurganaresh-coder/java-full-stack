import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1356_sort_integers_by_the_number_of_1_bits/python'))

import pytest

from Solution1356_SortIntegersByTheNumberOf1Bits_Approach3 import Solution1356_SortIntegersByTheNumberOf1Bits_Approach3


def test_example1():
    assert Solution1356_SortIntegersByTheNumberOf1Bits_Approach3().sortByBits([0, 1, 2, 3, 4, 5, 6, 7, 8]) == [0, 1, 2, 4, 8, 3, 5, 6, 7]


def test_example2():
    assert Solution1356_SortIntegersByTheNumberOf1Bits_Approach3().sortByBits([1024, 512, 256, 128, 64, 32, 16, 8, 4, 2, 1]) == [1, 2, 4, 8, 16, 32, 64, 128, 256, 512, 1024]
