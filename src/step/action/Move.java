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
 * Move action, agent can move up, down, left or right
 */
public class Move extends Action {
    int xDirection, yDirection;

    String direction;

    public Move(String direction, Agent agent) {
        this.agent = agent;
        this.direction = direction;
        this.xDirection = 0;
        this.yDirection = 0;
        switch (direction) {
            case "up" -> yDirection++;
            case "down" -> yDirection--;
            case "left" -> xDirection--;
            case "right" -> xDirection++;
            default -> System.out.println("Invalid direction String");
        }
    }

    boolean checkPreCondition(Model model) {
        Predicate[] locationQuery = new Predicate[]{new Predicate("At", new Constant(agent.getName()),
                new VariableLocation("x", "y"))};
        Predicate[][] locationPredicate = model.ask(locationQuery);
        Location location = (Location) locationPredicate[0][0].getRelation().getParameterArr()[1];
        int currentX = location.getX();
        int currentY = location.getY();
        // by current configuration, no things can block the agent, so agent only can't move out of bound
        return ((currentX + xDirection) <= Environment.WIDTH) && ((currentX + xDirection) >= 0) &&
                ((currentY + yDirection) <= Environment.HEIGHT) && ((currentY + yDirection) >= 0);
    }


    public String makeAction(Environment environment) {
        Predicate[] locationQuery = new Predicate[]{new Predicate("At", new Constant(agent.getName()),
                new VariableLocation("x", "y"))};
        Predicate[][] locationPredicate = agent.ask(locationQuery);
        Location location = (Location) locationPredicate[0][0].getRelation().getParameterArr()[1];
        int currentX = location.getX();
        int currentY = location.getY();
        Predicate before = new Predicate("At", new Constant(agent.getName()), new Location(currentX, currentY));
        Predicate after = new Predicate("At", new Constant(agent.getName()), new Location(currentX + xDirection, currentY + yDirection));

        environment.getEnvModel().deletePredicate(before);
        agent.getBeliefBase().deletePredicate(before);

        environment.getEnvModel().addPredicate(after);
        agent.getBeliefBase().addPredicate(after);

        return "-" + before + "\n" + "+" + after;
    }

    @Override
    public String toString() {
        return agent.getName() + ": " + this.getClass().getSimpleName() + direction + ";";
    }
}
