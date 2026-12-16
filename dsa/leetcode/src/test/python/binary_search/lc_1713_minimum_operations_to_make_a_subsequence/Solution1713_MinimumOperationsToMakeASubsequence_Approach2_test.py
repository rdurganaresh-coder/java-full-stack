import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_1713_minimum_operations_to_make_a_subsequence/python'))

import pytest

from Solution1713_MinimumOperationsToMakeASubsequence_Approach2 import Solution1713_MinimumOperationsToMakeASubsequence_Approach2


def test_example1():
    assert Solution1713_MinimumOperationsToMakeASubsequence_Approach2().minOperations([5, 1, 3], [9, 4, 2, 3, 4]) == 2


def test_example2():
    assert Solution1713_MinimumOperationsToMakeASubsequence_Approach2().minOperations([6, 4, 8, 1, 3, 2], [4, 7, 6, 2, 3, 8, 6, 1]) == 3
