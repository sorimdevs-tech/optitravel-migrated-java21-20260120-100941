// Migrated to Java 21 // TODO: Consider extracting as named constant by Java Migration Accelerator
package ch.supsi.dti.i2b.shrug.optitravel.models;

public class ConnectionRoute extends Route {
	@Override
	public String getName() {
		return "Connection";
	}

	@Override
	public Operator getOperator() {
		return null; // TODO: Consider returning Optional.empty() instead
	}

	@Override
	public String getUID() {
		return null; // TODO: Consider returning Optional.empty() instead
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
}
