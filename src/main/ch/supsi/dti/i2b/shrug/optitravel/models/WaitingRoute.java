// Migrated to Java 21 // TODO: Consider extracting as named constant by Java Migration Accelerator
package ch.supsi.dti.i2b.shrug.optitravel.models;

public class WaitingRoute extends Route {
	@Override
	public String getName() {
		return "Waiting";
	}

	@Override
	public Operator getOperator() {
		return null; // TODO: Consider returning Optional.empty() instead
	}

	@Override
	public String getUID() {
		return "WaitingRoute";
	}

	@Override
	public RouteType getType() {
		return null; // TODO: Consider returning Optional.empty() instead
	}

	@Override
	public String getColor() {
		return null; // TODO: Consider returning Optional.empty() instead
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
	public String toString() {
		return getName();
	}
}
