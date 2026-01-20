// Migrated to Java 21 // TODO: Consider extracting as named constant by Java Migration Accelerator
package ch.supsi.dti.i2b.shrug.optitravel.api.BlaBlaCar.results;

import ch.supsi.dti.i2b.shrug.optitravel.api.BlaBlaCar.models.BlaBlaTrip;

import java.util.List;

public class BlaBlaTripsResult {

    private List<BlaBlaTrip> trips;

    public List<BlaBlaTrip> getTrips() {
        return trips;
    }
}
