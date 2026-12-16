import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_1079_letter_tile_possibilities/python'))

import pytest

from Solution1079_LetterTilePossibilities_Approach1 import Solution1079_LetterTilePossibilities_Approach1


def test_example1():
    assert Solution1079_LetterTilePossibilities_Approach1().numTilePossibilities('AAB') == 8


def test_example2():
    assert Solution1079_LetterTilePossibilities_Approach1().numTilePossibilities('AAABBC') == 188


def test_example3():
    assert Solution1079_LetterTilePossibilities_Approach1().numTilePossibilities('V') == 1
