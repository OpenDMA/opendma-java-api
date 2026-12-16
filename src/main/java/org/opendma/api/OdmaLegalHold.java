package org.opendma.api;

import org.opendma.exceptions.OdmaAccessDeniedException;

/**
 * A LegalHold describes a legal hold and its relationships to the objects currently subject to that hold.
 */
public interface OdmaLegalHold extends OdmaObject {

    /**
     * Returns Display title of the hold.<br/>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_HOLDTITLE).getString()</code>.
     * 
     * <p>Property opendma:<b>HoldTitle</b>: String<br/>
     * [SingleValue] [Writable] [Required]</p>
     * 
     * @return Display title of the hold
     */
    String getHoldTitle();

    /**
     * Sets Display title of the hold.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_HOLDTITLE).setValue(value)</code>.
     * 
     * <p>Property opendma:<b>HoldTitle</b>: String<br/>
     * [SingleValue] [Writable] [Required]</p>
     * 
     * @param newValue
     *             The new value for Display title of the hold
     * 
     * @throws OdmaAccessDeniedException
     *             If this OdmaProperty is read-only or cannot be set by the current user
     */
    void setHoldTitle(String newValue) throws OdmaAccessDeniedException;

    /**
     * Returns Explanatory text describing the reason, case, or purpose of the hold.<br/>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_HOLDDESCRIPTION).getString()</code>.
     * 
     * <p>Property opendma:<b>HoldDescription</b>: String<br/>
     * [SingleValue] [Writable] [Optional]</p>
     * 
     * @return Explanatory text describing the reason, case, or purpose of the hold
     */
    String getHoldDescription();

    /**
     * Sets Explanatory text describing the reason, case, or purpose of the hold.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_HOLDDESCRIPTION).setValue(value)</code>.
     * 
     * <p>Property opendma:<b>HoldDescription</b>: String<br/>
     * [SingleValue] [Writable] [Optional]</p>
     * 
     * @param newValue
     *             The new value for Explanatory text describing the reason, case, or purpose of the hold
     * 
     * @throws OdmaAccessDeniedException
     *             If this OdmaProperty is read-only or cannot be set by the current user
     */
    void setHoldDescription(String newValue) throws OdmaAccessDeniedException;

    /**
     * Returns Set of objects currently subject to the hold.<br/>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_HOLDOBJECTS).getReferenceIterable()</code>.
     * 
     * <p>Property opendma:<b>HoldObjects</b>: Reference to Holdable (opendma)<br/>
     * [MultiValue] [ReadOnly] [Optional]</p>
     * 
     * @return Set of objects currently subject to the hold
     */
    Iterable<OdmaHoldable> getHoldObjects();

    /**
     * Returns Set of links between this Hold and the objects under hold.<br/>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_HOLDLINKS).getReferenceIterable()</code>.
     * 
     * <p>Property opendma:<b>HoldLinks</b>: Reference to HoldLink (opendma)<br/>
     * [MultiValue] [ReadOnly] [Optional]</p>
     * 
     * @return Set of links between this Hold and the objects under hold
     */
    Iterable<OdmaHoldLink> getHoldLinks();

}
