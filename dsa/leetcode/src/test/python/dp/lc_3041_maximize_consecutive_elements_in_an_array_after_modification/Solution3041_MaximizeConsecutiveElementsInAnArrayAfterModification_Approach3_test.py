import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3041_maximize_consecutive_elements_in_an_array_after_modification/python'))

import pytest

from Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach3 import Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach3


def test_example1():
    assert Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach3().maxSelectedElements([2, 1, 5, 1, 1]) == 3


def test_example2():
    assert Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach3().maxSelectedElements([1, 4, 7, 10]) == 1
