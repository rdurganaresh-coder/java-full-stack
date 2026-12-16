import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_2962_count_subarrays_where_max_element_appears_at_least_k_times/python'))

import pytest

from Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach3 import Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach3


def test_example1():
    assert Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach3().countSubarrays([1, 3, 2, 3, 3], 2) == 6


def test_example2():
    assert Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach3().countSubarrays([1, 4, 2, 1], 3) == 0
