import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0003_longest_substring_without_repeating_characters/python'))

import pytest

from Solution0003_LongestSubstringWithoutRepeatingCharacters_Approach2 import Solution0003_LongestSubstringWithoutRepeatingCharacters_Approach2


def test_example1():
    assert Solution0003_LongestSubstringWithoutRepeatingCharacters_Approach2().lengthOfLongestSubstring('abcabcbb') == 3


def test_example2():
    assert Solution0003_LongestSubstringWithoutRepeatingCharacters_Approach2().lengthOfLongestSubstring('bbbbb') == 1


def test_example3():
    assert Solution0003_LongestSubstringWithoutRepeatingCharacters_Approach2().lengthOfLongestSubstring('pwwkew') == 3
