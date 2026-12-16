import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_2982_find_longest_special_substring_that_occurs_thrice_ii/python'))

import pytest

from Solution2982_FindLongestSpecialSubstringThatOccursThriceIi_Approach2 import Solution2982_FindLongestSpecialSubstringThatOccursThriceIi_Approach2


def test_example1():
    assert Solution2982_FindLongestSpecialSubstringThatOccursThriceIi_Approach2().maximumLength('aaaa') == 2


def test_example2():
    assert Solution2982_FindLongestSpecialSubstringThatOccursThriceIi_Approach2().maximumLength('abcdef') == -1


def test_example3():
    assert Solution2982_FindLongestSpecialSubstringThatOccursThriceIi_Approach2().maximumLength('abcaba') == 1
