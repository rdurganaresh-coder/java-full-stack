import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1147_longest_chunked_palindrome_decomposition/python'))

import pytest

from Solution1147_LongestChunkedPalindromeDecomposition import Solution1147_LongestChunkedPalindromeDecomposition


def test_example1():
    assert Solution1147_LongestChunkedPalindromeDecomposition().longestDecomposition('ghiabcdefhelloadamhelloabcdefghi') == 7


def test_example2():
    assert Solution1147_LongestChunkedPalindromeDecomposition().longestDecomposition('merchant') == 1


def test_example3():
    assert Solution1147_LongestChunkedPalindromeDecomposition().longestDecomposition('antaprezatepzapreanta') == 11
