import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3410_maximize_subarray_sum_after_removing_all_occurrences_of_one_el/python'))

import pytest

from Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach1 import Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach1


def test_example1():
    assert Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach1().maxSubarraySum([-3, 2, -2, -1, 3, -2, 3]) == 7


def test_example2():
    assert Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach1().maxSubarraySum([1, 2, 3, 4]) == 10
