import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2960_count_tested_devices_after_test_operations/python'))

import pytest

from Solution2960_CountTestedDevicesAfterTestOperations_Approach2 import Solution2960_CountTestedDevicesAfterTestOperations_Approach2


def test_example1():
    assert Solution2960_CountTestedDevicesAfterTestOperations_Approach2().countTestedDevices([1, 1, 2, 1, 3]) == 3


def test_example2():
    assert Solution2960_CountTestedDevicesAfterTestOperations_Approach2().countTestedDevices([0, 1, 2]) == 2
