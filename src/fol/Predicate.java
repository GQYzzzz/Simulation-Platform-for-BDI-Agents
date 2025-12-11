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
 * This class represent predicate logic in fol, e.g., Know(Bob, Arithmetic)
 */
public class Predicate {
    /**
     * e.g., in a predicate logic Know(Bob, Arithmetic), "Know" is the predicate name
     * (Bob, Arithmetic) is the predicate relation (please refer to class Relation's definition for more info)
     */
    String predicateName;
    Relation relation;

    /**
     * the default constructor
     *
     * @param relation passed in as A Relation class
     */
    Predicate(String predicateName, Relation relation) {
        this.predicateName = predicateName;
        this.relation = relation;
    }

    /**
     * A modified constructor with simpler parameter syntax,
     * it will auto generate a Relation based on Parameter... parameters
     */
    public Predicate(String predicateName, Parameter... parameters) {
        this.predicateName = predicateName;
        this.relation = new Relation(parameters);
    }

    /**
     * return a Predicate with given inputted string, not implemented
     */
    public static Predicate stringToPredicate(String str) {
        throw new RuntimeException("Not implemented");
    }

    public Relation getRelation() {
        return relation;
    }

    /**
     * @return A different java object with identical meaning with this Predicate.
     */
    Predicate copy() {
        return new Predicate(predicateName, relation.copy());
    }

    @Override
    public String toString() {
        return predicateName + relation.toString();
    }
}
