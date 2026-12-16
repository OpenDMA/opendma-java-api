package org.opendma.templates;

import org.opendma.api.OdmaLegalHold;
import org.opendma.api.OdmaCommonNames;
import org.opendma.exceptions.OdmaInvalidDataTypeException;
import org.opendma.exceptions.OdmaPropertyNotFoundException;
import org.opendma.exceptions.OdmaRuntimeException;
import org.opendma.exceptions.OdmaAccessDeniedException;
import org.opendma.api.OdmaHoldable;
import org.opendma.api.OdmaHoldLink;

/**
 * Template implementation of the interface <code>{@link OdmaLegalHold}</code>.<p>
 * 
 * A LegalHold describes a legal hold and its relationships to the objects currently subject to that hold.
 */
public class OdmaLegalHoldTemplate extends OdmaObjectTemplate implements OdmaLegalHold {

    // ----- Object specific property access -------------------------------------------------------

    // CHECKTEMPLATE: the following code has most likely been copied from a class template. Make sure to keep this code up to date!
    // The following template code is available as OdmaLegalHoldTemplate

    /**
     * Returns Display title of the hold.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_HOLDTITLE).getString()</code>.
     * 
     * <p>Property opendma:<b>HoldTitle</b>: String<br/>
     * [SingleValue] [Writable] [Required]</p>
     * 
     * @return Display title of the hold
     */
    public String getHoldTitle() {
        try {
            return getProperty(OdmaCommonNames.PROPERTY_HOLDTITLE).getString();
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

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
    public void setHoldTitle(String newValue) throws OdmaAccessDeniedException {
        try {
            getProperty(OdmaCommonNames.PROPERTY_HOLDTITLE).setValue(newValue);
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

    /**
     * Returns Explanatory text describing the reason, case, or purpose of the hold.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_HOLDDESCRIPTION).getString()</code>.
     * 
     * <p>Property opendma:<b>HoldDescription</b>: String<br/>
     * [SingleValue] [Writable] [Optional]</p>
     * 
     * @return Explanatory text describing the reason, case, or purpose of the hold
     */
    public String getHoldDescription() {
        try {
            return getProperty(OdmaCommonNames.PROPERTY_HOLDDESCRIPTION).getString();
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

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
    public void setHoldDescription(String newValue) throws OdmaAccessDeniedException {
        try {
            getProperty(OdmaCommonNames.PROPERTY_HOLDDESCRIPTION).setValue(newValue);
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

    /**
     * Returns Set of objects currently subject to the hold.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_HOLDOBJECTS).getReferenceIterable()</code>.
     * 
     * <p>Property opendma:<b>HoldObjects</b>: Reference to Holdable (opendma)<br/>
     * [MultiValue] [ReadOnly] [Optional]</p>
     * 
     * @return Set of objects currently subject to the hold
     */
     @SuppressWarnings("unchecked")
    public Iterable<OdmaHoldable> getHoldObjects() {
        try {
            return (Iterable<OdmaHoldable>)getProperty(OdmaCommonNames.PROPERTY_HOLDOBJECTS).getReferenceIterable();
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
     * Returns Set of links between this Hold and the objects under hold.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_HOLDLINKS).getReferenceIterable()</code>.
     * 
     * <p>Property opendma:<b>HoldLinks</b>: Reference to HoldLink (opendma)<br/>
     * [MultiValue] [ReadOnly] [Optional]</p>
     * 
     * @return Set of links between this Hold and the objects under hold
     */
     @SuppressWarnings("unchecked")
    public Iterable<OdmaHoldLink> getHoldLinks() {
        try {
            return (Iterable<OdmaHoldLink>)getProperty(OdmaCommonNames.PROPERTY_HOLDLINKS).getReferenceIterable();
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

}
