import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_2903_find_indices_with_index_and_value_difference_i/python'))

import pytest

from Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach3 import Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach3


def test_example1():
    assert Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach3().findIndices([5, 1, 4, 1], 2, 4) == [0, 3]


def test_example2():
    assert Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach3().findIndices([2, 1], 0, 0) == [0, 0]


def test_example3():
    assert Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach3().findIndices([1, 2, 3], 2, 4) == [-1, -1]
