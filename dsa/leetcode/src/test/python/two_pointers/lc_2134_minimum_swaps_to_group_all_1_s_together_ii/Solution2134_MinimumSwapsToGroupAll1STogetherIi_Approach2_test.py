import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_2134_minimum_swaps_to_group_all_1_s_together_ii/python'))

import pytest

from Solution2134_MinimumSwapsToGroupAll1STogetherIi_Approach2 import Solution2134_MinimumSwapsToGroupAll1STogetherIi_Approach2


def test_example1():
    assert Solution2134_MinimumSwapsToGroupAll1STogetherIi_Approach2().minSwaps([0, 1, 0, 1, 1, 0, 0]) == 1


def test_example2():
    assert Solution2134_MinimumSwapsToGroupAll1STogetherIi_Approach2().minSwaps([0, 1, 1, 1, 0, 0, 1, 1, 0]) == 2


def test_example3():
    assert Solution2134_MinimumSwapsToGroupAll1STogetherIi_Approach2().minSwaps([1, 1, 0, 0, 1]) == 0
