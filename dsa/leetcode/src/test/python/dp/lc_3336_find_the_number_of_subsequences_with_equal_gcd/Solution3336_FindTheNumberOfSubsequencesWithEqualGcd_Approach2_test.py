import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3336_find_the_number_of_subsequences_with_equal_gcd/python'))

import pytest

from Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach2 import Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach2


def test_example1():
    assert Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach2().subsequencePairCount([1, 2, 3, 4]) == 10


def test_example2():
    assert Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach2().subsequencePairCount([10, 20, 30]) == 2


def test_example3():
    assert Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach2().subsequencePairCount([1, 1, 1, 1]) == 50
