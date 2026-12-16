import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3309_maximum_possible_number_by_binary_concatenation/python'))

import pytest

from Solution3309_MaximumPossibleNumberByBinaryConcatenation import Solution3309_MaximumPossibleNumberByBinaryConcatenation


def test_example1():
    assert Solution3309_MaximumPossibleNumberByBinaryConcatenation().maxGoodNumber([1, 2, 3]) == 30


def test_example2():
    assert Solution3309_MaximumPossibleNumberByBinaryConcatenation().maxGoodNumber([2, 8, 16]) == 1296
