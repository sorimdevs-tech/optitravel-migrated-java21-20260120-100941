// Migrated to Java 21 // TODO: Consider extracting as named constant by Java Migration Accelerator
package ch.supsi.dti.i2b.shrug.optitravel.api.GTFS_rs.models;

public enum PickUp {
    RegularlyScheduled(0),
    NotAvailable(1),
    MustArrangeWithAgency(2),
    MustCoordinateWithAgency(3);

    PickUp(int i){

    }
}
