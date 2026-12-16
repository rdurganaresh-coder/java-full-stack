import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3307_find_the_k_th_character_in_string_game_ii/python'))

import pytest

from Solution3307_FindTheKThCharacterInStringGameIi_Approach1 import Solution3307_FindTheKThCharacterInStringGameIi_Approach1


def test_example1():
    assert Solution3307_FindTheKThCharacterInStringGameIi_Approach1().kthCharacter(5, [0, 0, 0]) == 'a'


def test_example2():
    assert Solution3307_FindTheKThCharacterInStringGameIi_Approach1().kthCharacter(10, [0, 1, 0, 1]) == 'b'
