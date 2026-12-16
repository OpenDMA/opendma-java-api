package org.opendma.templates;

import org.opendma.api.OdmaNote;
import org.opendma.api.OdmaCommonNames;
import org.opendma.exceptions.OdmaInvalidDataTypeException;
import org.opendma.exceptions.OdmaPropertyNotFoundException;
import org.opendma.exceptions.OdmaRuntimeException;
import org.opendma.exceptions.OdmaAccessDeniedException;

/**
 * Template implementation of the interface <code>{@link OdmaNote}</code>.<p>
 * 
 * A Note represents a textual note associated with a commentable object and defines its ordering among the notes of that object.
 */
public class OdmaNoteTemplate extends OdmaObjectTemplate implements OdmaNote {

    // ----- Object specific property access -------------------------------------------------------

    // CHECKTEMPLATE: the following code has most likely been copied from a class template. Make sure to keep this code up to date!
    // The following template code is available as OdmaNoteTemplate

    /**
     * Returns Plain text of this note.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_NOTETEXT).getString()</code>.
     * 
     * <p>Property opendma:<b>NoteText</b>: String<br/>
     * [SingleValue] [Writable] [Optional]<br/>
     * Implementations supporting rich text formats such as HTML or Markdown must also make the plain text available through this property.</p>
     * 
     * @return Plain text of this note
     */
    public String getNoteText() {
        try {
            return getProperty(OdmaCommonNames.PROPERTY_NOTETEXT).getString();
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

    /**
     * Sets Plain text of this note.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_NOTETEXT).setValue(value)</code>.
     * 
     * <p>Property opendma:<b>NoteText</b>: String<br/>
     * [SingleValue] [Writable] [Optional]<br/>
     * Implementations supporting rich text formats such as HTML or Markdown must also make the plain text available through this property.</p>
     * 
     * @param newValue
     *             The new value for Plain text of this note
     * 
     * @throws OdmaAccessDeniedException
     *             If this OdmaProperty is read-only or cannot be set by the current user
     */
    public void setNoteText(String newValue) throws OdmaAccessDeniedException {
        try {
            getProperty(OdmaCommonNames.PROPERTY_NOTETEXT).setValue(newValue);
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

    /**
     * Returns Defines the note's ordering among the other notes of the same commentable object.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_NOTEORDER).getInteger()</code>.
     * 
     * <p>Property opendma:<b>NoteOrder</b>: Integer<br/>
     * [SingleValue] [Writable] [Required]</p>
     * 
     * @return Defines the note's ordering among the other notes of the same commentable object
     */
    public Integer getNoteOrder() {
        try {
            return getProperty(OdmaCommonNames.PROPERTY_NOTEORDER).getInteger();
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

    /**
     * Sets Defines the note's ordering among the other notes of the same commentable object.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_NOTEORDER).setValue(value)</code>.
     * 
     * <p>Property opendma:<b>NoteOrder</b>: Integer<br/>
     * [SingleValue] [Writable] [Required]</p>
     * 
     * @param newValue
     *             The new value for Defines the note's ordering among the other notes of the same commentable object
     * 
     * @throws OdmaAccessDeniedException
     *             If this OdmaProperty is read-only or cannot be set by the current user
     */
    public void setNoteOrder(Integer newValue) throws OdmaAccessDeniedException {
        try {
            getProperty(OdmaCommonNames.PROPERTY_NOTEORDER).setValue(newValue);
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

}
