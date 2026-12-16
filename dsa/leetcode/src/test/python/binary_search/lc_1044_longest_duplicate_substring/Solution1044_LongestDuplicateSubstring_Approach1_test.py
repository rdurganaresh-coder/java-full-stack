import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_1044_longest_duplicate_substring/python'))

import pytest

from Solution1044_LongestDuplicateSubstring_Approach1 import Solution1044_LongestDuplicateSubstring_Approach1


def test_example1():
    assert Solution1044_LongestDuplicateSubstring_Approach1().longestDupSubstring('banana') == 'ana'


def test_example2():
    assert Solution1044_LongestDuplicateSubstring_Approach1().longestDupSubstring('abcd') == ''
