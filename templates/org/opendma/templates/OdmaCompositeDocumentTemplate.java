package org.opendma.templates;

import org.opendma.api.OdmaCompositeDocument;
import org.opendma.api.OdmaCommonNames;
import org.opendma.exceptions.OdmaInvalidDataTypeException;
import org.opendma.exceptions.OdmaPropertyNotFoundException;
import org.opendma.exceptions.OdmaRuntimeException;
import org.opendma.api.OdmaDocument;
import org.opendma.api.OdmaComponentLink;

/**
 * Template implementation of the interface <code>{@link OdmaCompositeDocument}</code>.<p>
 * 
 * A CompositeDocument extends Document with relationships to component documents. ComponentLinks is the authoritative relationship; Components is a derived property for convenience. Component links are not guaranteed to be loop free.
 */
public class OdmaCompositeDocumentTemplate extends OdmaDocumentTemplate implements OdmaCompositeDocument {

    // ----- Object specific property access -------------------------------------------------------

    // CHECKTEMPLATE: the following code has most likely been copied from a class template. Make sure to keep this code up to date!
    // The following template code is available as OdmaCompositeDocumentTemplate

    /**
     * Returns Set of directly contained/referenced child documents.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_COMPONENTS).getReferenceIterable()</code>.
     * 
     * <p>Property opendma:<b>Components</b>: Reference to Document (opendma)<br/>
     * [MultiValue] [ReadOnly] [Optional]<br/>
     * This is a derived convenience property. The authoritative relationships are exposed by opendma:ComponentLinks.</p>
     * 
     * @return Set of directly contained/referenced child documents
     */
     @SuppressWarnings("unchecked")
    public Iterable<OdmaDocument> getComponents() {
        try {
            return (Iterable<OdmaDocument>)getProperty(OdmaCommonNames.PROPERTY_COMPONENTS).getReferenceIterable();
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
     * Returns Set of links between this Composite Document and the contained documents.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_COMPONENTLINKS).getReferenceIterable()</code>.
     * 
     * <p>Property opendma:<b>ComponentLinks</b>: Reference to ComponentLink (opendma)<br/>
     * [MultiValue] [ReadOnly] [Optional]<br/>
     * These links define the authoritative component relationships. They are not guaranteed to be loop free.</p>
     * 
     * @return Set of links between this Composite Document and the contained documents
     */
     @SuppressWarnings("unchecked")
    public Iterable<OdmaComponentLink> getComponentLinks() {
        try {
            return (Iterable<OdmaComponentLink>)getProperty(OdmaCommonNames.PROPERTY_COMPONENTLINKS).getReferenceIterable();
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
