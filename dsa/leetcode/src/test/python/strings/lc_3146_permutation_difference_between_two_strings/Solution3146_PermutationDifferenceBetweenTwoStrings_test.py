import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_3146_permutation_difference_between_two_strings/python'))

import pytest

from Solution3146_PermutationDifferenceBetweenTwoStrings import Solution3146_PermutationDifferenceBetweenTwoStrings


def test_example1():
    assert Solution3146_PermutationDifferenceBetweenTwoStrings().findPermutationDifference('abc', 'bac') == 2


def test_example2():
    assert Solution3146_PermutationDifferenceBetweenTwoStrings().findPermutationDifference('abcde', 'edbac') == 12
