import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2902_count_of_sub_multisets_with_bounded_sum/python'))

import pytest

from Solution2902_CountOfSubMultisetsWithBoundedSum import Solution2902_CountOfSubMultisetsWithBoundedSum


def test_example1():
    assert Solution2902_CountOfSubMultisetsWithBoundedSum().countSubMultisets([1, 2, 2, 3], 6, 6) == 1


def test_example2():
    assert Solution2902_CountOfSubMultisetsWithBoundedSum().countSubMultisets([2, 1, 4, 2, 7], 1, 5) == 7


def test_example3():
    assert Solution2902_CountOfSubMultisetsWithBoundedSum().countSubMultisets([1, 2, 1, 3, 5, 2], 3, 5) == 9
