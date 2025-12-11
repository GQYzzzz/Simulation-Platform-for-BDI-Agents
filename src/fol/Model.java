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

import java.util.ArrayList;
import java.util.HashMap;

/**
 * A Model represents contains all knowledge of the world and itself.
 * Each agent have a Model as its belief base.
 */
public class Model {
    /**
     * Use Predicate's name for key to refer to one PredicateSet (a set contains all relations under that Predicate symblo)
     */
    private final HashMap<String, PredicateSet> predicateSets;

    public Model() {
        predicateSets = new HashMap<>();
    }

    /**
     * constructor for creating a belief base for an environment or anger
     *
     * @param predicates all predicates needed in this model
     */
    public Model(Predicate... predicates) {
        predicateSets = new HashMap<>();
        for (Predicate predicate : predicates)
            this.addPredicate(predicate);
    }

    /**
     * Add a Predicate to this Model.
     */
    public boolean addPredicate(Predicate predicate) {
        if (predicateSets.get(predicate.predicateName) == null)
            predicateSets.put(predicate.predicateName, new PredicateSet(predicate.predicateName));
        return predicateSets.get(predicate.predicateName).add(predicate);
    }

    /**
     * Add multiple Predicates to this Model
     */
    public boolean addPredicate(Predicate... predicates) {
        boolean toReturn = true;
        for (Predicate predicate : predicates)
            toReturn = toReturn && this.addPredicate(predicate);
        return toReturn;
    }

    /**
     * for deleting a relation in a predicate, e.g., when needs to update
     * agent's or environment's belief base
     *
     * @return boolean that only denotes if it has deleted successfully,
     * not account for if it is legate to delete the relation i.e., doable in the environment
     */
    public boolean deletePredicate(Predicate predicate) {
        assert predicateSets.get(predicate.predicateName) != null : "Predicate type does not exist";
        return predicateSets.get(predicate.predicateName).delete(predicate);
    }

    /**
     * @param conjunctions an array of Predicates, connected by conjunction symbol
     * @return a two-dimensional array, the inner arrays represent different possible substitution
     * null if no relation fulfill the param
     */
    public Predicate[][] ask(Predicate[] conjunctions) {
        if (conjunctions == null || conjunctions.length == 0)
            return null;
        ArrayList<Predicate[]> returnSet = new ArrayList<>();
        returnSet.add(conjunctions);
        int predicateNum = conjunctions.length;

        // iterating all the Predicate symbol
        // for that specific ith Predicate symbol, find the corresponding Predicate in substitution set
        // and for that specific Predicate, find all possible substitution Predicate Relation
        for (int i = 0; i < predicateNum; i++) {
            // i is index of the overall predicate

            // if the predicateName(or Predicate relation) does not exist in the model at all, return null
            if (predicateSets.get(conjunctions[i].predicateName) == null)
                return null;

            // crete an empty set to contain substituted Predicate at every ith predicate
            ArrayList<Predicate[]> substitutedSet = new ArrayList<>();

            // for every conjunction in the substitution Set, find the ith predicate possible substitutions and substitute
            for (Predicate[] unsubstitutedPredicateArr : returnSet) {
                // the ith predicate
                Predicate currentPredicate = unsubstitutedPredicateArr[i];
                // check ith Predicate's available substitution
                Relation[] availableSubstitution =
                        predicateSets.get(conjunctions[i].predicateName).findSubstitution(currentPredicate.relation);
                // if it can't find any available substitution for current substitution arr at current predicate i th index
                // skip to next substitution array
                if (availableSubstitution == null)
                    continue;
                // for every available substitution relation
                for (Relation substitutionRelation : availableSubstitution) {
                    // creating and identical conjunction array for substitution
                    Predicate[] substitutionPredicateArr = new Predicate[predicateNum];
                    for (int j = 0; j < predicateNum; j++)
                        substitutionPredicateArr[j] = unsubstitutedPredicateArr[j].copy();

                    // for every parameter in currentPredicate's relation.parameterArr
                    for (int paramIndex = 0; paramIndex < currentPredicate.relation.parameterArr.length; paramIndex++) {
                        // paramIndex is the index of parameter of the Predicate that is being substituted
                        if (currentPredicate.relation.parameterArr[paramIndex].getClass() == Variable.class) {
                            // go through rest of the conjunction substitutionPredicateArr
                            for (int j = i + 1; j < predicateNum; j++) {
                                // for each predicate in rest of the conjunction substitutionPredicateArr
                                // go through its parameter to substitute it or not
                                for (int k = 0; k < substitutionPredicateArr[j].relation.parameterArr.length; k++) {
                                    // if it equals the parameter in currentPredicate, substitute
                                    if (substitutionPredicateArr[j].relation.parameterArr[k].
                                            equals(currentPredicate.relation.parameterArr[paramIndex]))
                                        substitutionPredicateArr[j].relation.parameterArr[k] = substitutionRelation.parameterArr[paramIndex];
                                }
                            }
                        } else if (currentPredicate.relation.parameterArr[paramIndex].getClass() == VariableLocation.class) {
                            for (int j = i + 1; j < predicateNum; j++) {
                                // j is the index of the rest of the conjunction
                                for (int k = 0; k < substitutionPredicateArr[j].relation.parameterArr.length; k++) {
                                    // k is the index of the rest of the conjunction's current predicate's current parameter
                                    if (substitutionPredicateArr[j].relation.parameterArr[k].getClass() == VariableLocation.class)
                                        (substitutionPredicateArr[j].relation.parameterArr[k]).
                                                substitute(currentPredicate.relation.parameterArr[paramIndex], substitutionRelation.parameterArr[paramIndex]);
                                }
                            }
                        }
                        // else it is a constant, which in findSubstitution method has been ensured to be equal, continue
                    }

                    // change the relation contains variable to substitution relation
                    substitutionPredicateArr[i].relation = substitutionRelation;
                    substitutedSet.add(substitutionPredicateArr);
                }
            }
            returnSet = substitutedSet;
            // if in this predicate, noting is substituted, hence returnSet is empty
            // just return null, no need to check rest of the predicate
            if (returnSet.isEmpty())
                return null;
        }
        // copying to a new array
        Predicate[][] arr = new Predicate[returnSet.size()][];
        for (int i = 0; i < returnSet.size(); i++) {
            arr[i] = returnSet.get(i);
        }
        return arr;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        for (String key : predicateSets.keySet()) {
            for (Relation relation : predicateSets.get(key).relations)
                s.append(new Predicate(key, relation)).append("\n");
        }
        // removing last newline
        return s.isEmpty() ? null : s.substring(0, s.length() - 1);
    }
}
