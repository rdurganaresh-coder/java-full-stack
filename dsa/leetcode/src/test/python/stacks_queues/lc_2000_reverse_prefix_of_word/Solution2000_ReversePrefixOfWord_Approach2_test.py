import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_2000_reverse_prefix_of_word/python'))

import pytest

from Solution2000_ReversePrefixOfWord_Approach2 import Solution2000_ReversePrefixOfWord_Approach2


def test_example1():
    assert Solution2000_ReversePrefixOfWord_Approach2().reversePrefix('abcdefd', 'd') == 'dcbaefd'


def test_example2():
    assert Solution2000_ReversePrefixOfWord_Approach2().reversePrefix('xyxzxe', 'z') == 'zxyxxe'


def test_example3():
    assert Solution2000_ReversePrefixOfWord_Approach2().reversePrefix('abcd', 'z') == 'abcd'
