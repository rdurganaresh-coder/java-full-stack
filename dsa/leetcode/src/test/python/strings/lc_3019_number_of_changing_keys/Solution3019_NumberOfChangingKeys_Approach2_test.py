import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_3019_number_of_changing_keys/python'))

import pytest

from Solution3019_NumberOfChangingKeys_Approach2 import Solution3019_NumberOfChangingKeys_Approach2


def test_example1():
    assert Solution3019_NumberOfChangingKeys_Approach2().countKeyChanges('aAbBcC') == 2


def test_example2():
    assert Solution3019_NumberOfChangingKeys_Approach2().countKeyChanges('AaAaAaaA') == 0
