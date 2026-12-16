import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2248_intersection_of_multiple_arrays/python'))

import pytest

from Solution2248_IntersectionOfMultipleArrays import Solution2248_IntersectionOfMultipleArrays


def test_example1():
    assert Solution2248_IntersectionOfMultipleArrays().intersection([[3, 1, 2, 4, 5], [1, 2, 3, 4], [3, 4, 5, 6]]) == [3, 4]


def test_example2():
    assert Solution2248_IntersectionOfMultipleArrays().intersection([[1, 2, 3], [4, 5, 6]]) == []
