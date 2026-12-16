import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_2981_find_longest_special_substring_that_occurs_thrice_i/python'))

import pytest

from Solution2981_FindLongestSpecialSubstringThatOccursThriceI_Approach1 import Solution2981_FindLongestSpecialSubstringThatOccursThriceI_Approach1


def test_example1():
    assert Solution2981_FindLongestSpecialSubstringThatOccursThriceI_Approach1().maximumLength('aaaa') == 2


def test_example2():
    assert Solution2981_FindLongestSpecialSubstringThatOccursThriceI_Approach1().maximumLength('abcdef') == -1


def test_example3():
    assert Solution2981_FindLongestSpecialSubstringThatOccursThriceI_Approach1().maximumLength('abcaba') == 1
