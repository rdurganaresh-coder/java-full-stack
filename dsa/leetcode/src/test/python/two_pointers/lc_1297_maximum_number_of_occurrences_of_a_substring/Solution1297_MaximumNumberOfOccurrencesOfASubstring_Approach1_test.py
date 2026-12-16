import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_1297_maximum_number_of_occurrences_of_a_substring/python'))

import pytest

from Solution1297_MaximumNumberOfOccurrencesOfASubstring_Approach1 import Solution1297_MaximumNumberOfOccurrencesOfASubstring_Approach1


def test_example1():
    assert Solution1297_MaximumNumberOfOccurrencesOfASubstring_Approach1().maxFreq('aababcaab', 2, 3, 4) == 2


def test_example2():
    assert Solution1297_MaximumNumberOfOccurrencesOfASubstring_Approach1().maxFreq('aaaa', 1, 3, 3) == 2
