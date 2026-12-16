import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_1156_swap_for_longest_repeated_character_substring/python'))

import pytest

from Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach3 import Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach3


def test_example1():
    assert Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach3().maxRepOpt1('ababa') == 3


def test_example2():
    assert Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach3().maxRepOpt1('aaabaaa') == 6


def test_example3():
    assert Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach3().maxRepOpt1('aaaaa') == 5
