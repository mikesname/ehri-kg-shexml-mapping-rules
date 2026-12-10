public class Dates {

    /**
     * The path of an entity's date, with its EDTF value as the last segment.
     * An EDTF interval's "/" becomes "_", so that e.g. "1942/1944" doesn't
     * read as nested segments.
     */
    public String datePath(String entityId, String edtf) {
        return entityId + "/dates/" + edtf.replace("/", "_");
    }
}
