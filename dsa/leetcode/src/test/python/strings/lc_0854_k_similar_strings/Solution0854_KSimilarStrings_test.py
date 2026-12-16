import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0854_k_similar_strings/python'))

import pytest

from Solution0854_KSimilarStrings import Solution0854_KSimilarStrings


def test_example1():
    assert Solution0854_KSimilarStrings().kSimilarity('ab', 'ba') == 1


def test_example2():
    assert Solution0854_KSimilarStrings().kSimilarity('abc', 'bca') == 2
