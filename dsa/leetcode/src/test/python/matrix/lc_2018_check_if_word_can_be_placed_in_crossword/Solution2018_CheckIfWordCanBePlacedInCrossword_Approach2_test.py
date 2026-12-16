import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_2018_check_if_word_can_be_placed_in_crossword/python'))

import pytest

from Solution2018_CheckIfWordCanBePlacedInCrossword_Approach2 import Solution2018_CheckIfWordCanBePlacedInCrossword_Approach2


def test_example1():
    assert Solution2018_CheckIfWordCanBePlacedInCrossword_Approach2().placeWordInCrossword([['#', ' ', '#'], [' ', ' ', '#'], ['#', 'c', ' ']], 'abc') == True


def test_example2():
    assert Solution2018_CheckIfWordCanBePlacedInCrossword_Approach2().placeWordInCrossword([[' ', '#', 'a'], [' ', '#', 'c'], [' ', '#', 'a']], 'ac') == False


def test_example3():
    assert Solution2018_CheckIfWordCanBePlacedInCrossword_Approach2().placeWordInCrossword([['#', ' ', '#'], [' ', ' ', '#'], ['#', ' ', 'c']], 'ca') == True
