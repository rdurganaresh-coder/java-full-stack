import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_1380_lucky_numbers_in_a_matrix/python'))

import pytest

from Solution1380_LuckyNumbersInAMatrix_Approach1 import Solution1380_LuckyNumbersInAMatrix_Approach1


def test_example1():
    assert sorted(map(repr, Solution1380_LuckyNumbersInAMatrix_Approach1().luckyNumbers([[3, 7, 8], [9, 11, 13], [15, 16, 17]]))) == sorted(map(repr, [15]))


def test_example2():
    assert sorted(map(repr, Solution1380_LuckyNumbersInAMatrix_Approach1().luckyNumbers([[1, 10, 4, 2], [9, 3, 8, 7], [15, 16, 17, 12]]))) == sorted(map(repr, [12]))


def test_example3():
    assert sorted(map(repr, Solution1380_LuckyNumbersInAMatrix_Approach1().luckyNumbers([[7, 8], [1, 2]]))) == sorted(map(repr, [7]))
