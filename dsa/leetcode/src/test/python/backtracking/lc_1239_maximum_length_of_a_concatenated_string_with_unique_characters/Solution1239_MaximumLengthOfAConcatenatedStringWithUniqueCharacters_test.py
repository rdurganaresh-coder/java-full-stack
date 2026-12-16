import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_1239_maximum_length_of_a_concatenated_string_with_unique_characters/python'))

import pytest

from Solution1239_MaximumLengthOfAConcatenatedStringWithUniqueCharacters import Solution1239_MaximumLengthOfAConcatenatedStringWithUniqueCharacters


def test_example1():
    assert Solution1239_MaximumLengthOfAConcatenatedStringWithUniqueCharacters().maxLength(['un', 'iq', 'ue']) == 4


def test_example2():
    assert Solution1239_MaximumLengthOfAConcatenatedStringWithUniqueCharacters().maxLength(['cha', 'r', 'act', 'ers']) == 6


def test_example3():
    assert Solution1239_MaximumLengthOfAConcatenatedStringWithUniqueCharacters().maxLength(['abcdefghijklmnopqrstuvwxyz']) == 26
