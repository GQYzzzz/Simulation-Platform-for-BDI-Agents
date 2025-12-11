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
import step.plan.Plan;
import step.plan.SeekPlan;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Seek for a specific item
 */
public class SeekItem extends Goal {
    String item;

    public SeekItem(Agent agent, String item) {
        this.agent = agent;
        this.item = item;
        // goal condition is that the agent knows where is the item
        goalCondition = new Predicate[]{new Predicate("At", new Constant(item), new VariableLocation("x", "y"))};

        plans = new Plan[4];
    }

    @Override
    public Plan[] filterPlan() {
        plans[0] = new SeekPlan(agent, item, "seekUp");
        plans[1] = new SeekPlan(agent, item, "seekDown");
        plans[2] = new SeekPlan(agent, item, "seekLeft");
        plans[3] = new SeekPlan(agent, item, "seekRight");
        // a random walk to seek item
        List<Plan> planList = Arrays.asList(plans);
        Collections.shuffle(planList);
        plans = planList.toArray(plans);
        return super.filterPlan();
    }

    @Override
    public boolean goalAchieved(Model model) {
        Predicate[] query = new Predicate[]{new Predicate("At", new Constant(item), new VariableLocation("x", "y"))};
        // the SeekItem goal is achieved if agent knows the item in its belief base
        Predicate[][] queryResult = agent.ask(query);
        return queryResult != null;
    }

    @Override
    public String toString() {
        return agent.getName() + ": " + this.getClass().getSimpleName() + "item:" + item + ";";
    }
}
