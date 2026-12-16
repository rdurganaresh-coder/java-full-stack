import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_2373_largest_local_values_in_a_matrix/python'))

import pytest

from Solution2373_LargestLocalValuesInAMatrix import Solution2373_LargestLocalValuesInAMatrix


def test_example1():
    assert Solution2373_LargestLocalValuesInAMatrix().largestLocal([[9, 9, 8, 1], [5, 6, 2, 6], [8, 2, 6, 4], [6, 2, 2, 2]]) == [[9, 9], [8, 6]]


def test_example2():
    assert Solution2373_LargestLocalValuesInAMatrix().largestLocal([[1, 1, 1, 1, 1], [1, 1, 1, 1, 1], [1, 1, 2, 1, 1], [1, 1, 1, 1, 1], [1, 1, 1, 1, 1]]) == [[2, 2, 2], [2, 2, 2], [2, 2, 2]]
