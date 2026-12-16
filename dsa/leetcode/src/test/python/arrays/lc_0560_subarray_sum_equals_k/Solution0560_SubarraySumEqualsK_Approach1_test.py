import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0560_subarray_sum_equals_k/python'))

import pytest

from Solution0560_SubarraySumEqualsK_Approach1 import Solution0560_SubarraySumEqualsK_Approach1


def test_example1():
    assert Solution0560_SubarraySumEqualsK_Approach1().subarraySum([1, 1, 1], 2) == 2


def test_example2():
    assert Solution0560_SubarraySumEqualsK_Approach1().subarraySum([1, 2, 3], 3) == 2
