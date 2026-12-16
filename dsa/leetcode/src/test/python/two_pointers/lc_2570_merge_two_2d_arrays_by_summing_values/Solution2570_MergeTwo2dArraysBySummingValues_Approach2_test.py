import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_2570_merge_two_2d_arrays_by_summing_values/python'))

import pytest

from Solution2570_MergeTwo2dArraysBySummingValues_Approach2 import Solution2570_MergeTwo2dArraysBySummingValues_Approach2


def test_example1():
    assert Solution2570_MergeTwo2dArraysBySummingValues_Approach2().mergeArrays([[1, 2], [2, 3], [4, 5]], [[1, 4], [3, 2], [4, 1]]) == [[1, 6], [2, 3], [3, 2], [4, 6]]


def test_example2():
    assert Solution2570_MergeTwo2dArraysBySummingValues_Approach2().mergeArrays([[2, 4], [3, 6], [5, 5]], [[1, 3], [4, 3]]) == [[1, 3], [2, 4], [3, 6], [4, 3], [5, 5]]
