import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_2426_number_of_pairs_satisfying_inequality/python'))

import pytest

from Solution2426_NumberOfPairsSatisfyingInequality import Solution2426_NumberOfPairsSatisfyingInequality


def test_example1():
    assert Solution2426_NumberOfPairsSatisfyingInequality().numberOfPairs([3, 2, 5], [2, 2, 1], 1) == 3


def test_example2():
    assert Solution2426_NumberOfPairsSatisfyingInequality().numberOfPairs([3, -1], [-2, 2], -1) == 0
