import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_2482_difference_between_ones_and_zeros_in_row_and_column/python'))

import pytest

from Solution2482_DifferenceBetweenOnesAndZerosInRowAndColumn import Solution2482_DifferenceBetweenOnesAndZerosInRowAndColumn


def test_example1():
    assert Solution2482_DifferenceBetweenOnesAndZerosInRowAndColumn().onesMinusZeros([[0, 1, 1], [1, 0, 1], [0, 0, 1]]) == [[0, 0, 4], [0, 0, 4], [-2, -2, 2]]


def test_example2():
    assert Solution2482_DifferenceBetweenOnesAndZerosInRowAndColumn().onesMinusZeros([[1, 1, 1], [1, 1, 1]]) == [[5, 5, 5], [5, 5, 5]]
