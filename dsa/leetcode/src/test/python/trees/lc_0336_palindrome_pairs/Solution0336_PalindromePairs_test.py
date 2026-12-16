import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0336_palindrome_pairs/python'))

import pytest

from Solution0336_PalindromePairs import Solution0336_PalindromePairs


def test_example1():
    assert Solution0336_PalindromePairs().palindromePairs(['abcd', 'dcba', 'lls', 's', 'sssll']) == [[0, 1], [1, 0], [3, 2], [2, 4]]


def test_example2():
    assert Solution0336_PalindromePairs().palindromePairs(['bat', 'tab', 'cat']) == [[0, 1], [1, 0]]


def test_example3():
    assert Solution0336_PalindromePairs().palindromePairs(['a', '']) == [[0, 1], [1, 0]]
