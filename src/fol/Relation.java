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

import java.util.Arrays;

/**
 * relation for predicate symbols
 * the array relation in this class can contain either constant or variable
 * e.g., for a predicate logic Know(Bob, Arithmetic), this class represent the (Bob, Arithmetic)
 */
public class Relation {
    Parameter[] parameterArr;

    public Relation(Parameter... parameters) {
        parameterArr = new Parameter[parameters.length];
        System.arraycopy(parameters, 0, parameterArr, 0, parameters.length);
    }

    public Parameter[] getParameterArr() {
        return parameterArr;
    }

    /**
     * @return A different java object with identical fol meaning with this Relation.
     */
    Relation copy() {
        Parameter[] copy = new Parameter[parameterArr.length];
        for (int i = 0; i < parameterArr.length; i++)
            copy[i] = parameterArr[i].copy();
        return new Relation(copy);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Relation relation1 = (Relation) o;
        return Arrays.equals(parameterArr, relation1.parameterArr);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(parameterArr);
    }

    @Override
    public String toString() {
        String relationName = "";
        for (Parameter parameter : parameterArr)
            relationName = relationName.concat(parameter.toString()) + ", ";
        relationName = "(" + relationName.substring(0, relationName.length() - 2) + ")";
        return relationName;
    }
}
