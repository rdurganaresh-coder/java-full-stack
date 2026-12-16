import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1520_maximum_number_of_non_overlapping_substrings/python'))

import pytest

from Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach1 import Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach1


def test_example1():
    assert sorted(map(repr, Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach1().maxNumOfSubstrings('adefaddaccc'))) == sorted(map(repr, ['e', 'f', 'ccc']))


def test_example2():
    assert sorted(map(repr, Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach1().maxNumOfSubstrings('abbaccd'))) == sorted(map(repr, ['d', 'bb', 'cc']))
