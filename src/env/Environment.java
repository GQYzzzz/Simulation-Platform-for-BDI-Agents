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

package env;

import agent.Agent;
import agent.FIFOAgent;
import agent.RRAgent;
import fol.*;
import step.goal.Goal;
import step.goal.Manufacture;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Properties;

/**
 * An Environment represents contains all knowledge in this place.
 * Each environment has a Model as its belief base and an agent list.
 * It has static final int WIDTH and HEIGHT.
 */
public class Environment {

    /** The width of an environment board */
    public static final int WIDTH = 6;

    /** The height of an environment board */
    public static final int HEIGHT = 6;

    public ArrayList<Agent> agents;

    Model envModel;

    /**
     * Create an empty environment with no input.
     */
    public Environment() {
        agents = new ArrayList<>();
        envModel = new Model();
    }

    /**
     * Create an environment with a given model.
     *
     * @param b One Model.
     */
    public Environment(Model b) {
        agents = new ArrayList<>();
        envModel = b;
    }

    /**
     * Create a random environment with a given request.
     *
     * @param b One String if it equals random then create a random one else an empty one.
     */
    public Environment(String b) {
        if (b.equals("random")) {
            agents = new ArrayList<>();
            envModel = random();
        } else {
            agents = new ArrayList<>();
            envModel = new Model();
        }
    }

    /**
     * Create a random environment model.
     *
     * @return a random envModel with one agent and random number of other things.
     */
    public Model random() {
        Model envmodel = new Model();
        ArrayList<Location> Locations = new ArrayList<>();
        int x, y, num;
        boolean unique;
        x = (int) (0 + Math.random() * (7));
        y = (int) (0 + Math.random() * (7));
        Locations.add(new Location(x, y));
        envmodel.addPredicate(new Predicate("At", new Constant("red_agent"), new Location(x, y)));
        num = (int) (1 + Math.random() * (2));
        while (num > 0) {
            x = (int) (0 + Math.random() * (7));
            y = (int) (0 + Math.random() * (7));
            Location one = new Location(x, y);
            unique = true;
            for (Location lo : Locations) {
                if (one.equals(lo)) {
                    unique = false;
                    break;
                }
            }
            if (unique) {
                num = num - 1;
                envmodel.addPredicate(new Predicate("At", new Constant("workbench"), new Location(x, y)));
                Locations.add(new Location(x, y));
            }
        }
        num = (int) (1 + Math.random() * (2));
        while (num > 0) {
            x = (int) (0 + Math.random() * (7));
            y = (int) (0 + Math.random() * (7));
            Location one = new Location(x, y);
            unique = true;
            for (Location lo : Locations) {
                if (one.equals(lo)) {
                    unique = false;
                    break;
                }
            }
            if (unique) {
                num = num - 1;
                envmodel.addPredicate(new Predicate("At", new Constant("tree"), new Location(x, y)));
                Locations.add(new Location(x, y));
            }
        }
        num = (int) (0 + Math.random() * (2));
        while (num > 0) {
            x = (int) (0 + Math.random() * (7));
            y = (int) (0 + Math.random() * (7));
            Location one = new Location(x, y);
            unique = true;
            for (Location lo : Locations) {
                if (one.equals(lo)) {
                    unique = false;
                    break;
                }
            }
            if (unique) {
                num = num - 1;
                envmodel.addPredicate(new Predicate("At", new Constant("factory"), new Location(x, y)));
                Locations.add(new Location(x, y));
            }
        }
        num = (int) (0 + Math.random() * (3));
        while (num > 0) {
            x = (int) (0 + Math.random() * (7));
            y = (int) (0 + Math.random() * (7));
            Location one = new Location(x, y);
            unique = true;
            for (Location lo : Locations) {
                if (one.equals(lo)) {
                    unique = false;
                    break;
                }
            }
            if (unique) {
                num = num - 1;
                envmodel.addPredicate(new Predicate("At", new Constant("gem"), new Location(x, y)));
                Locations.add(new Location(x, y));
            }
        }
        num = (int) (0 + Math.random() * (3));
        while (num > 0) {
            x = (int) (0 + Math.random() * (7));
            y = (int) (0 + Math.random() * (7));
            Location one = new Location(x, y);
            unique = true;
            for (Location lo : Locations) {
                if (one.equals(lo)) {
                    unique = false;
                    break;
                }
            }
            if (unique) {
                num = num - 1;
                envmodel.addPredicate(new Predicate("At", new Constant("iron"), new Location(x, y)));
                Locations.add(new Location(x, y));
            }
        }
        num = (int) (0 + Math.random() * (3));
        while (num > 0) {
            x = (int) (0 + Math.random() * (7));
            y = (int) (0 + Math.random() * (7));
            Location one = new Location(x, y);
            unique = true;
            for (Location lo : Locations) {
                if (one.equals(lo)) {
                    unique = false;
                    break;
                }
            }
            if (unique) {
                num = num - 1;
                envmodel.addPredicate(new Predicate("At", new Constant("golden"), new Location(x, y)));
                Locations.add(new Location(x, y));
            }
        }
        num = (int) (0 + Math.random() * (3));
        while (num > 0) {
            x = (int) (0 + Math.random() * (7));
            y = (int) (0 + Math.random() * (7));
            Location one = new Location(x, y);
            unique = true;
            for (Location lo : Locations) {
                if (one.equals(lo)) {
                    unique = false;
                    break;
                }
            }
            if (unique) {
                num = num - 1;
                envmodel.addPredicate(new Predicate("At", new Constant("grass"), new Location(x, y)));
                Locations.add(new Location(x, y));
            }
        }
        return envmodel;
    }


    /**
     * Change the predicate into str type.
     *
     * @param m the predicate.toString type
     * @return more readable type of String which can be sent to the front.
     * e.g., At(Tree, Location: (2, 2))->Tree(2,2)
     */
    public String predicateToStr(String m) {
        return m.replace(", Location: ", "").replace(" ", "")
                .replace("At(", "").replace("))", ")").replace("\n", "");
    }

    /**
     * Add one object into the environment.
     *
     * @param name The name of the object
     * @param x    The x coordinate of the object
     * @param y    The y coordinate of the object
     */
    public void add(String name, int x, int y) {
        envModel.addPredicate(new Predicate("At", new Constant(name), new Location(x, y)));
    }

    /**
     * Delete one object from the environment.
     *
     * @param name The name of the object
     * @param x    The x coordinate of the object
     * @param y    The y coordinate of the object
     */
    public void delete(String name, int x, int y) {
        envModel.deletePredicate(new Predicate("At", new Constant(name), new Location(x, y)));
    }


    /**
     * Change the initial environment into String type.
     *
     * @return a string type of board and send it to front.
     */
    public String print_initial() {
        if (envModel.toString().isEmpty()) {
            return "";
        }
        return envModel.toString().replace("At(", "+").replace(", Location: ", "")
                .replace(" ", "").replace("))", ")").replace("\n", "").replace("\r", "");
    }
    // assume 0 means immovable and other number means movable, and the maximum of the agent is 9

    /**
     * Load a list of agents
     *
     * @param input A String with agents' types ,their goals and their sense ranges.
     *              e.g., "red_agent-FIFO=0 stick,bed;blue_agent-FIFO=4 stick"
     */
    public void findAgent(String input) {
        InputStream inputStream = Main.class.getResourceAsStream("/profile/agent.properties");
        Properties properties = new Properties();
        try {
            properties.load(inputStream);
        } catch (IOException e) {
            throw new RuntimeException("Exception happened in findAgent method");
        }

        String[] inputs = input.split(";");
        int position;
        int position2;
        int position3;
        for (String one : inputs) {
            position = one.indexOf(" ");
            position2 = one.indexOf("-");
            position3 = one.indexOf("=");
            String type = properties.getProperty(one.substring(position2 + 1, position3));
            int sense_range = Integer.parseInt(one.substring(position3 + 1, position));
            Agent agent;
            if (type.equals("FIFOAgent")) {
                agent = new FIFOAgent(one.substring(0, position2), sense_range);
                agents.add(agent);
                Model agent_env = agent.getBeliefBase();
                Predicate[] haveQuery = new Predicate[]{new Predicate("Have", new Constant(agent.getName()),
                        new Variable("ANYTHING"))};
                Predicate[][] havePredicate = envModel.ask(haveQuery);
                if (havePredicate != null) {
                    for (Predicate[] predicates : havePredicate) {
                        agent_env.addPredicate(predicates[0]);
                    }
                }
            } else {
                agent = new RRAgent(one.substring(0, position2), sense_range);
                agents.add(agent);
                Model agent_env = agent.getBeliefBase();
                Predicate[] haveQuery = new Predicate[]{new Predicate("Have", new Constant(agent.getName()),
                        new Variable("ANYTHING"))};
                Predicate[][] havePredicate = envModel.ask(haveQuery);
                if (havePredicate != null) {
                    for (Predicate[] predicates : havePredicate) {
                        agent_env.addPredicate(predicates[0]);
                    }
                }
            }
            String[] goals = one.substring(position + 1).split(",");
            for (String goal : goals) {
                Goal g = new Manufacture(agent, goal);
                agent.assignGoal(g);
            }
        }

    }

    /**
     * Load one agent
     *
     * @param input A String with agent's type ,its goals and its sense range.
     *              e.g., "yellow_agent-FIFO=2 bed"
     */
    public void findOneAgent(String input) {
        InputStream inputStream = Main.class.getResourceAsStream("/profile/agent.properties");
        Properties properties = new Properties();
        try {
            properties.load(inputStream);
        } catch (IOException e) {
            throw new RuntimeException("Exception happen in findOneAgent method, Class Environment");
        }
        int position;
        int position2;
        int position3;
        position = input.indexOf(" ");
        position2 = input.indexOf("-");
        position3 = input.indexOf("=");
        String type = properties.getProperty(input.substring(position2 + 1, position3));
        int sense_range = Integer.parseInt(input.substring(position3 + 1, position));
        Agent agent;
        if (type.equals("FIFOAgent")) {
            agent = new FIFOAgent(input.substring(0, position2), sense_range);
            agents.add(agent);
            Model agent_env = agent.getBeliefBase();
            Predicate[] haveQuery = new Predicate[]{new Predicate("Have", new Constant(agent.getName()),
                    new Variable("ANYTHING"))};
            Predicate[][] havePredicate = envModel.ask(haveQuery);
            if (havePredicate != null) {
                for (Predicate[] predicates : havePredicate) {
                    agent_env.addPredicate(predicates[0]);
                }
            }
        } else {
            agent = new RRAgent(input.substring(0, position2), sense_range);
            agents.add(agent);
            Model agent_env = agent.getBeliefBase();
            Predicate[] haveQuery = new Predicate[]{new Predicate("Have", new Constant(agent.getName()),
                    new Variable("ANYTHING"))};
            Predicate[][] havePredicate = envModel.ask(haveQuery);
            if (havePredicate != null) {
                for (Predicate[] predicates : havePredicate) {
                    agent_env.addPredicate(predicates[0]);
                }
            }
        }
        String[] goals = input.substring(position + 1).split(",");
        for (String goal : goals) {
            Goal g = new Manufacture(agent, goal);
            agent.assignGoal(g);
        }

    }

    /**
     * agent sense in this environment and update its belief base
     */
    public void sense(Agent agent) {
        Model agentBeliefBase = agent.getBeliefBase();
        int senseRange = agent.getSenseRange();
        int upperBound, lowerBound, leftBound, rightBound;

        // query for agent's location
        Predicate[] locationQuery = new Predicate[]{new Predicate("At", new Constant(agent.getName()),
                new VariableLocation("x", "y"))};
        Predicate[][] locationPredicate = envModel.ask(locationQuery);
        Location location = (Location) locationPredicate[0][0].getRelation().getParameterArr()[1];
        int currentX = location.getX();
        int currentY = location.getY();

        upperBound = Math.min(Environment.HEIGHT, currentY + senseRange);
        lowerBound = Math.max(0, currentY - senseRange);
        leftBound = Math.max(0, currentX - senseRange);
        rightBound = Math.min(Environment.WIDTH, currentX + senseRange);

        // delete all predicate in the sense range from agent's belief base, and add from environment's model
        for (int x = leftBound; x <= rightBound; x++) {
            for (int y = lowerBound; y <= upperBound; y++) {
                // delete
                locationQuery = new Predicate[]{new Predicate("At", new Variable("ANYTHING"),
                        new Location(x, y))};
                locationPredicate = agentBeliefBase.ask(locationQuery);
                if (locationPredicate != null) {
                    // the query result's inner array only contains one predicate always
                    for (Predicate[] predicates : locationPredicate)
                        agentBeliefBase.deletePredicate(predicates[0]);
                }

                // add from environment's model
                locationPredicate = envModel.ask(locationQuery);
                if (locationPredicate != null) {
                    // the query result's inner array only contains one predicate always
                    for (Predicate[] predicates : locationPredicate)
                        agentBeliefBase.addPredicate(predicates[0]);
                }
            }
        }
    }


    /**
     * Run simulation for one round
     *
     * @param shuffle environment will shuffle the sequence of agents iff shuffle is true, i.e., environment will shuffle the sequence of agent making action
     * @return a string that represent all visual changes, the front-end will utilize this
     */
    public String simulate(boolean shuffle) {
        StringBuilder actionResults = new StringBuilder();
        if (shuffle)
            Collections.shuffle(agents);
        // sense the environment
        for (Agent agent : agents)
            this.sense(agent);

        // deliberate on what action to make and make action
        for (Agent agent : agents)
            actionResults.append(agent.act(agent.intentionProgression(), this)).append("\n");

        // removing last newline char
        return (actionResults.isEmpty()) ? "" : actionResults.substring(0, actionResults.length() - 1);
    }

    /**
     * check if every agent completes its goals
     *
     * @return true or false if they complete their goals
     */
    public Boolean check_end() {
        for (Agent agent : agents) {
            if (!agent.completeAllGoal()) {
                return false;
            }
        }
        return true;
    }

    /**
     * copy one envModel from one Environment
     *
     * @return its envModel
     */
    public Model getEnvModel() {
        return envModel;
    }
}