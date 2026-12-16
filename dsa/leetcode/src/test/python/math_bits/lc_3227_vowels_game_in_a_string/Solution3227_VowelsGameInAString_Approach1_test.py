import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3227_vowels_game_in_a_string/python'))

import pytest

from Solution3227_VowelsGameInAString_Approach1 import Solution3227_VowelsGameInAString_Approach1


def test_example1():
    assert Solution3227_VowelsGameInAString_Approach1().doesAliceWin('leetcoder') == True


def test_example2():
    assert Solution3227_VowelsGameInAString_Approach1().doesAliceWin('bbcd') == False
