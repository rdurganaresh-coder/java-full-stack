import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2047_number_of_valid_words_in_a_sentence/python'))

import pytest

from Solution2047_NumberOfValidWordsInASentence import Solution2047_NumberOfValidWordsInASentence


def test_example1():
    assert Solution2047_NumberOfValidWordsInASentence().countValidWords('cat and  dog') == 3


def test_example2():
    assert Solution2047_NumberOfValidWordsInASentence().countValidWords('!this  1-s b8d!') == 0


def test_example3():
    assert Solution2047_NumberOfValidWordsInASentence().countValidWords('alice and  bob are playing stone-game10') == 5
