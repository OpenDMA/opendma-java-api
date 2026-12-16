package org.opendma.api;

import org.opendma.exceptions.OdmaAccessDeniedException;

/**
 * A HoldLink represents the link between a legal hold and an object subject to that hold.
 */
public interface OdmaHoldLink extends OdmaObject {

    /**
     * Returns The Legal Hold that owns this Link.<br/>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_LEGALHOLD).getReference()</code>.
     * 
     * <p>Property opendma:<b>LegalHold</b>: Reference to LegalHold (opendma)<br/>
     * [SingleValue] [Writable] [Required]</p>
     * 
     * @return The Legal Hold that owns this Link
     */
    OdmaLegalHold getLegalHold();

    /**
     * Sets The Legal Hold that owns this Link.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_LEGALHOLD).setValue(value)</code>.
     * 
     * <p>Property opendma:<b>LegalHold</b>: Reference to LegalHold (opendma)<br/>
     * [SingleValue] [Writable] [Required]</p>
     * 
     * @param newValue
     *             The new value for The Legal Hold that owns this Link
     * 
     * @throws OdmaAccessDeniedException
     *             If this OdmaProperty is read-only or cannot be set by the current user
     */
    void setLegalHold(OdmaLegalHold newValue) throws OdmaAccessDeniedException;

    /**
     * Returns The object under legal hold.<br/>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_HOLDOBJECT).getReference()</code>.
     * 
     * <p>Property opendma:<b>HoldObject</b>: Reference to Holdable (opendma)<br/>
     * [SingleValue] [Writable] [Required]</p>
     * 
     * @return The object under legal hold
     */
    OdmaHoldable getHoldObject();

    /**
     * Sets The object under legal hold.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_HOLDOBJECT).setValue(value)</code>.
     * 
     * <p>Property opendma:<b>HoldObject</b>: Reference to Holdable (opendma)<br/>
     * [SingleValue] [Writable] [Required]</p>
     * 
     * @param newValue
     *             The new value for The object under legal hold
     * 
     * @throws OdmaAccessDeniedException
     *             If this OdmaProperty is read-only or cannot be set by the current user
     */
    void setHoldObject(OdmaHoldable newValue) throws OdmaAccessDeniedException;

}
