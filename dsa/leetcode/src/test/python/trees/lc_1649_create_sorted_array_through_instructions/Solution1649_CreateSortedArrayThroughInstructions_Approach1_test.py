import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_1649_create_sorted_array_through_instructions/python'))

import pytest

from Solution1649_CreateSortedArrayThroughInstructions_Approach1 import Solution1649_CreateSortedArrayThroughInstructions_Approach1


def test_example1():
    assert Solution1649_CreateSortedArrayThroughInstructions_Approach1().createSortedArray([1, 5, 6, 2]) == 1


def test_example2():
    assert Solution1649_CreateSortedArrayThroughInstructions_Approach1().createSortedArray([1, 2, 3, 6, 5, 4]) == 3


def test_example3():
    assert Solution1649_CreateSortedArrayThroughInstructions_Approach1().createSortedArray([1, 3, 3, 3, 2, 4, 2, 1, 2]) == 4
