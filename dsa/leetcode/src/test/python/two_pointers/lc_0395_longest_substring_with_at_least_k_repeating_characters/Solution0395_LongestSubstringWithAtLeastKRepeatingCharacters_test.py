import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0395_longest_substring_with_at_least_k_repeating_characters/python'))

import pytest

from Solution0395_LongestSubstringWithAtLeastKRepeatingCharacters import Solution0395_LongestSubstringWithAtLeastKRepeatingCharacters


def test_example1():
    assert Solution0395_LongestSubstringWithAtLeastKRepeatingCharacters().longestSubstring('aaabb', 3) == 3


def test_example2():
    assert Solution0395_LongestSubstringWithAtLeastKRepeatingCharacters().longestSubstring('ababbc', 2) == 5
