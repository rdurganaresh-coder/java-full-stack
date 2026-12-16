import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2685_count_the_number_of_complete_components/python'))

import pytest

from Solution2685_CountTheNumberOfCompleteComponents_Approach1 import Solution2685_CountTheNumberOfCompleteComponents_Approach1


def test_example1():
    assert Solution2685_CountTheNumberOfCompleteComponents_Approach1().countCompleteComponents(6, [[0, 1], [0, 2], [1, 2], [3, 4]]) == 3


def test_example2():
    assert Solution2685_CountTheNumberOfCompleteComponents_Approach1().countCompleteComponents(6, [[0, 1], [0, 2], [1, 2], [3, 4], [3, 5]]) == 1
