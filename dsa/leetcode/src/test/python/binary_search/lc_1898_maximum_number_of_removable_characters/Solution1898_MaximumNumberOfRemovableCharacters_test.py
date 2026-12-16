import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_1898_maximum_number_of_removable_characters/python'))

import pytest

from Solution1898_MaximumNumberOfRemovableCharacters import Solution1898_MaximumNumberOfRemovableCharacters


def test_example1():
    assert Solution1898_MaximumNumberOfRemovableCharacters().maximumRemovals('abcacb', 'ab', [3, 1, 0]) == 2


def test_example2():
    assert Solution1898_MaximumNumberOfRemovableCharacters().maximumRemovals('abcbddddd', 'abcd', [3, 2, 1, 4, 5, 6]) == 1


def test_example3():
    assert Solution1898_MaximumNumberOfRemovableCharacters().maximumRemovals('abcab', 'abc', [0, 1, 2, 3, 4]) == 0
