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

import agent.Agent;
import fol.Constant;
import fol.Model;
import fol.Predicate;
import fol.VariableLocation;
import step.plan.MoveToItemPlan;
import step.plan.Plan;

/**
 * Move to the location of the specific item
 */
public class MoveToItem extends Goal {
    String item;

    public MoveToItem(Agent agent, String item) {
        this.agent = agent;
        this.item = item;
        plans = new Plan[2];
    }

    @Override
    public Plan[] filterPlan() {
        plans[0] = new MoveToItemPlan(agent, item, "seekFirst");
        plans[1] = new MoveToItemPlan(agent, item, "goDirectly");
        return super.filterPlan();
    }

    @Override
    public boolean goalAchieved(Model model) {
        Predicate[] query = new Predicate[]{new Predicate("At", new Constant(item), new VariableLocation("x", "y")),
                new Predicate("At", new Constant(agent.getName()), new VariableLocation("x", "y"))};
        Predicate[][] queryResult = model.ask(query);
        return queryResult != null;
    }

    @Override
    public String toString() {
        return agent.getName() + ": " + this.getClass().getSimpleName() + "item:" + item + ";";
    }
}
