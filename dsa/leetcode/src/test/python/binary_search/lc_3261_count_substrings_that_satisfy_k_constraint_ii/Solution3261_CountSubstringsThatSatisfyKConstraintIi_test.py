import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_3261_count_substrings_that_satisfy_k_constraint_ii/python'))

import pytest

from Solution3261_CountSubstringsThatSatisfyKConstraintIi import Solution3261_CountSubstringsThatSatisfyKConstraintIi


def test_example1():
    assert Solution3261_CountSubstringsThatSatisfyKConstraintIi().countKConstraintSubstrings('0001111', 2, [[0, 6]]) == [26]


def test_example2():
    assert Solution3261_CountSubstringsThatSatisfyKConstraintIi().countKConstraintSubstrings('010101', 1, [[0, 5], [1, 4], [2, 3]]) == [15, 9, 3]
