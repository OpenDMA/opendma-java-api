package org.opendma.templates;

import org.opendma.api.OdmaHoldable;
import org.opendma.api.OdmaCommonNames;
import org.opendma.exceptions.OdmaInvalidDataTypeException;
import org.opendma.exceptions.OdmaPropertyNotFoundException;
import org.opendma.exceptions.OdmaRuntimeException;
import org.opendma.api.OdmaLegalHold;
import org.opendma.api.OdmaHoldLink;

/**
 * Template implementation of the interface <code>{@link OdmaHoldable}</code>.<p>
 * 
 * The Holdable aspect exposes the legal holds an object is currently subject to and the corresponding hold links.
 */
public class OdmaHoldableTemplate extends OdmaObjectTemplate implements OdmaHoldable {

    // ----- Object specific property access -------------------------------------------------------

    // CHECKTEMPLATE: the following code has most likely been copied from a class template. Make sure to keep this code up to date!
    // The following template code is available as OdmaHoldableTemplate

    /**
     * Returns The set of Legal Holds this object is currently subject to.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_APPLIEDLEGALHOLDS).getReferenceIterable()</code>.
     * 
     * <p>Property opendma:<b>AppliedLegalHolds</b>: Reference to LegalHold (opendma)<br/>
     * [MultiValue] [ReadOnly] [Optional]</p>
     * 
     * @return The set of Legal Holds this object is currently subject to
     */
     @SuppressWarnings("unchecked")
    public Iterable<OdmaLegalHold> getAppliedLegalHolds() {
        try {
            return (Iterable<OdmaLegalHold>)getProperty(OdmaCommonNames.PROPERTY_APPLIEDLEGALHOLDS).getReferenceIterable();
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
     * Returns Set of links between this object and the Holds this object is subject to.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_LEGALHOLDLINKS).getReferenceIterable()</code>.
     * 
     * <p>Property opendma:<b>LegalHoldLinks</b>: Reference to HoldLink (opendma)<br/>
     * [MultiValue] [ReadOnly] [Optional]</p>
     * 
     * @return Set of links between this object and the Holds this object is subject to
     */
     @SuppressWarnings("unchecked")
    public Iterable<OdmaHoldLink> getLegalHoldLinks() {
        try {
            return (Iterable<OdmaHoldLink>)getProperty(OdmaCommonNames.PROPERTY_LEGALHOLDLINKS).getReferenceIterable();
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
