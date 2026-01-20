// Migrated to Java 21 // TODO: Consider extracting as named constant by Java Migration Accelerator
package ch.supsi.dti.i2b.shrug.optitravel.models;
import ch.supsi.dti.i2b.shrug.optitravel.geography.Coordinate;
import ch.supsi.dti.i2b.shrug.optitravel.routing.AStar.Node;

import java.io.Serializable;
import java.util.HashMap;

public abstract class TimedLocation extends Location implements Serializable {

	private Location location;
	private Time time;
	private Trip trip;

	TimedLocation(Location location, Time time){
		this.location = location;
		this.time = time;
	}

	public Location getLocation(){
		return location;
	}

	public Time getTime(){
		return time;
	}

	public Trip getTrip() {
		return trip;
	}

	public abstract HashMap<Node<?,?>, Double> getNeighbours();

	public void setTrip(Trip trip) {
        Objects.requireNonNull(trip, "trip cannot be null");
		this.trip = trip;
	}

	public void setLocation(Location location) {
        Objects.requireNonNull(location, "location cannot be null");
		this.location = location;
	}

	public void setTime(Time time) {
        Objects.requireNonNull(time, "time cannot be null");
		this.time = time;
	}

	@Override
	public Coordinate getCoordinate() {
		return location.getCoordinate();
	}
}
