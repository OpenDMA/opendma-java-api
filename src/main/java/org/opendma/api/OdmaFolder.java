package org.opendma.api;

import org.opendma.exceptions.OdmaAccessDeniedException;

/**
 * The <i>Folder</i> specific version of the <code>{@link OdmaContainer}</code> interface
 * offering short-cuts to all defined OpenDMA properties.
 * 
 * A Folder is an extension of the Container forming one single rooted loop-free tree.
 */
public interface OdmaFolder extends OdmaContainer {

    /**
     * Returns the parent folder this folder is contained in.<br/>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_PARENT).getReference()</code>.
     * 
     * <p>Property opendma:<b>Parent</b>: Reference to Folder (opendma)<br/>
     * [SingleValue] [Writable] [Optional]<br/>
     * Following this property from folder object to folder object will ultimately lead to the single root folder of the Repository. This is the only folder having a null value for this property</p>
     * 
     * @return the parent folder this folder is contained in
     */
    OdmaFolder getParent();

    /**
     * Sets the parent folder this folder is contained in.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_PARENT).setValue(value)</code>.
     * 
     * <p>Property opendma:<b>Parent</b>: Reference to Folder (opendma)<br/>
     * [SingleValue] [Writable] [Optional]<br/>
     * Following this property from folder object to folder object will ultimately lead to the single root folder of the Repository. This is the only folder having a null value for this property</p>
     * 
     * @param newValue
     *             The new value for the parent folder this folder is contained in
     * 
     * @throws OdmaAccessDeniedException
     *             If this OdmaProperty is read-only or cannot be set by the current user
     */
    void setParent(OdmaFolder newValue) throws OdmaAccessDeniedException;

    /**
     * Returns Set of folders considered subfolders of this folder.<br/>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_SUBFOLDERS).getReferenceIterable()</code>.
     * 
     * <p>Property opendma:<b>SubFolders</b>: Reference to Folder (opendma)<br/>
     * [MultiValue] [ReadOnly] [Optional]<br/>
     * Folders whose opendma:Parent references this folder should appear in this set. It may also contain folders with a different opendma:Parent to represent secondary or alternative parent relationships. The graph formed by all opendma:SubFolders references must be acyclic: no folder may be reachable from itself by following these references. A traversal may encounter the same folder through multiple paths. It is undefined whether these folders also appear in opendma:Containees or have corresponding association objects in opendma:Associations.</p>
     * 
     * @return Set of folders considered subfolders of this folder
     */
    Iterable<OdmaFolder> getSubFolders();

}
