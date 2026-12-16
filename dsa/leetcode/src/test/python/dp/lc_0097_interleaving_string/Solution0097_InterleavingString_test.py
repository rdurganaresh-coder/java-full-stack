import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0097_interleaving_string/python'))

import pytest

from Solution0097_InterleavingString import Solution0097_InterleavingString


def test_example1():
    assert Solution0097_InterleavingString().isInterleave('aabcc', 'dbbca', 'aadbbcbcac') == True


def test_example2():
    assert Solution0097_InterleavingString().isInterleave('aabcc', 'dbbca', 'aadbbbaccc') == False


def test_example3():
    assert Solution0097_InterleavingString().isInterleave('', '', '') == True
