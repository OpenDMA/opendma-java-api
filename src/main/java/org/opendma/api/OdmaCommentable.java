package org.opendma.api;


/**
 * The Commentable aspect exposes the notes associated with an object.
 */
public interface OdmaCommentable extends OdmaObject {

    /**
     * Returns Set of notes associated with this object.<br/>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_NOTES).getReferenceIterable()</code>.
     * 
     * <p>Property opendma:<b>Notes</b>: Reference to Note (opendma)<br/>
     * [MultiValue] [ReadOnly] [Optional]</p>
     * 
     * @return Set of notes associated with this object
     */
    Iterable<OdmaNote> getNotes();

}
