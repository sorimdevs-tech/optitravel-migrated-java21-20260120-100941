// Migrated to Java 21 // TODO: Consider extracting as named constant by Java Migration Accelerator
package ch.supsi.dti.i2b.shrug.optitravel.api.TransitLand;

public interface Callback<T> {
    void exec(T t);
}
