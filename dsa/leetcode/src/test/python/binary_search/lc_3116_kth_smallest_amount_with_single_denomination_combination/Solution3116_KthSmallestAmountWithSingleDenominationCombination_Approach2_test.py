import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_3116_kth_smallest_amount_with_single_denomination_combination/python'))

import pytest

from Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach2 import Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach2


def test_example1():
    assert Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach2().findKthSmallest([3, 6, 9], 3) == 9


def test_example2():
    assert Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach2().findKthSmallest([5, 2], 7) == 12
