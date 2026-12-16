import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3302_find_the_lexicographically_smallest_valid_sequence/python'))

import pytest

from Solution3302_FindTheLexicographicallySmallestValidSequence_Approach1 import Solution3302_FindTheLexicographicallySmallestValidSequence_Approach1


def test_example1():
    assert Solution3302_FindTheLexicographicallySmallestValidSequence_Approach1().validSequence('vbcca', 'abc') == [0, 1, 2]


def test_example2():
    assert Solution3302_FindTheLexicographicallySmallestValidSequence_Approach1().validSequence('bacdc', 'abc') == [1, 2, 4]


def test_example3():
    assert Solution3302_FindTheLexicographicallySmallestValidSequence_Approach1().validSequence('aaaaaa', 'aaabc') == []


def test_example4():
    assert Solution3302_FindTheLexicographicallySmallestValidSequence_Approach1().validSequence('abc', 'ab') == [0, 1]
