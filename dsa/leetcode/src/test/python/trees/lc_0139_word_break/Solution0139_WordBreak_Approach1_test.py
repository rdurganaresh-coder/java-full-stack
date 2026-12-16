import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0139_word_break/python'))

import pytest

from Solution0139_WordBreak_Approach1 import Solution0139_WordBreak_Approach1


def test_example1():
    assert Solution0139_WordBreak_Approach1().wordBreak('leetcode', ['leet', 'code']) == True


def test_example2():
    assert Solution0139_WordBreak_Approach1().wordBreak('applepenapple', ['apple', 'pen']) == True


def test_example3():
    assert Solution0139_WordBreak_Approach1().wordBreak('catsandog', ['cats', 'dog', 'sand', 'and', 'cat']) == False
