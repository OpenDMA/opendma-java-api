package org.opendma.api;


/**
 * The Holdable aspect exposes the legal holds an object is currently subject to and the corresponding hold links.
 */
public interface OdmaHoldable extends OdmaObject {

    /**
     * Returns The set of Legal Holds this object is currently subject to.<br/>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_APPLIEDLEGALHOLDS).getReferenceIterable()</code>.
     * 
     * <p>Property opendma:<b>AppliedLegalHolds</b>: Reference to LegalHold (opendma)<br/>
     * [MultiValue] [ReadOnly] [Optional]</p>
     * 
     * @return The set of Legal Holds this object is currently subject to
     */
    Iterable<OdmaLegalHold> getAppliedLegalHolds();

    /**
     * Returns Set of links between this object and the Holds this object is subject to.<br/>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_LEGALHOLDLINKS).getReferenceIterable()</code>.
     * 
     * <p>Property opendma:<b>LegalHoldLinks</b>: Reference to HoldLink (opendma)<br/>
     * [MultiValue] [ReadOnly] [Optional]</p>
     * 
     * @return Set of links between this object and the Holds this object is subject to
     */
    Iterable<OdmaHoldLink> getLegalHoldLinks();

}
