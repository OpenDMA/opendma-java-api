package org.opendma.templates;

import org.opendma.api.OdmaRenditionable;
import org.opendma.api.OdmaCommonNames;
import org.opendma.exceptions.OdmaInvalidDataTypeException;
import org.opendma.exceptions.OdmaPropertyNotFoundException;
import org.opendma.exceptions.OdmaRuntimeException;
import org.opendma.api.OdmaRendition;

/**
 * Template implementation of the interface <code>{@link OdmaRenditionable}</code>.<p>
 * 
 * The Renditionable aspect exposes the renditions derived from an object.
 */
public class OdmaRenditionableTemplate extends OdmaObjectTemplate implements OdmaRenditionable {

    // ----- Object specific property access -------------------------------------------------------

    // CHECKTEMPLATE: the following code has most likely been copied from a class template. Make sure to keep this code up to date!
    // The following template code is available as OdmaRenditionableTemplate

    /**
     * Returns Set of renditions derived from this object.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_RENDITIONS).getReferenceIterable()</code>.
     * 
     * <p>Property opendma:<b>Renditions</b>: Reference to Rendition (opendma)<br/>
     * [MultiValue] [ReadOnly] [Optional]</p>
     * 
     * @return Set of renditions derived from this object
     */
     @SuppressWarnings("unchecked")
    public Iterable<OdmaRendition> getRenditions() {
        try {
            return (Iterable<OdmaRendition>)getProperty(OdmaCommonNames.PROPERTY_RENDITIONS).getReferenceIterable();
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
