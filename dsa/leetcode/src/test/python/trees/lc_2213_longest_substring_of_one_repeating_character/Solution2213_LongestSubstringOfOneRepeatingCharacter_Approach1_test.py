import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_2213_longest_substring_of_one_repeating_character/python'))

import pytest

from Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach1 import Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach1


def test_example1():
    assert Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach1().longestRepeating('babacc', 'bcb', [1, 3, 3]) == [3, 3, 4]


def test_example2():
    assert Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach1().longestRepeating('abyzz', 'aa', [2, 1]) == [2, 3]
