import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_3582_generate_tag_for_video_caption/python'))

import pytest

from Solution3582_GenerateTagForVideoCaption_Approach2 import Solution3582_GenerateTagForVideoCaption_Approach2


def test_example1():
    assert Solution3582_GenerateTagForVideoCaption_Approach2().generateTag('Leetcode daily streak achieved') == '#leetcodeDailyStreakAchieved'


def test_example2():
    assert Solution3582_GenerateTagForVideoCaption_Approach2().generateTag('can I Go There') == '#canIGoThere'


def test_example3():
    assert Solution3582_GenerateTagForVideoCaption_Approach2().generateTag('hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh') == '#hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh'
