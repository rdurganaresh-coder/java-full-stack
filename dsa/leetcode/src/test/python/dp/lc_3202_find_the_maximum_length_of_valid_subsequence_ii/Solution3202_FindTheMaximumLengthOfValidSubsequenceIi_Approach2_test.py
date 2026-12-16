import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3202_find_the_maximum_length_of_valid_subsequence_ii/python'))

import pytest

from Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach2 import Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach2


def test_example1():
    assert Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach2().maximumLength([1, 2, 3, 4, 5], 2) == 5


def test_example2():
    assert Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach2().maximumLength([1, 4, 2, 3, 1, 4], 3) == 4
