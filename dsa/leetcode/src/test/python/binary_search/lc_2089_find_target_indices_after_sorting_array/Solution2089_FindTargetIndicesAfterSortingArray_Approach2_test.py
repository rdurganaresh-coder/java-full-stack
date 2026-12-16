import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_2089_find_target_indices_after_sorting_array/python'))

import pytest

from Solution2089_FindTargetIndicesAfterSortingArray_Approach2 import Solution2089_FindTargetIndicesAfterSortingArray_Approach2


def test_example1():
    assert Solution2089_FindTargetIndicesAfterSortingArray_Approach2().targetIndices([1, 2, 5, 2, 3], 2) == [1, 2]


def test_example2():
    assert Solution2089_FindTargetIndicesAfterSortingArray_Approach2().targetIndices([1, 2, 5, 2, 3], 3) == [3]


def test_example3():
    assert Solution2089_FindTargetIndicesAfterSortingArray_Approach2().targetIndices([1, 2, 5, 2, 3], 5) == [4]
