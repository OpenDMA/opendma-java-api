package org.opendma.templates;

import org.opendma.api.OdmaHoldLink;
import org.opendma.api.OdmaCommonNames;
import org.opendma.exceptions.OdmaInvalidDataTypeException;
import org.opendma.exceptions.OdmaPropertyNotFoundException;
import org.opendma.exceptions.OdmaRuntimeException;
import org.opendma.api.OdmaLegalHold;
import org.opendma.exceptions.OdmaAccessDeniedException;
import org.opendma.api.OdmaHoldable;

/**
 * Template implementation of the interface <code>{@link OdmaHoldLink}</code>.<p>
 * 
 * A HoldLink represents the link between a legal hold and an object subject to that hold.
 */
public class OdmaHoldLinkTemplate extends OdmaObjectTemplate implements OdmaHoldLink {

    // ----- Object specific property access -------------------------------------------------------

    // CHECKTEMPLATE: the following code has most likely been copied from a class template. Make sure to keep this code up to date!
    // The following template code is available as OdmaHoldLinkTemplate

    /**
     * Returns The Legal Hold that owns this Link.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_LEGALHOLD).getReference()</code>.
     * 
     * <p>Property opendma:<b>LegalHold</b>: Reference to LegalHold (opendma)<br/>
     * [SingleValue] [Writable] [Required]</p>
     * 
     * @return The Legal Hold that owns this Link
     */
    public OdmaLegalHold getLegalHold() {
        try {
            return (OdmaLegalHold)getProperty(OdmaCommonNames.PROPERTY_LEGALHOLD).getReference();
        }
        catch(ClassCastException cce) {
            throw new OdmaRuntimeException("Invalid data type of system property",cce);
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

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
    public void setLegalHold(OdmaLegalHold newValue) throws OdmaAccessDeniedException {
        try {
            getProperty(OdmaCommonNames.PROPERTY_LEGALHOLD).setValue(newValue);
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

    /**
     * Returns The object under legal hold.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_HOLDOBJECT).getReference()</code>.
     * 
     * <p>Property opendma:<b>HoldObject</b>: Reference to Holdable (opendma)<br/>
     * [SingleValue] [Writable] [Required]</p>
     * 
     * @return The object under legal hold
     */
    public OdmaHoldable getHoldObject() {
        try {
            return (OdmaHoldable)getProperty(OdmaCommonNames.PROPERTY_HOLDOBJECT).getReference();
        }
        catch(ClassCastException cce) {
            throw new OdmaRuntimeException("Invalid data type of system property",cce);
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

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
    public void setHoldObject(OdmaHoldable newValue) throws OdmaAccessDeniedException {
        try {
            getProperty(OdmaCommonNames.PROPERTY_HOLDOBJECT).setValue(newValue);
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

}
