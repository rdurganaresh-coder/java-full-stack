import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_3303_find_the_occurrence_of_first_almost_equal_substring/python'))

import pytest

from Solution3303_FindTheOccurrenceOfFirstAlmostEqualSubstring_Approach2 import Solution3303_FindTheOccurrenceOfFirstAlmostEqualSubstring_Approach2


def test_example1():
    assert Solution3303_FindTheOccurrenceOfFirstAlmostEqualSubstring_Approach2().minStartingIndex('abcdefg', 'bcdffg') == 1


def test_example2():
    assert Solution3303_FindTheOccurrenceOfFirstAlmostEqualSubstring_Approach2().minStartingIndex('ababbababa', 'bacaba') == 4


def test_example3():
    assert Solution3303_FindTheOccurrenceOfFirstAlmostEqualSubstring_Approach2().minStartingIndex('abcd', 'dba') == -1


def test_example4():
    assert Solution3303_FindTheOccurrenceOfFirstAlmostEqualSubstring_Approach2().minStartingIndex('dde', 'd') == 0
