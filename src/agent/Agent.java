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
import fol.Model;
import fol.Predicate;
import step.Step;
import step.action.Action;
import step.goal.Goal;

import java.util.ArrayList;


/**
 * abstract class of agent, different inheritors have different ways to do intention progression
 */
public abstract class Agent {
    /**
     * The default sense range.
     */
    public static final int DEFAULT_SENSE_RANGE = 1;

    String name;
    Model beliefBase;
    /**
     * A list of intentionStack (a data struct to complete initial goals)
     */
    ArrayList<IntentionStack> intentionStacks;

    /**
     * A pointer to the current intention that the agent is executing
     */
    IntentionStack currentIntention;
    /**
     * senseRange represent the range agent can sense in environment.
     * <p>
     * To be more specifically, agent form a square of length equal to 2 * senseRange with itself being in the center of the square,
     * then agent sense all things covered by this square.
     */
    int senseRange;

    /**
     * Create an agent with a given name and default senseRange.
     *
     * @param name The agent's name.
     */
    public Agent(String name) {
        this.name = name;
        beliefBase = new Model();
        intentionStacks = new ArrayList<>();
        currentIntention = null;
        // default sense range
        senseRange = DEFAULT_SENSE_RANGE;
    }

    /**
     * Create an agent with a given name and default senseRange.
     *
     * @param name       The agent's name
     * @param senseRange The agent's senseRange
     */
    public Agent(String name, int senseRange) {
        this(name);
        this.senseRange = senseRange;
    }

    /**
     * Assign an initial (top-level) goal to the agent
     */
    public void assignGoal(Goal goal) {
        IntentionStack newGoal = new IntentionStack(goal);
        if (currentIntention == null)
            currentIntention = newGoal;
        intentionStacks.add(newGoal);
    }

    public boolean completeAllGoal() {
        for (IntentionStack intentionStack : intentionStacks) {
            if (!(intentionStack.completed()))
                return false;
        }
        return true;
    }

    public String getName() {
        return name;
    }

    /**
     * query from agent's beliefBase directly
     */
    public Predicate[][] ask(Predicate[] conjunctions) {
        return beliefBase.ask(conjunctions);
    }

    /**
     * default intention Progression method, override if you have different way to implement intention Progression
     *
     * @param intentionStack the initial (top-level) goal that the agent will process on
     * @return an action the agent can act regarding its beliefBase to accomplish the initial goal that the param intentionStack referto
     */
    Step intentionProgression(IntentionStack intentionStack) {
        if (intentionStack.completed())
            return null;
        Step current = intentionStack.peek();
        if (current instanceof Goal goal) {
            // always pop the goal on the top of the stack
            intentionStack.pop();
            // if the goal is already completed, pop it and continue on intention progression
            if (goal.goalAchieved(beliefBase)) {
                // keep iterating on IntentionStack's executing goal,
                // i.e., if this goal is completed, and it has a father(or higher level goal), decrement on father goal's planSize
                while (!(intentionStack.executingGoals.isEmpty())) {
                    CurrentGoal currentGoal = intentionStack.executingGoals.peek();
                    currentGoal.decrementPlanSize();
                    if (currentGoal.noStepToExecute()) {
                        if (currentGoal.achievedCurrentGoal(beliefBase))
                            intentionStack.popCurrentGoal();
                        else {
                            intentionStack.rollBack();
                            break;
                        }
                    } else
                        break;
                }
                return intentionProgression(intentionStack);
            }
            // else select a plan and push current executing goal onto current goal stack
            Step[] planBody = this.planSelection(goal);
            intentionStack.pushPlan(goal, planBody);
            return intentionProgression(intentionStack);
        } else if (current instanceof Action action) { // if it is an Action, don't pop, pop it after the action has been done
            // the manipulation of the data struct IntentionStack and its intrinsic currentGoal stack
            // is changed when actually making action to the environment
            if (action.checkPreCondition())
                return action;
            // else if action can not be done, roll back to the current executing goal
            intentionStack.rollBack();
            return intentionProgression(intentionStack);
        }
        throw new RuntimeException("Error happen in class Agent when doing intention progression");
    }

    /**
     * agent select a plan for the goal
     *
     * @param goal to be achieved
     * @return a Step array as the planBody, by default it just return the first one of the available plans, override if you need different kind of agent
     */
    private Step[] planSelection(Goal goal) {
        return goal.filterPlan()[0].getPlanBody();
    }

    /**
     * The agent will do the action to the environment and do changes to the data struct IntentionStack
     * if the action is not doable in the environment, agent will roll back to the very last sub-goal(under the current executing top-level goal) that the agent is trying to achieve
     * <p>
     * Because the default act method alter the data struct IntentionStack,
     * overwrite it in different kind of agent corresponds to your way of intention progression if necessary
     */
    public String act(Step a, Environment environment) {
        String passToFront = "";
        // if no action to achieve, return empty String
        if (a == null) {
            return passToFront;
        }
        Action action = (Action) a;
        if (action.checkPreCondition(environment)) {
            // make action and keep record of predicate changes
            passToFront = action.makeAction(environment);
            // pop the action from intention stack and decrement planSize
            currentIntention.pop();
            CurrentGoal currentGoal = currentIntention.executingGoals.peek();
            currentGoal.decrementPlanSize();
            // if current goal is completed
            if (currentGoal.noStepToExecute()) {
                // if both in the environment and the agent's belief base, the goal has been completed
                // else it stills need to roll back in current goal to re-execute
                if (currentGoal.achievedCurrentGoal(beliefBase) && currentGoal.achievedCurrentGoal(environment.getEnvModel())) {
                    currentIntention.popCurrentGoal();
                    // keep iterating on IntentionStack's executing goal,
                    // i.e., if this goal is completed, and it has a father(or higher level goal), decrement on father goal's planSize
                    while (!(currentIntention.executingGoals.isEmpty())) {
                        currentGoal = currentIntention.executingGoals.peek();
                        currentGoal.decrementPlanSize();
                        if (currentGoal.noStepToExecute()) {
                            if (currentGoal.achievedCurrentGoal(beliefBase) && currentGoal.achievedCurrentGoal(environment.getEnvModel()))
                                currentIntention.popCurrentGoal();
                            else {
                                currentIntention.rollBack();
                                break;
                            }
                        } else
                            break;
                    }
                } else
                    currentIntention.rollBack();
            }
        } else {
            // else action can't be done, agent needs to pop all actions/sub-goals left in the plan, and re-execute the current goal, i.e., rollBack
            currentIntention.rollBack();
        }
        return passToFront;
    }

    /**
     * The intention progression method that utilize the one with parameter,
     * this is the key method distinguish different type of agents, different kind of agent have different kind of intention progression method
     */
    public abstract Step intentionProgression();

    public Model getBeliefBase() {
        return beliefBase;
    }

    public int getSenseRange() {
        return senseRange;
    }

    /**
     * @return A string that shows all top-level Goals of the agent
     */
    public String getGoalsInfo() {
        StringBuilder s = new StringBuilder();
        if (intentionStacks.isEmpty())
            return "No goals";
        for (int i = 0; i < intentionStacks.size(); i++)
            s.append("No.").append(i + 1).append(" Top-level Goal").append("\n").append(intentionStacks.get(i)).append("\n\n");
        return s.toString();
    }
}
