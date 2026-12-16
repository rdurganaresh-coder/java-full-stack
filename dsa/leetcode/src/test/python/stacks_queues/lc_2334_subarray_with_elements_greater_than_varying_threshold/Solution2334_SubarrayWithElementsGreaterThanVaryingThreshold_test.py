import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_2334_subarray_with_elements_greater_than_varying_threshold/python'))

import pytest

from Solution2334_SubarrayWithElementsGreaterThanVaryingThreshold import Solution2334_SubarrayWithElementsGreaterThanVaryingThreshold


def test_example1():
    assert Solution2334_SubarrayWithElementsGreaterThanVaryingThreshold().validSubarraySize([1, 3, 4, 3, 1], 6) == 3


def test_example2():
    assert Solution2334_SubarrayWithElementsGreaterThanVaryingThreshold().validSubarraySize([6, 5, 6, 5, 8], 7) == 1
