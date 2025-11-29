package drone.deliverstrategy;

/**
 * Stores the metadata of the package, indicating whether the package is heavy or fragile.
 * <p>
 * Instances of this class are generally used to cooperate with package delivery strategies (such as decorator mode) to determine the specific transportation method of the drone.
 */
public class MetaParcelData {

    private boolean  isHeavy;
    private boolean isFragile;

    public MetaParcelData(boolean isHeavy, boolean isFragile) {
        this.isHeavy =  isHeavy;
        this.isFragile = isFragile;
    }

    public boolean isHeavy() {
        return isHeavy;
    }

    public void setHeavy(boolean heavy) {
        isHeavy = heavy;
    }

    public boolean isFragile() {
        return isFragile;
    }

    public void setFragile(boolean fragile) {
        isFragile = fragile;
    }
}
