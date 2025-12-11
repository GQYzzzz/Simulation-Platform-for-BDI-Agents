/*
 *     furp-23-smr
 *     Copyright (C) 2023  Bokai Zhang, Guanghao Xu, Qianyun Gong, Yifan Yu, Zhongyang Hua
 *     University of Nottingham Ningbo China
 *     Email: ssybz2@nottingham.edu.cn (Bokai Zhang)
 *
 *     This program is free software: you can redistribute it and/or modify
 *     it under the terms of the GNU General Public License as published by
 *     the Free Software Foundation, either version 3 of the License, or
 *     (at your option) any later version.
 *
 *     This program is distributed in the hope that it will be useful,
 *     but WITHOUT ANY WARRANTY; without even the implied warranty of
 *     MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 *     GNU General Public License for more details.
 *
 *     You should have received a copy of the GNU General Public License
 *     along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package agent;

import fol.Model;
import step.Step;
import step.goal.Goal;

/**
 * A data struct contains one Goal and the goal's applied planSize
 * Used to keep track of a goal's executing status
 */
class CurrentGoal {
    Goal currentGoal;
    /**
     * denote the plan size left to complete the execution of currentGoal
     */
    int planSize;

    /**
     * @param currentGoal The Given goal
     * @param planBody    The applied planBody, the constructor will set the planSize based on the length of the plan
     */
    public CurrentGoal(Goal currentGoal, Step[] planBody) {
        this.currentGoal = currentGoal;
        this.planSize = planBody.length;
    }

    /**
     * The planSize can decrement when complete a sub-goal or an action in this currentGoal's applied plan
     */
    public void decrementPlanSize() {
        this.planSize--;
    }

    /**
     * when current goal's left plan size is 0, i.e., when all things have been done to achieve this goal
     * we need to inspect it have achieved its goal condition not
     */
    public boolean noStepToExecute() {
        return planSize == 0;
    }

    public boolean achievedCurrentGoal(Model model) {
        return currentGoal.goalAchieved(model);
    }
}
