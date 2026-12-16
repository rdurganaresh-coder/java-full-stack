import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2255_count_prefixes_of_a_given_string/python'))

import pytest

from Solution2255_CountPrefixesOfAGivenString import Solution2255_CountPrefixesOfAGivenString


def test_example1():
    assert Solution2255_CountPrefixesOfAGivenString().countPrefixes(['a', 'b', 'c', 'ab', 'bc', 'abc'], 'abc') == 3


def test_example2():
    assert Solution2255_CountPrefixesOfAGivenString().countPrefixes(['a', 'a'], 'aa') == 2
