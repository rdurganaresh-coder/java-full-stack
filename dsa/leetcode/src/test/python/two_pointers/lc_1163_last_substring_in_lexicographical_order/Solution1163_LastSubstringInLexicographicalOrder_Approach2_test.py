import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_1163_last_substring_in_lexicographical_order/python'))

import pytest

from Solution1163_LastSubstringInLexicographicalOrder_Approach2 import Solution1163_LastSubstringInLexicographicalOrder_Approach2


def test_example1():
    assert Solution1163_LastSubstringInLexicographicalOrder_Approach2().lastSubstring('abab') == 'bab'


def test_example2():
    assert Solution1163_LastSubstringInLexicographicalOrder_Approach2().lastSubstring('leetcode') == 'tcode'
