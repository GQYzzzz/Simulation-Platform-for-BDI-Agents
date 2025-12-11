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

package step.goal;

import fol.Model;
import fol.Predicate;
import step.Step;
import step.plan.Plan;

import java.util.ArrayList;

/**
 * a goal is an even or status that agent want to achieve,
 * it has many ways to achieve, therefore one goal may different plans to achieve it
 * <p>
 * e.g., you desire to watch a show on TV. There are 2 plans available;
 * first plan: use a remote control,
 * second plan: you come to the TV and manually switch to what ever you want with those tiny buttons
 * of course first plan seems more convenient, but there have times that your remoter hidden between the pillow and couch, so you have to choose the second plan
 */
public abstract class Goal extends Step {
    protected Plan[] plans;
    protected Predicate[] goalCondition;

    /**
     * filter all available plans in the goal, validate them then return plans that can be applied
     */
    public Plan[] filterPlan() {
        ArrayList<Plan> truePlans = new ArrayList<>();
        for (Plan plan : plans) {
            if (plan.checkPreCondition())
                truePlans.add(plan);
        }
        Plan[] p = new Plan[truePlans.size()];
        p = truePlans.toArray(p);
        return p;
    }

    /**
     * check whether the goal is accomplished in the given model
     */
    public abstract boolean goalAchieved(Model model);

    @Override
    public String toString() {
        return agent.getName() + ": " + this.getClass().getSimpleName() + ";";
    }
}
