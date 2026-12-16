import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2672_number_of_adjacent_elements_with_the_same_color/python'))

import pytest

from Solution2672_NumberOfAdjacentElementsWithTheSameColor import Solution2672_NumberOfAdjacentElementsWithTheSameColor


def test_example1():
    assert Solution2672_NumberOfAdjacentElementsWithTheSameColor().colorTheArray(4, [[0, 2], [1, 2], [3, 1], [1, 1], [2, 1]]) == [0, 1, 1, 0, 2]


def test_example2():
    assert Solution2672_NumberOfAdjacentElementsWithTheSameColor().colorTheArray(1, [[0, 100000]]) == [0]
