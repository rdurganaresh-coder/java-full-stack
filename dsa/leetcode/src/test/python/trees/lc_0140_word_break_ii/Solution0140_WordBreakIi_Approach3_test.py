import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0140_word_break_ii/python'))

import pytest

from Solution0140_WordBreakIi_Approach3 import Solution0140_WordBreakIi_Approach3


def test_example1():
    assert sorted(map(repr, Solution0140_WordBreakIi_Approach3().wordBreak('catsanddog', ['cat', 'cats', 'and', 'sand', 'dog']))) == sorted(map(repr, ['cats and dog', 'cat sand dog']))


def test_example2():
    assert sorted(map(repr, Solution0140_WordBreakIi_Approach3().wordBreak('pineapplepenapple', ['apple', 'pen', 'applepen', 'pine', 'pineapple']))) == sorted(map(repr, ['pine apple pen apple', 'pineapple pen apple', 'pine applepen apple']))


def test_example3():
    assert sorted(map(repr, Solution0140_WordBreakIi_Approach3().wordBreak('catsandog', ['cats', 'dog', 'sand', 'and', 'cat']))) == sorted(map(repr, []))
