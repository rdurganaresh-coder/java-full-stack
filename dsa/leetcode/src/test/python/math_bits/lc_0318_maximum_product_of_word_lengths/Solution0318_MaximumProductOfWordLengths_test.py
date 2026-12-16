import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0318_maximum_product_of_word_lengths/python'))

import pytest

from Solution0318_MaximumProductOfWordLengths import Solution0318_MaximumProductOfWordLengths


def test_example1():
    assert Solution0318_MaximumProductOfWordLengths().maxProduct(['abcw', 'baz', 'foo', 'bar', 'xtfn', 'abcdef']) == 16


def test_example2():
    assert Solution0318_MaximumProductOfWordLengths().maxProduct(['a', 'ab', 'abc', 'd', 'cd', 'bcd', 'abcd']) == 4


def test_example3():
    assert Solution0318_MaximumProductOfWordLengths().maxProduct(['a', 'aa', 'aaa', 'aaaa']) == 0
