import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2383_minimum_hours_of_training_to_win_a_competition/python'))

import pytest

from Solution2383_MinimumHoursOfTrainingToWinACompetition_Approach2 import Solution2383_MinimumHoursOfTrainingToWinACompetition_Approach2


def test_example1():
    assert Solution2383_MinimumHoursOfTrainingToWinACompetition_Approach2().minNumberOfHours(5, 3, [1, 4, 3, 2], [2, 6, 3, 1]) == 8


def test_example2():
    assert Solution2383_MinimumHoursOfTrainingToWinACompetition_Approach2().minNumberOfHours(2, 4, [1], [3]) == 0
