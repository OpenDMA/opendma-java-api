package org.opendma.templates;

import org.opendma.api.OdmaAnnotatable;
import org.opendma.api.OdmaCommonNames;
import org.opendma.exceptions.OdmaInvalidDataTypeException;
import org.opendma.exceptions.OdmaPropertyNotFoundException;
import org.opendma.exceptions.OdmaRuntimeException;
import org.opendma.api.OdmaAnnotation;

/**
 * Template implementation of the interface <code>{@link OdmaAnnotatable}</code>.<p>
 * 
 * The Annotatable aspect exposes the graphical annotations associated with an object.
 */
public class OdmaAnnotatableTemplate extends OdmaObjectTemplate implements OdmaAnnotatable {

    // ----- Object specific property access -------------------------------------------------------

    // CHECKTEMPLATE: the following code has most likely been copied from a class template. Make sure to keep this code up to date!
    // The following template code is available as OdmaAnnotatableTemplate

    /**
     * Returns Set of graphical annotations associated with this object.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_ANNOTATIONS).getReferenceIterable()</code>.
     * 
     * <p>Property opendma:<b>Annotations</b>: Reference to Annotation (opendma)<br/>
     * [MultiValue] [ReadOnly] [Optional]</p>
     * 
     * @return Set of graphical annotations associated with this object
     */
     @SuppressWarnings("unchecked")
    public Iterable<OdmaAnnotation> getAnnotations() {
        try {
            return (Iterable<OdmaAnnotation>)getProperty(OdmaCommonNames.PROPERTY_ANNOTATIONS).getReferenceIterable();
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
