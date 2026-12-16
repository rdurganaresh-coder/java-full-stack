import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/linked_list/lc_3507_minimum_pair_removal_to_sort_array_i/python'))

import pytest

from Solution3507_MinimumPairRemovalToSortArrayI_Approach3 import Solution3507_MinimumPairRemovalToSortArrayI_Approach3


def test_example1():
    assert Solution3507_MinimumPairRemovalToSortArrayI_Approach3().minimumPairRemoval([5, 2, 3, 1]) == 2


def test_example2():
    assert Solution3507_MinimumPairRemovalToSortArrayI_Approach3().minimumPairRemoval([1, 2, 2]) == 0
