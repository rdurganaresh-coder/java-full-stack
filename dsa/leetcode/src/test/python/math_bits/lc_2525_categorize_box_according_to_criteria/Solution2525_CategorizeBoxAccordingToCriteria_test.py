import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2525_categorize_box_according_to_criteria/python'))

import pytest

from Solution2525_CategorizeBoxAccordingToCriteria import Solution2525_CategorizeBoxAccordingToCriteria


def test_example1():
    assert Solution2525_CategorizeBoxAccordingToCriteria().categorizeBox(1000, 35, 700, 300) == 'Heavy'


def test_example2():
    assert Solution2525_CategorizeBoxAccordingToCriteria().categorizeBox(200, 50, 800, 50) == 'Neither'
