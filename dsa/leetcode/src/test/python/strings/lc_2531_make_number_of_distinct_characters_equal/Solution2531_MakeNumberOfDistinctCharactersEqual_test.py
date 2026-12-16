import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2531_make_number_of_distinct_characters_equal/python'))

import pytest

from Solution2531_MakeNumberOfDistinctCharactersEqual import Solution2531_MakeNumberOfDistinctCharactersEqual


def test_example1():
    assert Solution2531_MakeNumberOfDistinctCharactersEqual().isItPossible('ac', 'b') == False


def test_example2():
    assert Solution2531_MakeNumberOfDistinctCharactersEqual().isItPossible('abcc', 'aab') == True


def test_example3():
    assert Solution2531_MakeNumberOfDistinctCharactersEqual().isItPossible('abcde', 'fghij') == True
