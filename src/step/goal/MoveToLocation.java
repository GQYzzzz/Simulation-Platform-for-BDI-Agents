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
import fol.*;
import step.plan.MoveToLocationPlan;
import step.plan.Plan;

import java.util.ArrayList;

/**
 * Move to a specific location
 */
public class MoveToLocation extends Goal {

    int goalX, goalY;

    public MoveToLocation(Agent agent, int x, int y) {
        this.agent = agent;
        goalX = x;
        goalY = y;
        goalCondition = new Predicate[]{new Predicate("At", new Constant(agent.getName()), new Location(x, y))};
    }

    /**
     * Rewrite filterPlan for MoveToLocation goal, make the returned valid plans array be ordered.
     * The order follows the max absolute value of Manhattan distance <p>
     * e.g., now at (0, 0), goal location at (2, -1) the order is as follows: up, left, right, down
     */
    @Override
    public Plan[] filterPlan() {
        Plan up = new MoveToLocationPlan(agent, "up", goalX, goalY);
        Plan down = new MoveToLocationPlan(agent, "down", goalX, goalY);
        Plan left = new MoveToLocationPlan(agent, "left", goalX, goalY);
        Plan right = new MoveToLocationPlan(agent, "right", goalX, goalY);
        Plan[] orderedPlans = new Plan[4];
        // query about agent's location
        Predicate[] locationQuery = new Predicate[]{new Predicate("At", new Constant(agent.getName()),
                new VariableLocation("x", "y"))};
        Predicate[][] locationPredicate = agent.ask(locationQuery);
        Location location = (Location) locationPredicate[0][0].getRelation().getParameterArr()[1];
        int currentX = location.getX();
        int currentY = location.getY();

        // calculation Manhattan distance
        int manhattanX = this.goalX - currentX;
        int manhattanY = this.goalY - currentY;

        // order by Manhattan distance
        if (Math.abs(manhattanX) >= Math.abs(manhattanY)) {
            if (manhattanX >= 0) {
                orderedPlans[0] = right;
                orderedPlans[3] = left;
            } else {
                orderedPlans[0] = left;
                orderedPlans[3] = right;
            }
            if (manhattanY >= 0) {
                orderedPlans[1] = up;
                orderedPlans[2] = down;
            } else {
                orderedPlans[1] = down;
                orderedPlans[2] = up;
            }
        } else {
            if (manhattanX >= 0) {
                orderedPlans[1] = right;
                orderedPlans[2] = left;
            } else {
                orderedPlans[1] = left;
                orderedPlans[2] = right;
            }
            if (manhattanY >= 0) {
                orderedPlans[0] = up;
                orderedPlans[3] = down;
            } else {
                orderedPlans[0] = down;
                orderedPlans[3] = up;
            }
        }
        // filter all valid plans
        ArrayList<Plan> validPlans = new ArrayList<>();
        for (Plan orderedPlan : orderedPlans) {
            if (orderedPlan.checkPreCondition())
                validPlans.add(orderedPlan);
        }
        plans = new Plan[validPlans.size()];
        plans = validPlans.toArray(plans);

        return plans;
    }

    @Override
    public boolean goalAchieved(Model model) {
        // query about agent's location
        Predicate[] locationQuery = new Predicate[]{new Predicate("At", new Constant(agent.getName()),
                new VariableLocation("x", "y"))};
        Predicate[][] locationPredicate = agent.ask(locationQuery);
        Location location = (Location) locationPredicate[0][0].getRelation().getParameterArr()[1];
        int currentX = location.getX();
        int currentY = location.getY();
        return (currentX == goalX) && (currentY == goalY);
    }

    @Override
    public String toString() {
        return agent.getName() + ": " + this.getClass().getSimpleName() + "(" + goalX + ", " + goalY + ")" + ";";
    }
}