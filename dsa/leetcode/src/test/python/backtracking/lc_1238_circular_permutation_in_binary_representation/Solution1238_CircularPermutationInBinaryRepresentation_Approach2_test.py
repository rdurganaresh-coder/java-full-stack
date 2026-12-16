import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_1238_circular_permutation_in_binary_representation/python'))

import pytest

from Solution1238_CircularPermutationInBinaryRepresentation_Approach2 import Solution1238_CircularPermutationInBinaryRepresentation_Approach2


def test_example1():
    assert Solution1238_CircularPermutationInBinaryRepresentation_Approach2().circularPermutation(2, 3) == [3, 2, 0, 1]


def test_example2():
    assert Solution1238_CircularPermutationInBinaryRepresentation_Approach2().circularPermutation(3, 2) == [2, 6, 7, 5, 4, 0, 1, 3]
