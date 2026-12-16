import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0720_longest_word_in_dictionary/python'))

import pytest

from Solution0720_LongestWordInDictionary_Approach1 import Solution0720_LongestWordInDictionary_Approach1


def test_example1():
    assert Solution0720_LongestWordInDictionary_Approach1().longestWord(['w', 'wo', 'wor', 'worl', 'world']) == 'world'


def test_example2():
    assert Solution0720_LongestWordInDictionary_Approach1().longestWord(['a', 'banana', 'app', 'appl', 'ap', 'apply', 'apple']) == 'apple'
