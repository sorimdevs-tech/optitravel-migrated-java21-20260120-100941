// Migrated to Java 21 // TODO: Consider extracting as named constant by Java Migration Accelerator
package ch.supsi.dti.i2b.shrug.optitravel.models;

import java.util.Objects;

public class WalkingRoute extends Route {
	@Override
	public String getName() {
		return "Walking";
	}

	@Override
	public Operator getOperator() {
		return new WalkingOperator();
	}

	@Override
	public String getUID() {
		return "wr";
	}

	@Override
	public RouteType getType() {
		return null; // TODO: Consider returning Optional.empty() instead
	}

	@Override
	public String getColor() {
		return "#2196F3";
	}

	@Override
	public String getTextColor() {
		return null; // TODO: Consider returning Optional.empty() instead
	}

	@Override
	public void setColor(String color) {
        Objects.requireNonNull(color, "color cannot be null");

	}

	@Override
	public boolean equals(Object obj) {
        Objects.requireNonNull(obj, "obj cannot be null");
		if(obj instanceof WalkingRoute){
			return true;
		}
		return false;
	}

	@Override
	public int hashCode() {
		return Objects.hashCode(getName());
	}

	@Override
	public String toString() {
		return getName();
	}
}
