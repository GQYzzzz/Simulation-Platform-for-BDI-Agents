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

import agent.Agent;
import env.Environment;
import fol.*;

/**
 * Pick up an item from the agent's location
 */
public class PickUp extends Action {
    String item;

    public PickUp(Agent agent, String item) {
        this.agent = agent;
        this.item = item;
        if (item.equals("wood"))
            this.item = "tree";
    }

    @Override
    boolean checkPreCondition(Model model) {
        int agentX, agentY;
        // query about agent's current location
        Predicate[] locationQuery = new Predicate[]{new Predicate("At", new Constant(agent.getName()),
                new VariableLocation("x", "y"))};
        Predicate[][] locationPredicate = model.ask(locationQuery);
        Location location = (Location) locationPredicate[0][0].getRelation().getParameterArr()[1];
        agentX = location.getX();
        agentY = location.getY();
        // query about weather the item is at the same location with the agent
        Predicate[] itemQuery = new Predicate[]{new Predicate("At", new Constant(item), new Location(agentX, agentY))};
        Predicate[][] itemPredicate = model.ask(itemQuery);
        return itemPredicate != null;
    }

    @Override
    public String makeAction(Environment environment) {
        int agentX, agentY;
        // query about agent's current location
        Predicate[] locationQuery = new Predicate[]{new Predicate("At", new Constant(agent.getName()),
                new VariableLocation("x", "y"))};
        Predicate[][] locationPredicate = environment.getEnvModel().ask(locationQuery);
        Location location = (Location) locationPredicate[0][0].getRelation().getParameterArr()[1];
        agentX = location.getX();
        agentY = location.getY();
        Predicate deletion = new Predicate("At", new Constant(item), new Location(agentX, agentY));
        Predicate addition;
        if (item.equals("tree"))
            addition = new Predicate("Have", new Constant(agent.getName()), new Constant("wood"));
        else
            addition = new Predicate("Have", new Constant(agent.getName()), new Constant(item));


        // delete and make addition to both environment and agent's model
        environment.getEnvModel().deletePredicate(deletion);
        agent.getBeliefBase().deletePredicate(deletion);

        environment.getEnvModel().addPredicate(addition);
        agent.getBeliefBase().addPredicate(addition);

        return "-" + deletion;
    }

    @Override
    public String toString() {
        return agent.getName() + ": " + this.getClass().getSimpleName() + "item:" + item + ";";
    }
}
