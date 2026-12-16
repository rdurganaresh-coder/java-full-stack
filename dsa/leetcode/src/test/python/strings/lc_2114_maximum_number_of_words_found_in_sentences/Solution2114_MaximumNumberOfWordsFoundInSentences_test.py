import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2114_maximum_number_of_words_found_in_sentences/python'))

import pytest

from Solution2114_MaximumNumberOfWordsFoundInSentences import Solution2114_MaximumNumberOfWordsFoundInSentences


def test_example1():
    assert Solution2114_MaximumNumberOfWordsFoundInSentences().mostWordsFound(['alice and bob love leetcode', 'i think so too', 'this is great thanks very much']) == 6


def test_example2():
    assert Solution2114_MaximumNumberOfWordsFoundInSentences().mostWordsFound(['please wait', 'continue to fight', 'continue to win']) == 3
