import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3509_maximum_product_of_subsequences_with_an_alternating_sum_equal/python'))

import pytest

from Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach2 import Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach2


def test_example1():
    assert Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach2().maxProduct([1, 2, 3], 2, 10) == 6


def test_example2():
    assert Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach2().maxProduct([0, 2, 3], -5, 12) == -1


def test_example3():
    assert Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach2().maxProduct([2, 2, 3, 3], 0, 9) == 9
