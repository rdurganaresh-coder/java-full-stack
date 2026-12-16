import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_3121_count_the_number_of_special_characters_ii/python'))

import pytest

from Solution3121_CountTheNumberOfSpecialCharactersIi_Approach1 import Solution3121_CountTheNumberOfSpecialCharactersIi_Approach1


def test_example1():
    assert Solution3121_CountTheNumberOfSpecialCharactersIi_Approach1().numberOfSpecialChars('aaAbcBC') == 3


def test_example2():
    assert Solution3121_CountTheNumberOfSpecialCharactersIi_Approach1().numberOfSpecialChars('abc') == 0


def test_example3():
    assert Solution3121_CountTheNumberOfSpecialCharactersIi_Approach1().numberOfSpecialChars('AbBCab') == 0
