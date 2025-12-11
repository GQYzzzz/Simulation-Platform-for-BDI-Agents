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

package step.plan;

import agent.Agent;
import fol.Constant;
import fol.Location;
import fol.Predicate;
import fol.VariableLocation;
import step.Step;
import step.goal.MoveToItem;
import step.goal.MoveToLocation;
import step.goal.SeekItem;

public class MoveToItemPlan extends Plan {
    public MoveToItemPlan(Agent agent, String item, String strategy) {
        this.agent = agent;
        this.item = item;
        this.strategy = strategy;
        // query about the item's location
        int itemX, itemY;
        Predicate[] locationQuery = new Predicate[]{new Predicate("At", new Constant(item),
                new VariableLocation("x", "y"))};
        Predicate[][] locationPredicate = agent.ask(locationQuery);
        if (locationPredicate == null) {
            // just set the location the agent that will go to maxValue, it is a false plan anyway :)
            itemX = Integer.MAX_VALUE;
            itemY = Integer.MAX_VALUE;
        } else {
            Location location = (Location) locationPredicate[0][0].getRelation().getParameterArr()[1];
            itemX = location.getX();
            itemY = location.getY();
        }

        if (strategy.equals("seekFirst"))
            planBody = new Step[]{new SeekItem(agent, item), new MoveToItem(agent, item)};
        else // strategy is "knownLocation"
            planBody = new Step[]{new MoveToLocation(agent, itemX, itemY)};
    }

    @Override
    public boolean checkPreCondition() {
        // if agent knows location, it does not need to seek, else, it needs to seek first
        Predicate[] locationQuery = new Predicate[]{new Predicate("At", new Constant(item),
                new VariableLocation("x", "y"))};
        Predicate[][] locationPredicate = agent.ask(locationQuery);
        return strategy.equals("seekFirst") == (locationPredicate == null);
    }
}
