import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_0394_decode_string/python'))

import pytest

from Solution0394_DecodeString_Approach1 import Solution0394_DecodeString_Approach1


def test_example1():
    assert Solution0394_DecodeString_Approach1().decodeString('3[a]2[bc]') == 'aaabcbc'


def test_example2():
    assert Solution0394_DecodeString_Approach1().decodeString('3[a2[c]]') == 'accaccacc'


def test_example3():
    assert Solution0394_DecodeString_Approach1().decodeString('2[abc]3[cd]ef') == 'abcabccdcdcdef'
