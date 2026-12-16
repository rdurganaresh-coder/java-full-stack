import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0820_short_encoding_of_words/python'))

import pytest

from Solution0820_ShortEncodingOfWords_Approach2 import Solution0820_ShortEncodingOfWords_Approach2


def test_example1():
    assert Solution0820_ShortEncodingOfWords_Approach2().minimumLengthEncoding(['time', 'me', 'bell']) == 10


def test_example2():
    assert Solution0820_ShortEncodingOfWords_Approach2().minimumLengthEncoding(['t']) == 2
