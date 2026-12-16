import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_2097_valid_arrangement_of_pairs/python'))

import pytest

from Solution2097_ValidArrangementOfPairs_Approach3 import Solution2097_ValidArrangementOfPairs_Approach3


def test_example1():
    assert Solution2097_ValidArrangementOfPairs_Approach3().validArrangement([[5, 1], [4, 5], [11, 9], [9, 4]]) == [[11, 9], [9, 4], [4, 5], [5, 1]]


def test_example2():
    assert Solution2097_ValidArrangementOfPairs_Approach3().validArrangement([[1, 3], [3, 2], [2, 1]]) == [[1, 3], [3, 2], [2, 1]]


def test_example3():
    assert Solution2097_ValidArrangementOfPairs_Approach3().validArrangement([[1, 2], [1, 3], [2, 1]]) == [[1, 2], [2, 1], [1, 3]]
