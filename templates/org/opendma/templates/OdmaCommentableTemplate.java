package org.opendma.templates;

import org.opendma.api.OdmaCommentable;
import org.opendma.api.OdmaCommonNames;
import org.opendma.exceptions.OdmaInvalidDataTypeException;
import org.opendma.exceptions.OdmaPropertyNotFoundException;
import org.opendma.exceptions.OdmaRuntimeException;
import org.opendma.api.OdmaNote;

/**
 * Template implementation of the interface <code>{@link OdmaCommentable}</code>.<p>
 * 
 * The Commentable aspect exposes the notes associated with an object.
 */
public class OdmaCommentableTemplate extends OdmaObjectTemplate implements OdmaCommentable {

    // ----- Object specific property access -------------------------------------------------------

    // CHECKTEMPLATE: the following code has most likely been copied from a class template. Make sure to keep this code up to date!
    // The following template code is available as OdmaCommentableTemplate

    /**
     * Returns Set of notes associated with this object.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_NOTES).getReferenceIterable()</code>.
     * 
     * <p>Property opendma:<b>Notes</b>: Reference to Note (opendma)<br/>
     * [MultiValue] [ReadOnly] [Optional]</p>
     * 
     * @return Set of notes associated with this object
     */
     @SuppressWarnings("unchecked")
    public Iterable<OdmaNote> getNotes() {
        try {
            return (Iterable<OdmaNote>)getProperty(OdmaCommonNames.PROPERTY_NOTES).getReferenceIterable();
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
