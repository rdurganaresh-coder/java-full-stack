import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3587_minimum_adjacent_swaps_to_alternate_parity/python'))

import pytest

from Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach2 import Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach2


def test_example1():
    assert Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach2().minSwaps([2, 4, 6, 5, 7]) == 3


def test_example2():
    assert Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach2().minSwaps([2, 4, 5, 7]) == 1


def test_example3():
    assert Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach2().minSwaps([1, 2, 3]) == 0


def test_example4():
    assert Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach2().minSwaps([4, 5, 6, 8]) == -1
