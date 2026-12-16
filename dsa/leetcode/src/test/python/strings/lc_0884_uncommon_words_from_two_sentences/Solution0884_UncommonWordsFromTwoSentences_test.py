import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0884_uncommon_words_from_two_sentences/python'))

import pytest

from Solution0884_UncommonWordsFromTwoSentences import Solution0884_UncommonWordsFromTwoSentences


def test_example1():
    assert sorted(map(repr, Solution0884_UncommonWordsFromTwoSentences().uncommonFromSentences('this apple is sweet', 'this apple is sour'))) == sorted(map(repr, ['sweet', 'sour']))


def test_example2():
    assert sorted(map(repr, Solution0884_UncommonWordsFromTwoSentences().uncommonFromSentences('apple apple', 'banana'))) == sorted(map(repr, ['banana']))
