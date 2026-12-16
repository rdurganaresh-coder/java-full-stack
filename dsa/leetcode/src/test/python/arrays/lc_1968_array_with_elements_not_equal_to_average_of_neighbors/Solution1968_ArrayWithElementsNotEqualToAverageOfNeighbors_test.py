import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1968_array_with_elements_not_equal_to_average_of_neighbors/python'))

import pytest

from Solution1968_ArrayWithElementsNotEqualToAverageOfNeighbors import Solution1968_ArrayWithElementsNotEqualToAverageOfNeighbors


def test_example1():
    assert Solution1968_ArrayWithElementsNotEqualToAverageOfNeighbors().rearrangeArray([1, 2, 3, 4, 5]) == [1, 2, 4, 5, 3]


def test_example2():
    assert Solution1968_ArrayWithElementsNotEqualToAverageOfNeighbors().rearrangeArray([6, 2, 0, 9, 7]) == [9, 7, 6, 2, 0]
