import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_1536_minimum_swaps_to_arrange_a_binary_grid/python'))

import pytest

from Solution1536_MinimumSwapsToArrangeABinaryGrid_Approach3 import Solution1536_MinimumSwapsToArrangeABinaryGrid_Approach3


def test_example1():
    assert Solution1536_MinimumSwapsToArrangeABinaryGrid_Approach3().minSwaps([[0, 0, 1], [1, 1, 0], [1, 0, 0]]) == 3


def test_example2():
    assert Solution1536_MinimumSwapsToArrangeABinaryGrid_Approach3().minSwaps([[0, 1, 1, 0], [0, 1, 1, 0], [0, 1, 1, 0], [0, 1, 1, 0]]) == -1


def test_example3():
    assert Solution1536_MinimumSwapsToArrangeABinaryGrid_Approach3().minSwaps([[1, 0, 0], [1, 1, 0], [1, 1, 1]]) == 0
