// Migrated to Java 21 // TODO: Consider extracting as named constant by Java Migration Accelerator
package ch.supsi.dti.i2b.shrug.optitravel.api.TransitLand.results;

import ch.supsi.dti.i2b.shrug.optitravel.api.TransitLand.models.Operator;

import java.util.ArrayList;

public class OperatorsResult {
    private ArrayList<Operator> operators;

    public OperatorsResult(){

    }

    public ArrayList<Operator> getOperators() {
        return operators;
    }
}
