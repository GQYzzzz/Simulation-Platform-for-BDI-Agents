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
import env.Environment;
import fol.Constant;
import fol.Location;
import fol.Predicate;
import fol.VariableLocation;
import step.Step;
import step.action.Move;
import step.goal.SeekItem;

public class SeekPlan extends Plan {
    /**
     * a seekPlan have 4 different instances, i.e., seek in 4 different directions until the item is being sensed by the agent
     */
    public SeekPlan(Agent agent, String item, String strategy) {
        this.agent = agent;
        this.item = item;
        this.strategy = strategy;
        switch (strategy) {
            case "seekUp" -> planBody = new Step[]{new Move("up", agent), new SeekItem(agent, item)};
            case "seekDown" -> planBody = new Step[]{new Move("down", agent), new SeekItem(agent, item)};
            case "seekLeft" -> planBody = new Step[]{new Move("left", agent), new SeekItem(agent, item)};
            case "seekRight" -> planBody = new Step[]{new Move("right", agent), new SeekItem(agent, item)};
            default ->
                    throw new RuntimeException("direction have invalid name\n exception happened in MoveToLocationPlan class");
        }
    }

    @Override
    public boolean checkPreCondition() {
        // similar idea like MoveToLocation Plan
        // query about agent location
        Predicate[] locationQuery = new Predicate[]{new Predicate("At", new Constant(agent.getName()),
                new VariableLocation("x", "y"))};
        Predicate[][] locationPredicate = agent.ask(locationQuery);
        Location location = (Location) locationPredicate[0][0].getRelation().getParameterArr()[1];
        int currentX = location.getX();
        int currentY = location.getY();

        return switch (strategy) {
            case "seekUp" -> ((currentY + 1) <= Environment.HEIGHT);
            case "seekDown" -> ((currentY - 1) >= 0);
            case "seekLeft" -> ((currentX - 1) >= 0);
            case "seekRight" -> ((currentY + 1) <= Environment.WIDTH);
            default -> throw new RuntimeException("direction have invalid name\n exception happened in SeekPlan class");
        };
    }
}