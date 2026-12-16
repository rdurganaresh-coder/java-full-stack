import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2414_length_of_the_longest_alphabetical_continuous_substring/python'))

import pytest

from Solution2414_LengthOfTheLongestAlphabeticalContinuousSubstring_Approach1 import Solution2414_LengthOfTheLongestAlphabeticalContinuousSubstring_Approach1


def test_example1():
    assert Solution2414_LengthOfTheLongestAlphabeticalContinuousSubstring_Approach1().longestContinuousSubstring('abacaba') == 2


def test_example2():
    assert Solution2414_LengthOfTheLongestAlphabeticalContinuousSubstring_Approach1().longestContinuousSubstring('abcde') == 5
