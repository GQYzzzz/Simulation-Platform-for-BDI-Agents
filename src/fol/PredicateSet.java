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
import java.util.HashSet;

/**
 * This is a set for Predicate logic with same predicate name
 */
public class PredicateSet {
    String predicateName;

    /**
     * A set to store all relations under this Predicate symbol
     */
    HashSet<Relation> relations;

    PredicateSet(String name) {
        this.predicateName = name;
        relations = new HashSet<>();
    }

    boolean add(Predicate predicate) {
        return this.relations.add(predicate.relation);
    }

    boolean delete(Predicate predicate) {
        return relations.remove(predicate.relation);
    }

    /**
     * @return An array that contains all suitable bindings in ths set regarding the param Relation
     * if none bindings exists, return null.
     */
    Relation[] findSubstitution(Relation relation) {
        for (Parameter parameter : relation.parameterArr) {
            // if any instance of parameter is a variable
            if (parameter instanceof Variable)
                return findSubstitutionVar(relation);
        }
        // else if all parameter is constants
        return findSubstitutionConstant(relation);
    }

    /**
     * helper methods for findSubstitution method, the param contains unknown relation parameter
     */
    private Relation[] findSubstitutionVar(Relation relation) {
        ArrayList<Relation> suitableSubstitution = new ArrayList<>();
        // for every relation in this predicate set
        everyRelation:
        for (Relation checkSubstitution : relations) {
            // i is the index for every parameter in the passed-in relation
            for (int i = 0; i < relation.parameterArr.length; i++) {
                if (relation.parameterArr[i] instanceof Constant) {
                    if (!(checkSubstitution.parameterArr[i].equals(relation.parameterArr[i])))
                        continue everyRelation;
                }
                // else it is a variable
                else if (relation.parameterArr[i].getClass() == Variable.class) {
                    for (int j = i + 1; j < relation.parameterArr.length; j++) {
                        // check case such like P(x, x) only matches P(A, A)
                        if (relation.parameterArr[j].equals(relation.parameterArr[i]) &&
                                !(checkSubstitution.parameterArr[j].equals(checkSubstitution.parameterArr[i])))
                            continue everyRelation;
                    }
                }
                // else it is a location variable, assume no predicate contains more than one location
                else if (relation.parameterArr[i].getClass() == VariableLocation.class) {
                    VariableLocation var = (VariableLocation) relation.parameterArr[i];
                    if (!(var.matchConstant(checkSubstitution.parameterArr[i])))
                        continue everyRelation;
                }
            }
            // if the checkSubstitution passed all binding conditions, add it to the list
            suitableSubstitution.add(checkSubstitution);
        }
        if (suitableSubstitution.isEmpty())
            return null;
        // copying to a new array
        Relation[] toReturn = new Relation[suitableSubstitution.size()];
        for (int i = 0; i < suitableSubstitution.size(); i++)
            toReturn[i] = suitableSubstitution.get(i);
        return toReturn;
    }

    /**
     * helper methods for findSubstitution method, the param contains only constants
     */
    private Relation[] findSubstitutionConstant(Relation relation) {
        return relations.contains(relation) ? new Relation[]{relation} : null;
    }
}
