import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0472_concatenated_words/python'))

import pytest

from Solution0472_ConcatenatedWords import Solution0472_ConcatenatedWords


def test_example1():
    assert Solution0472_ConcatenatedWords().findAllConcatenatedWordsInADict(['cat', 'cats', 'catsdogcats', 'dog', 'dogcatsdog', 'hippopotamuses', 'rat', 'ratcatdogcat']) == ['catsdogcats', 'dogcatsdog', 'ratcatdogcat']


def test_example2():
    assert Solution0472_ConcatenatedWords().findAllConcatenatedWordsInADict(['cat', 'dog', 'catdog']) == ['catdog']
