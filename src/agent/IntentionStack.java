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

import step.Step;
import step.goal.Goal;

import java.util.Stack;

/**
 * A data struct for organizing the execution of a top-level goal (or an initial goal)
 * <p>
 * Note: some of the class field and method are not necessary for different way to intention progression
 * only the default intention progression use all fields
 */
public class IntentionStack {
    /**
     * A Stack of the steps(action or sub-goal) to complete the top-level goal
     */
    Stack<Step> stepStack;

    /**
     * Stack of the GOALS that popped from stepStack, i.e., the non completed goals.
     * This stack keeps track of all executing goals.
     * <p>
     * When a sub-goal is popped from stepStack, it is push onto the Stack of CurrentGoal with its determined plan's size.
     * Generally speaking, when an action is popped from stepStack and action is made, the top of executingGoals stack's planSize will decrement by 1;
     * and when top of executingGoals stack's planSize is 0, means that the current executing goal have no step to execute
     */
    Stack<CurrentGoal> executingGoals;

    public IntentionStack(Goal initialGoal) {
        stepStack = new Stack<>();
        stepStack.push(initialGoal);
        executingGoals = new Stack<>();
    }

    public void pop() {
        stepStack.pop();
    }

    public Step peek() {
        return stepStack.peek();
    }

    /**
     * push a list of step(planBody) onto the intention stack
     * and always push the corresponding goal to the executingGoals stack
     */
    public void pushPlan(Goal goal, Step[] planBody) {
        if (planBody == null || goal == null)
            throw new RuntimeException("goal or planBody cannot be null, exception happen in IntentionStack data struct");
        for (int i = planBody.length - 1; i >= 0; i--)
            stepStack.push(planBody[i]);
        executingGoals.push(new CurrentGoal(goal, planBody));
    }

    /**
     * completed iff intention stack and goal stack are all empty
     */
    public boolean completed() {
        return stepStack.empty() && executingGoals.empty();
    }

    /**
     * this method will roll back to the beginning of the current executing goal
     * used when one step in a plan is not executable, just erase the current plan, and redo plan-selection
     */
    public void rollBack() {
        CurrentGoal rollBackGoal = executingGoals.pop();
        for (int i = 0; i < rollBackGoal.planSize; i++)
            stepStack.pop();
        stepStack.push(rollBackGoal.currentGoal);
    }

    /**
     * pop a CurrentGoal from executingGoals, i.e., that goal is completed
     */
    public void popCurrentGoal() {
        executingGoals.pop();
    }

    /**
     * @return a stepStack String
     */
    @Override
    public String toString() {
        return "Bottom " + stepStack + " Top";
    }
}
