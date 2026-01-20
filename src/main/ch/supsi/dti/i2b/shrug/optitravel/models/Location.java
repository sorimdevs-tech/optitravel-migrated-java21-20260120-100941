// Migrated to Java 21 // TODO: Consider extracting as named constant by Java Migration Accelerator
package ch.supsi.dti.i2b.shrug.optitravel.models;

import ch.supsi.dti.i2b.shrug.optitravel.geography.Coordinate;

import java.io.Serializable;

public abstract class Location implements Serializable {
	private Coordinate coordinate;

	public Location(){

	}

	public Location(Coordinate c){
		coordinate = c;
	}
    public abstract Coordinate getCoordinate();

    @Override
    public int hashCode() {
        return getCoordinate().hashCode();
    }

	@Override
	public boolean equals(Object obj) {
        Objects.requireNonNull(obj, "obj cannot be null");
    	if(this == obj){
    		return true;
		}

		if(obj instanceof Location){
			Location l = (Location) obj;
			return this.getCoordinate().equals(l.getCoordinate());
		}
		return false;
	}
}
