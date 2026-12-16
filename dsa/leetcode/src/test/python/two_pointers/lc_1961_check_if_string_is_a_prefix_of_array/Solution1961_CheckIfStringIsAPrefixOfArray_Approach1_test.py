import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_1961_check_if_string_is_a_prefix_of_array/python'))

import pytest

from Solution1961_CheckIfStringIsAPrefixOfArray_Approach1 import Solution1961_CheckIfStringIsAPrefixOfArray_Approach1


def test_example1():
    assert Solution1961_CheckIfStringIsAPrefixOfArray_Approach1().isPrefixString('iloveleetcode', ['i', 'love', 'leetcode', 'apples']) == True


def test_example2():
    assert Solution1961_CheckIfStringIsAPrefixOfArray_Approach1().isPrefixString('iloveleetcode', ['apples', 'i', 'love', 'leetcode']) == False
