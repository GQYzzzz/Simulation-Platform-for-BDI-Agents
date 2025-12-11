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

import java.util.ArrayList;

/**
 * Make an item using different raw materials
 */
public class Make extends Action {
    String item;

    public Make(Agent agent, String item) {
        this.agent = agent;
        this.item = item;
    }

    @Override
    public boolean checkPreCondition(Model model) {
        // query about agent location
        Predicate[] locationQuery = new Predicate[]{new Predicate("At", new Constant(agent.getName()),
                new VariableLocation("x", "y"))};
        Predicate[][] locationPredicate = model.ask(locationQuery);
        Location location = (Location) locationPredicate[0][0].getRelation().getParameterArr()[1];
        int currentX = location.getX();
        int currentY = location.getY();

        Predicate[] preCondition;
        switch (item) {
            // below items are made at workbench
            case "stick", "board" ->
                    preCondition = new Predicate[]{new Predicate("At", new Constant("workbench"), new Location(currentX, currentY)),
                            new Predicate("Have", new Constant(agent.getName()), new Constant("wood"))};
            case "iron axe" ->
                    preCondition = new Predicate[]{new Predicate("At", new Constant("workbench"), new Location(currentX, currentY)),
                            new Predicate("Have", new Constant(agent.getName()), new Constant("stick")),
                            new Predicate("Have", new Constant(agent.getName()), new Constant("iron"))};
            case "golden axe" ->
                    preCondition = new Predicate[]{new Predicate("At", new Constant("workbench"), new Location(currentX, currentY)),
                            new Predicate("Have", new Constant(agent.getName()), new Constant("stick")),
                            new Predicate("Have", new Constant(agent.getName()), new Constant("gold"))};
            case "gem axe" ->
                    preCondition = new Predicate[]{new Predicate("At", new Constant("workbench"), new Location(currentX, currentY)),
                            new Predicate("Have", new Constant(agent.getName()), new Constant("stick")),
                            new Predicate("Have", new Constant(agent.getName()), new Constant("gem"))};
            case "bed" ->
                    preCondition = new Predicate[]{new Predicate("At", new Constant("workbench"), new Location(currentX, currentY)),
                            new Predicate("Have", new Constant(agent.getName()), new Constant("grass")),
                            new Predicate("Have", new Constant(agent.getName()), new Constant("board"))};
            // below item should be made at the factory
            case "bridge" ->
                    preCondition = new Predicate[]{new Predicate("At", new Constant("factory"), new Location(currentX, currentY)),
                            new Predicate("Have", new Constant(agent.getName()), new Constant("iron")),
                            new Predicate("Have", new Constant(agent.getName()), new Constant("board"))};
            case "cloth" ->
                    preCondition = new Predicate[]{new Predicate("At", new Constant("factory"), new Location(currentX, currentY)),
                            new Predicate("Have", new Constant(agent.getName()), new Constant("grass"))};
            default -> throw new RuntimeException("item Have invalid name\n exception happened in Make class");
        }
        Predicate[][] askResult = model.ask(preCondition);
        return askResult != null;

    }


    @Override
    public String makeAction(Environment environment) {
        // delete corresponding material from model
        ArrayList<Predicate> deletion = new ArrayList<>();
        switch (item) {
            // below items are made at workbench
            case "stick", "board" ->
                    deletion.add(new Predicate("Have", new Constant(agent.getName()), new Constant("wood")));
            case "iron axe" -> {
                deletion.add(new Predicate("Have", new Constant(agent.getName()), new Constant("stick")));
                deletion.add(new Predicate("Have", new Constant(agent.getName()), new Constant("iron")));
            }
            case "golden axe" -> {
                deletion.add(new Predicate("Have", new Constant(agent.getName()), new Constant("stick")));
                deletion.add(new Predicate("Have", new Constant(agent.getName()), new Constant("gold")));
            }
            case "gem axe" -> {
                deletion.add(new Predicate("Have", new Constant(agent.getName()), new Constant("stick")));
                deletion.add(new Predicate("Have", new Constant(agent.getName()), new Constant("gem")));
            }
            case "bed" -> {
                deletion.add(new Predicate("Have", new Constant(agent.getName()), new Constant("grass")));
                deletion.add(new Predicate("Have", new Constant(agent.getName()), new Constant("board")));
                // below item should be made at the factory
            }
            case "bridge" -> {
                deletion.add(new Predicate("Have", new Constant(agent.getName()), new Constant("iron")));
                deletion.add(new Predicate("Have", new Constant(agent.getName()), new Constant("board")));
            }
            case "cloth" -> deletion.add(new Predicate("Have", new Constant(agent.getName()), new Constant("grass")));
            default -> throw new RuntimeException("item have invalid name\n exception happened in Make class");
        }
        for (Predicate toDelete : deletion) {
            environment.getEnvModel().deletePredicate(toDelete);
            agent.getBeliefBase().deletePredicate(toDelete);
        }

        // add have relation to model
        Predicate addition = new Predicate("Have", new Constant(agent.getName()), new Constant(item));
        environment.getEnvModel().addPredicate(addition);
        agent.getBeliefBase().addPredicate(addition);

        // always rerun empty string, action don't Have any visual effect on the map in front-end
        return "";
    }

    @Override
    public String toString() {
        return agent.getName() + ": " + this.getClass().getSimpleName() + "item:" + item + ";";
    }
}
