import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0809_expressive_words/python'))

import pytest

from Solution0809_ExpressiveWords import Solution0809_ExpressiveWords


def test_example1():
    assert Solution0809_ExpressiveWords().expressiveWords('heeellooo', ['hello', 'hi', 'helo']) == 1


def test_example2():
    assert Solution0809_ExpressiveWords().expressiveWords('zzzzzyyyyy', ['zzyy', 'zy', 'zyy']) == 3
