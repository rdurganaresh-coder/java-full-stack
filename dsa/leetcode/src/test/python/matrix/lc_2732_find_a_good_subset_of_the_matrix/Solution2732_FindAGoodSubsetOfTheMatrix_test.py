import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_2732_find_a_good_subset_of_the_matrix/python'))

import pytest

from Solution2732_FindAGoodSubsetOfTheMatrix import Solution2732_FindAGoodSubsetOfTheMatrix


def test_example1():
    assert Solution2732_FindAGoodSubsetOfTheMatrix().goodSubsetofBinaryMatrix([[0, 1, 1, 0], [0, 0, 0, 1], [1, 1, 1, 1]]) == [0, 1]


def test_example2():
    assert Solution2732_FindAGoodSubsetOfTheMatrix().goodSubsetofBinaryMatrix([[0]]) == [0]


def test_example3():
    assert Solution2732_FindAGoodSubsetOfTheMatrix().goodSubsetofBinaryMatrix([[1, 1, 1], [1, 1, 1]]) == []
