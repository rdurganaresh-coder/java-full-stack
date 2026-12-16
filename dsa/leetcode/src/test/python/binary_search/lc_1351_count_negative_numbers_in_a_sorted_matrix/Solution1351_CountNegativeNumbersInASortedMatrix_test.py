import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_1351_count_negative_numbers_in_a_sorted_matrix/python'))

import pytest

from Solution1351_CountNegativeNumbersInASortedMatrix import Solution1351_CountNegativeNumbersInASortedMatrix


def test_example1():
    assert Solution1351_CountNegativeNumbersInASortedMatrix().countNegatives([[4, 3, 2, -1], [3, 2, 1, -1], [1, 1, -1, -2], [-1, -1, -2, -3]]) == 8


def test_example2():
    assert Solution1351_CountNegativeNumbersInASortedMatrix().countNegatives([[3, 2], [1, 0]]) == 0
