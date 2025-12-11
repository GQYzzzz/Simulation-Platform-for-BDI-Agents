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
import step.goal.MoveToLocation;

public class MoveToLocationPlan extends Plan {
    int destinationX, destinationY;

    public MoveToLocationPlan(Agent agent, String strategy, int destinationX, int destinationY) {
        this.strategy = strategy;
        this.destinationX = destinationX;
        this.destinationY = destinationY;
        this.agent = agent;

        planBody = new Step[]{new Move(strategy, agent), new MoveToLocation(agent, destinationX, destinationY)};
    }

    @Override
    public boolean checkPreCondition() {
        // query about agent location
        Predicate[] locationQuery = new Predicate[]{new Predicate("At", new Constant(agent.getName()),
                new VariableLocation("x", "y"))};
        Predicate[][] locationPredicate = agent.ask(locationQuery);
        Location location = (Location) locationPredicate[0][0].getRelation().getParameterArr()[1];
        int currentX = location.getX();
        int currentY = location.getY();

        return switch (strategy) {
            case "up" -> ((currentY + 1) <= Environment.HEIGHT);
            case "down" -> ((currentY - 1) >= 0);
            case "left" -> ((currentX - 1) >= 0);
            case "right" -> ((currentY + 1) <= Environment.WIDTH);
            default ->
                    throw new RuntimeException("direction have invalid name\n exception happened in MoveToLocationPlan class");
        };
    }
}
