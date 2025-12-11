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


import bsh.EvalError;
import bsh.Interpreter;

import java.util.Objects;

/**
 * This class represent an unknown Location, you can assign a signal coordinate or leave both coordinates unknown,
 * you can also assign am intrinsic relation of the two coordinates
 * <p>
 * NOTE: This software also used beanshell as external library.
 * See <a href="https://github.com/beanshell/beanshell">beanshell's git hub repository </a> for more detail.
 * beanshell is licensed under Apache License 2.0, You may obtain a copy of the License at <a href="http://www.apache.org/licenses/LICENSE-2.0">here</a>
 */
public class VariableLocation extends Variable {
    /**
     * a String that represent the relationship, e.g., "(x == y + 1) && (x % 2 == 0)"
     * the expression must pass the compiler with substitution of x and y
     * like the substituted statement ((3 == 1 + 1) && (3 % 2 == 0)) will evaluate to false
     * <p>
     * NOTE! please only use lowercase x and y to represent the location variable in the string
     */
    String expression;
    /**
     * two String represent the coordinate, e.g., "a", "b", "n"
     * useful if you want to set this LocationVariable's coordinate equal to another
     * please do not put any constrains on the two coordinate(within one VariableLocation object)
     * using the coordinateName, e.g., set x to "x" and y to "x + 1", do it using the expression
     */
    String xCoordinate, yCoordinate;
    int x, y;

    /**
     * constructor given no information between two coordinates
     */
    public VariableLocation(String xCoordinate, String yCoordinate) {
        this.xCoordinate = xCoordinate.replaceAll(" ", "");
        this.yCoordinate = yCoordinate.replaceAll(" ", "");
        // an expression that will always evaluate to ture,
        // since, you did not specify any constraints on the two location variable
        expression = "1 == 1";
        x = Integer.MAX_VALUE;
        y = Integer.MAX_VALUE;
    }

    /**
     * a constructor for only an equation(relation) between x and y
     *
     * @param expression refer to class field expression's comment
     */
    public VariableLocation(String xCoordinate, String yCoordinate, String expression) {
        this.xCoordinate = xCoordinate.replaceAll(" ", "");
        this.yCoordinate = yCoordinate.replaceAll(" ", "");
        this.expression = expression.replaceAll(" ", "");
        x = Integer.MAX_VALUE;
        y = Integer.MAX_VALUE;
    }

    /**
     * a constructor for assign only one value to one of the
     *
     * @param expression    an equivalent express as above
     * @param assignedValue a double that is deliberately assigned to either x or y
     * @param assignToX     true then  x = assignedValue; else y = assignedValue
     */
    public VariableLocation(String xCoordinate, String yCoordinate,
                            String expression, int assignedValue, boolean assignToX) {
        this.xCoordinate = xCoordinate.replaceAll(" ", "");
        this.yCoordinate = yCoordinate.replaceAll(" ", "");
        this.expression = expression.replaceAll(" ", "");
        x = assignToX ? assignedValue : Integer.MAX_VALUE;
        y = assignToX ? Integer.MAX_VALUE : assignedValue;
    }

    /**
     * This method checks whether current object's two coordinates can be replaced given two parameter
     *
     * @param beingSubstituted is the parameter that being substituted
     * @param constant         is the constant that will substitute the first parameter
     */
    void substitute(Parameter beingSubstituted, Parameter constant) {
        VariableLocation beingSubstitutedVar = (VariableLocation) beingSubstituted;
        Location constantLocation = (Location) constant;

        if (this.xCoordinate.contains(beingSubstitutedVar.xCoordinate)) {
            try {
                this.x = (Integer) new Interpreter().
                        eval(xCoordinate.replaceAll(beingSubstitutedVar.xCoordinate, Integer.toString(constantLocation.x)));
            } catch (EvalError ignored) {
            }
        }

        if (this.xCoordinate.contains(beingSubstitutedVar.yCoordinate)) {
            try {
                this.x = (Integer) new Interpreter().
                        eval(xCoordinate.replaceAll(beingSubstitutedVar.yCoordinate, Integer.toString(constantLocation.y)));
            } catch (EvalError ignored) {
            }
        }

        if (this.yCoordinate.contains(beingSubstitutedVar.yCoordinate)) {
            try {
                this.y = (Integer) new Interpreter().
                        eval(yCoordinate.replaceAll(beingSubstitutedVar.yCoordinate, Integer.toString(constantLocation.y)));
            } catch (EvalError ignored) {
            }
        }

        if (this.yCoordinate.contains(beingSubstitutedVar.xCoordinate)) {
            try {
                this.y = (Integer) new Interpreter().
                        eval(yCoordinate.replaceAll(beingSubstitutedVar.xCoordinate, Integer.toString(constantLocation.x)));
            } catch (EvalError ignored) {
            }
        }
    }

    /**
     * Check if a constant location matches with this variable location,
     * i.e., the known coordinates are equal and the relation between x and y coordinates are filed.
     *
     * @param constant a Location object
     */
    boolean matchConstant(Parameter constant) {
        if (constant.getClass() != Location.class)
            throw new RuntimeException("Error in VariableLocation class, param type invalid");

        String statement = expression;
        Location constantLocation = (Location) constant;
        // if x or y has been assigned a particular value
        // it should firstly check the particular value is the same with the Location
        if (x != Integer.MAX_VALUE && constantLocation.x != this.x)
            return false;
        if (y != Integer.MAX_VALUE && constantLocation.y != this.y)
            return false;
        statement = statement.replaceAll("x", Integer.toString(constantLocation.x));
        statement = statement.replaceAll("y", Integer.toString(constantLocation.y));
        // evaluate the String statement and return the boolean value
        try {
            return (boolean) new Interpreter().eval(statement);
        } catch (EvalError e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    Parameter copy() {
        VariableLocation copy = new VariableLocation(xCoordinate, yCoordinate, expression);
        copy.x = this.x;
        copy.y = this.y;
        return copy;
    }

    /**
     * two location variable are equals if
     * all class field are equal
     * this equals method is never used in fol package though
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        VariableLocation that = (VariableLocation) o;
        return x == that.x && y == that.y && Objects.equals(expression, that.expression) && Objects.equals(xCoordinate, that.xCoordinate) && Objects.equals(yCoordinate, that.yCoordinate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), expression, xCoordinate, yCoordinate, x, y);
    }

}