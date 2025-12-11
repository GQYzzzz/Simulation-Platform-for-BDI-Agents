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

package agent;

import env.Environment;
import fol.Constant;
import fol.Location;
import fol.Model;
import fol.Predicate;
import step.goal.Goal;
import step.goal.Manufacture;

/**
 * this class is for testing and demo
 */
public class Main {
    public static void main(String[] args) {
        FIFOAgent agent = new FIFOAgent("Bob");
//        RRAgent agent = new RRAgent("Bob");
        // for testing purpose, set the env model and agent's beliefBase the same
        Model env = agent.getBeliefBase();
        env.addPredicate(new Predicate("At", new Constant("Bob"), new Location(2, 2)),
                new Predicate("At", new Constant("tree"), new Location(5, 6)),
                new Predicate("At", new Constant("tree"), new Location(4, 6)),
                new Predicate("At", new Constant("tree"), new Location(3, 0)),
                new Predicate("At", new Constant("grass"), new Location(1, 5)),
                new Predicate("At", new Constant("iron"), new Location(3, 2)),
                new Predicate("At", new Constant("iron"), new Location(1, 1)),
                new Predicate("At", new Constant("workbench"), new Location(0, 3)),
                new Predicate("At", new Constant("factory"), new Location(3, 7))
        );
        Goal g = new Manufacture(agent, "bridge");
        agent.assignGoal(g);
        Goal g2 = new Manufacture(agent, "iron axe");
        agent.assignGoal(g2);
        Goal g3 = new Manufacture(agent, "bed");
        agent.assignGoal(g3);
        Environment testEnv = new Environment(env);

        while (!(agent.completeAllGoal())) {
            System.out.println(agent.act(agent.intentionProgression(), testEnv));
        }
        System.out.println("\n\n" + env + "\n\n");
    }
}
