import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1624_largest_substring_between_two_equal_characters/python'))

import pytest

from Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach1 import Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach1


def test_example1():
    assert Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach1().maxLengthBetweenEqualCharacters('aa') == 0


def test_example2():
    assert Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach1().maxLengthBetweenEqualCharacters('abca') == 2


def test_example3():
    assert Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach1().maxLengthBetweenEqualCharacters('cbzxy') == -1
