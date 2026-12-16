import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_2565_subsequence_with_the_minimum_score/python'))

import pytest

from Solution2565_SubsequenceWithTheMinimumScore import Solution2565_SubsequenceWithTheMinimumScore


def test_example1():
    assert Solution2565_SubsequenceWithTheMinimumScore().minimumScore('abacaba', 'bzaa') == 1


def test_example2():
    assert Solution2565_SubsequenceWithTheMinimumScore().minimumScore('cde', 'xyz') == 3
