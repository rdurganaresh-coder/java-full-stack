import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/linked_list/lc_3510_minimum_pair_removal_to_sort_array_ii/python'))

import pytest

from Solution3510_MinimumPairRemovalToSortArrayIi_Approach2 import Solution3510_MinimumPairRemovalToSortArrayIi_Approach2


def test_example1():
    assert Solution3510_MinimumPairRemovalToSortArrayIi_Approach2().minimumPairRemoval([5, 2, 3, 1]) == 2


def test_example2():
    assert Solution3510_MinimumPairRemovalToSortArrayIi_Approach2().minimumPairRemoval([1, 2, 2]) == 0
