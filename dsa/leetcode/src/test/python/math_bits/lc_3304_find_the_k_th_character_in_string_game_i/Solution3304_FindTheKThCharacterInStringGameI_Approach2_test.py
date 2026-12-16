import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3304_find_the_k_th_character_in_string_game_i/python'))

import pytest

from Solution3304_FindTheKThCharacterInStringGameI_Approach2 import Solution3304_FindTheKThCharacterInStringGameI_Approach2


def test_example1():
    assert Solution3304_FindTheKThCharacterInStringGameI_Approach2().kthCharacter(5) == 'b'


def test_example2():
    assert Solution3304_FindTheKThCharacterInStringGameI_Approach2().kthCharacter(10) == 'c'
