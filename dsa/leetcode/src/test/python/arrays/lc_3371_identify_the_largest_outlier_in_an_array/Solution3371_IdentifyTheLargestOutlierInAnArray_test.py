import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3371_identify_the_largest_outlier_in_an_array/python'))

import pytest

from Solution3371_IdentifyTheLargestOutlierInAnArray import Solution3371_IdentifyTheLargestOutlierInAnArray


def test_example1():
    assert Solution3371_IdentifyTheLargestOutlierInAnArray().getLargestOutlier([2, 3, 5, 10]) == 10


def test_example2():
    assert Solution3371_IdentifyTheLargestOutlierInAnArray().getLargestOutlier([-2, -1, -3, -6, 4]) == 4


def test_example3():
    assert Solution3371_IdentifyTheLargestOutlierInAnArray().getLargestOutlier([1, 1, 1, 1, 1, 5, 5]) == 5
