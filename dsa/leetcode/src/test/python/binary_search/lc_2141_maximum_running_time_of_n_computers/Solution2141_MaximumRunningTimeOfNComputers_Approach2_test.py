import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_2141_maximum_running_time_of_n_computers/python'))

import pytest

from Solution2141_MaximumRunningTimeOfNComputers_Approach2 import Solution2141_MaximumRunningTimeOfNComputers_Approach2


def test_example1():
    assert Solution2141_MaximumRunningTimeOfNComputers_Approach2().maxRunTime(2, [3, 3, 3]) == 4


def test_example2():
    assert Solution2141_MaximumRunningTimeOfNComputers_Approach2().maxRunTime(2, [1, 1, 1, 1]) == 2
