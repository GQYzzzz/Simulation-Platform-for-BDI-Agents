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
import step.plan.FetchPlan;
import step.plan.Plan;

/**
 * Fetch an item from the environment
 */
public class Fetch extends Goal {

    String item;

    public Fetch(Agent agent, String item) {
        this.agent = agent;
        if (item.equals("wood"))
            this.item = "tree";
        else
            this.item = item;
        plans = new Plan[1];
    }

    @Override
    public Plan[] filterPlan() {
        plans[0] = new FetchPlan(agent, item);
        return super.filterPlan();
    }

    @Override
    public boolean goalAchieved(Model model) {
        Predicate[] query;
        if (this.item.equals("tree"))
            query = new Predicate[]{new Predicate("Have", new Constant(agent.getName()), new Constant("wood"))};
        else
            query = new Predicate[]{new Predicate("Have", new Constant(agent.getName()), new Constant(item))};
        Predicate[][] queryResult = model.ask(query);
        return queryResult != null;
    }

    @Override
    public String toString() {
        return agent.getName() + ": " + this.getClass().getSimpleName() + "item:" + item + ";";
    }
}
