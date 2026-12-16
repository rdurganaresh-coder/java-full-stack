import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1053_previous_permutation_with_one_swap/python'))

import pytest

from Solution1053_PreviousPermutationWithOneSwap_Approach1 import Solution1053_PreviousPermutationWithOneSwap_Approach1


def test_example1():
    assert Solution1053_PreviousPermutationWithOneSwap_Approach1().prevPermOpt1([3, 2, 1]) == [3, 1, 2]


def test_example2():
    assert Solution1053_PreviousPermutationWithOneSwap_Approach1().prevPermOpt1([1, 1, 5]) == [1, 1, 5]


def test_example3():
    assert Solution1053_PreviousPermutationWithOneSwap_Approach1().prevPermOpt1([1, 9, 4, 6, 7]) == [1, 7, 4, 6, 9]
