import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2023_number_of_pairs_of_strings_with_concatenation_equal_to_target/python'))

import pytest

from Solution2023_NumberOfPairsOfStringsWithConcatenationEqualToTarget import Solution2023_NumberOfPairsOfStringsWithConcatenationEqualToTarget


def test_example1():
    assert Solution2023_NumberOfPairsOfStringsWithConcatenationEqualToTarget().numOfPairs(['777', '7', '77', '77'], '7777') == 4


def test_example2():
    assert Solution2023_NumberOfPairsOfStringsWithConcatenationEqualToTarget().numOfPairs(['123', '4', '12', '34'], '1234') == 2


def test_example3():
    assert Solution2023_NumberOfPairsOfStringsWithConcatenationEqualToTarget().numOfPairs(['1', '1', '1'], '11') == 6
