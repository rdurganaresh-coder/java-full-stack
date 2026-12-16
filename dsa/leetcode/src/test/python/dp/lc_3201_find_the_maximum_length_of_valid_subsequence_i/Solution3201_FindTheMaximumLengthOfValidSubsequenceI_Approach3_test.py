import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3201_find_the_maximum_length_of_valid_subsequence_i/python'))

import pytest

from Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach3 import Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach3


def test_example1():
    assert Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach3().maximumLength([1, 2, 3, 4]) == 4


def test_example2():
    assert Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach3().maximumLength([1, 2, 1, 1, 2, 1, 2]) == 6


def test_example3():
    assert Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach3().maximumLength([1, 3]) == 2
