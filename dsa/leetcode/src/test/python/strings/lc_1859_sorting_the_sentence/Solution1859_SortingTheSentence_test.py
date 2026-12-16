import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1859_sorting_the_sentence/python'))

import pytest

from Solution1859_SortingTheSentence import Solution1859_SortingTheSentence


def test_example1():
    assert Solution1859_SortingTheSentence().sortSentence('is2 sentence4 This1 a3') == 'This is a sentence'


def test_example2():
    assert Solution1859_SortingTheSentence().sortSentence('Myself2 Me1 I4 and3') == 'Me Myself and I'
