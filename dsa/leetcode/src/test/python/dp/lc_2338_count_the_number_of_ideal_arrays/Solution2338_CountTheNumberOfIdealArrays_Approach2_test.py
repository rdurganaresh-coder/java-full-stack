import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2338_count_the_number_of_ideal_arrays/python'))

import pytest

from Solution2338_CountTheNumberOfIdealArrays_Approach2 import Solution2338_CountTheNumberOfIdealArrays_Approach2


def test_example1():
    assert Solution2338_CountTheNumberOfIdealArrays_Approach2().idealArrays(2, 5) == 10


def test_example2():
    assert Solution2338_CountTheNumberOfIdealArrays_Approach2().idealArrays(5, 3) == 11
