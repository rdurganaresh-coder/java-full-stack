import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_1727_largest_submatrix_with_rearrangements/python'))

import pytest

from Solution1727_LargestSubmatrixWithRearrangements_Approach3 import Solution1727_LargestSubmatrixWithRearrangements_Approach3


def test_example1():
    assert Solution1727_LargestSubmatrixWithRearrangements_Approach3().largestSubmatrix([[0, 0, 1], [1, 1, 1], [1, 0, 1]]) == 4


def test_example2():
    assert Solution1727_LargestSubmatrixWithRearrangements_Approach3().largestSubmatrix([[1, 0, 1, 0, 1]]) == 3


def test_example3():
    assert Solution1727_LargestSubmatrixWithRearrangements_Approach3().largestSubmatrix([[1, 1, 0], [1, 0, 1]]) == 2
