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

package fol;

/**
 * for manual testing and demonstration
 */
public class Main {
    public static void main(String[] args) {
        Model model = new Model();

        // Add predicates P(A, B), P(B, C), P(A, D)
        Predicate a = new Predicate("P", new Constant("A"), new Constant("B"));
        Predicate b = new Predicate("P", new Constant("B"), new Constant("C"));
        Predicate c = new Predicate("P", new Constant("A"), new Constant("D"));
        model.addPredicate(a);
        model.addPredicate(b);
        model.addPredicate(c);

        // Add predicates Q(C, D), Q(B, A), P(B, D)
        Predicate d = new Predicate("Q", new Constant("B"), new Constant("D"));
        Predicate e = new Predicate("Q", new Constant("C"), new Constant("D"));
        Predicate f = new Predicate("Q", new Constant("B"), new Constant("A"));
        model.addPredicate(d, e, f);


        // demo 1
        System.out.println("query about a ^ d");
        Predicate[] askArr = new Predicate[]{a, d};
        Predicate[][] sub = model.ask(askArr);
        if (sub == null) {
            System.out.println("Null");
            return;
        }
        System.out.println("#########################");
        for (Predicate[] predicates : sub) {
            for (Predicate predicate : predicates) {
                System.out.println(predicate.toString());
            }
            System.out.println("results:\n#########################");
        }

        // demo 2
        System.out.println("\n\n\nquery about P(A, y) ^ d");
        Predicate variable = new Predicate("P", new Constant("A"), new Variable("y"));
        askArr = new Predicate[]{variable, d};
        sub = model.ask(askArr);
        if (sub == null) {
            System.out.println("Null");
            return;
        }
        System.out.println("results:\n#########################");
        for (Predicate[] predicates : sub) {
            for (Predicate predicate : predicates) {
                System.out.println(predicate.toString());
            }
            System.out.println("#########################");
        }

        // demo 3
        System.out.println("\n\n\nquery about Q(x, y) ^ P(y, z)");
        Predicate variable1 = new Predicate("P",
                new Variable("x"), new Variable("y"));
        Predicate variable2 = new Predicate("Q",
                new Variable("y"), new Variable("z"));
        askArr = new Predicate[]{variable1, variable2};
        sub = model.ask(askArr);
        if (sub == null) {
            System.out.println("Null");
            return;
        }
        System.out.println("results:\n#########################");
        for (Predicate[] predicates : sub) {
            for (Predicate predicate : predicates) {
                System.out.println(predicate.toString());
            }
            System.out.println("#########################");
        }

        // demo 4 for predicate containing location
        Predicate tree = new Predicate("At", new Constant("Tree"), new Location(0, 0));
        Predicate agent = new Predicate("At", new Constant("Bob"), new Location(3, 2));
        Predicate tree2 = new Predicate("At", new Constant("Tree"), new Location(2, 2));

        model.addPredicate(tree, agent, tree2);

        Predicate anyTree = new Predicate("At", new Constant("Tree"), new VariableLocation("x", "y"));
        Predicate agentNextToTree = new Predicate("At", new Constant("Bob"), new VariableLocation("x + 1", "y"));
        System.out.println("\n\n\nquery about any tree with an agent next to it");
        askArr = new Predicate[]{anyTree, agentNextToTree};
        sub = model.ask(askArr);
        System.out.println("results:\n#########################");
        if (sub == null) {
            System.out.println("Null");
            return;
        }
        for (Predicate[] predicates : sub) {
            for (Predicate predicate : predicates) {
                System.out.println(predicate);
            }
            System.out.println("#########################");
        }

        // demo 5
        Predicate iron = new Predicate("At", new Constant("iron"), new Location(3, 4));
        Predicate agentAlice = new Predicate("At", new Constant("Alice"), new Location(3, 4));
        model.addPredicate(iron, agentAlice);

        Predicate anyIron = new Predicate("At", new Constant("iron"), new VariableLocation("x", "y"));
        Predicate agentAtIron = new Predicate("At", new Constant("Alice"), new VariableLocation("x", "y"));
        System.out.println("\n\n\nquery about if Agent Alice is at the same location as the iron material");
        askArr = new Predicate[]{anyIron, agentAtIron};

        sub = model.ask(askArr);
        System.out.println("results:\n#########################");
        if (sub == null) {
            System.out.println("Null");
            return;
        }

        for (Predicate[] predicates : sub) {
            for (Predicate predicate : predicates) {
                System.out.println(predicate);
            }
            System.out.println("#########################");
        }

        // query about agent's location
        System.out.println("\n\nquery about Bob's location");
        Predicate[] locationQuery = new Predicate[]{new Predicate("At", new Constant("Bob"),
                new VariableLocation("x", "y"))};
        Predicate[][] locationPredicate = model.ask(locationQuery);
        Location location = (Location) locationPredicate[0][0].getRelation().getParameterArr()[1];
        int currentX = location.getX();
        int currentY = location.getY();

        System.out.println("(" + currentX + ", " + currentY + ")");

        // printing the whole model,
        System.out.println("\n\nPrinting out the whole model in terms of predicate strings\n" + model);

    }
}
