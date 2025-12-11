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

package step.action;

import env.Environment;
import fol.Model;
import step.Step;

/**
 * Class extends from Step
 * inheritors are primitive actions
 */
public abstract class Action extends Step {

    /**
     * check pre-condition from agent's beliefBase
     */
    public boolean checkPreCondition() {
        return checkPreCondition(agent.getBeliefBase());
    }

    /**
     * check pre-condition from environment's model
     */
    public boolean checkPreCondition(Environment environment) {
        return checkPreCondition(environment.getEnvModel());
    }

    /**
     * helper method
     */
    abstract boolean checkPreCondition(Model model);

    /**
     * make action to the environment, i.e., change predicate in both agent and environemnt's model
     */
    public abstract String makeAction(Environment environment);

}
