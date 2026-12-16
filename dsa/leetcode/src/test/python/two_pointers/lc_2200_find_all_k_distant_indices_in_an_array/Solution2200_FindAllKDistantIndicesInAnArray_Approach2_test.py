import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_2200_find_all_k_distant_indices_in_an_array/python'))

import pytest

from Solution2200_FindAllKDistantIndicesInAnArray_Approach2 import Solution2200_FindAllKDistantIndicesInAnArray_Approach2


def test_example1():
    assert Solution2200_FindAllKDistantIndicesInAnArray_Approach2().findKDistantIndices([3, 4, 9, 1, 3, 9, 5], 9, 1) == [1, 2, 3, 4, 5, 6]


def test_example2():
    assert Solution2200_FindAllKDistantIndicesInAnArray_Approach2().findKDistantIndices([2, 2, 2, 2, 2], 2, 2) == [0, 1, 2, 3, 4]
