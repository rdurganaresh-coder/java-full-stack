import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_1284_minimum_number_of_flips_to_convert_binary_matrix_to_zero_matri/python'))

import pytest

from Solution1284_MinimumNumberOfFlipsToConvertBinaryMatrixToZeroMatrix import Solution1284_MinimumNumberOfFlipsToConvertBinaryMatrixToZeroMatrix


def test_example1():
    assert Solution1284_MinimumNumberOfFlipsToConvertBinaryMatrixToZeroMatrix().minFlips([[0, 0], [0, 1]]) == 3


def test_example2():
    assert Solution1284_MinimumNumberOfFlipsToConvertBinaryMatrixToZeroMatrix().minFlips([[0]]) == 0


def test_example3():
    assert Solution1284_MinimumNumberOfFlipsToConvertBinaryMatrixToZeroMatrix().minFlips([[1, 0, 0], [1, 0, 0]]) == -1
