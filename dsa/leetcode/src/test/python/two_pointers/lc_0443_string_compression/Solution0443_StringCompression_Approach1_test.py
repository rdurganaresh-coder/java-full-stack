import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0443_string_compression/python'))

import pytest

from Solution0443_StringCompression_Approach1 import Solution0443_StringCompression_Approach1


def test_example1():
    assert Solution0443_StringCompression_Approach1().compress(['a', 'a', 'b', 'b', 'c', 'c', 'c']) == 6


def test_example2():
    assert Solution0443_StringCompression_Approach1().compress(['a']) == 1


def test_example3():
    assert Solution0443_StringCompression_Approach1().compress(['a', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b']) == 4
