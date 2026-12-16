package org.opendma.api;

import org.opendma.exceptions.OdmaAccessDeniedException;

/**
 * A Note represents a textual note associated with a commentable object and defines its ordering among the notes of that object.
 */
public interface OdmaNote extends OdmaObject {

    /**
     * Returns Plain text of this note.<br/>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_NOTETEXT).getString()</code>.
     * 
     * <p>Property opendma:<b>NoteText</b>: String<br/>
     * [SingleValue] [Writable] [Optional]<br/>
     * Implementations supporting rich text formats such as HTML or Markdown must also make the plain text available through this property.</p>
     * 
     * @return Plain text of this note
     */
    String getNoteText();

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
    void setNoteText(String newValue) throws OdmaAccessDeniedException;

    /**
     * Returns Defines the note's ordering among the other notes of the same commentable object.<br/>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_NOTEORDER).getInteger()</code>.
     * 
     * <p>Property opendma:<b>NoteOrder</b>: Integer<br/>
     * [SingleValue] [Writable] [Required]</p>
     * 
     * @return Defines the note's ordering among the other notes of the same commentable object
     */
    Integer getNoteOrder();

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
    void setNoteOrder(Integer newValue) throws OdmaAccessDeniedException;

}
