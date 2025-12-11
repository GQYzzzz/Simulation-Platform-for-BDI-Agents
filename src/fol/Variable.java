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
 * This class represent an unknown constant
 * e.g., Know(X, Arithmetic), X is a Variable while Arithmetic is a known Constant
 */
public class Variable extends Parameter {
    /**
     * @param variableName the Name for this Variable, e.g., "X" or "Y"
     */
    public Variable(String variableName) {
        this.name = variableName;
    }

    public Variable() {
    }

    @Override
    Parameter copy() {
        return new Variable(name);
    }
}