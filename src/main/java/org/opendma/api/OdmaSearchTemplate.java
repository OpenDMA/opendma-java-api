package org.opendma.api;

import org.opendma.exceptions.OdmaAccessDeniedException;

/**
 * A SearchTemplate describes a reusable search template whose content follows the OpenDMA Portable Search Template Format (OPSTF).
 */
public interface OdmaSearchTemplate extends OdmaObject {

    /**
     * Returns Display name of this search template.<br/>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_SEARCHTEMPLATENAME).getString()</code>.
     * 
     * <p>Property opendma:<b>SearchTemplateName</b>: String<br/>
     * [SingleValue] [Writable] [Required]</p>
     * 
     * @return Display name of this search template
     */
    String getSearchTemplateName();

    /**
     * Sets Display name of this search template.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_SEARCHTEMPLATENAME).setValue(value)</code>.
     * 
     * <p>Property opendma:<b>SearchTemplateName</b>: String<br/>
     * [SingleValue] [Writable] [Required]</p>
     * 
     * @param newValue
     *             The new value for Display name of this search template
     * 
     * @throws OdmaAccessDeniedException
     *             If this OdmaProperty is read-only or cannot be set by the current user
     */
    void setSearchTemplateName(String newValue) throws OdmaAccessDeniedException;

    /**
     * Returns Description of this search template.<br/>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_SEARCHTEMPLATEDESCRIPTION).getString()</code>.
     * 
     * <p>Property opendma:<b>SearchTemplateDescription</b>: String<br/>
     * [SingleValue] [Writable] [Optional]</p>
     * 
     * @return Description of this search template
     */
    String getSearchTemplateDescription();

    /**
     * Sets Description of this search template.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_SEARCHTEMPLATEDESCRIPTION).setValue(value)</code>.
     * 
     * <p>Property opendma:<b>SearchTemplateDescription</b>: String<br/>
     * [SingleValue] [Writable] [Optional]</p>
     * 
     * @param newValue
     *             The new value for Description of this search template
     * 
     * @throws OdmaAccessDeniedException
     *             If this OdmaProperty is read-only or cannot be set by the current user
     */
    void setSearchTemplateDescription(String newValue) throws OdmaAccessDeniedException;

    /**
     * Returns Search template in the OpenDMA Portable Search Template Format (OPSTF), defined in Section III.3.<br/>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_PORTABLESEARCHTEMPLATE).getContent()</code>.
     * 
     * <p>Property opendma:<b>PortableSearchTemplate</b>: Content<br/>
     * [SingleValue] [Writable] [Required]<br/>
     * The content is a JSON object in the OpenDMA Portable Search Template Format (OPSTF), defined in Section III.3. Instantiating the template with user input produces an OpenDMA Object Search Expression in the opendma:ose query language.</p>
     * 
     * @return Search template in the OpenDMA Portable Search Template Format (OPSTF), defined in Section III.3
     */
    OdmaContent getPortableSearchTemplate();

    /**
     * Sets Search template in the OpenDMA Portable Search Template Format (OPSTF), defined in Section III.3.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_PORTABLESEARCHTEMPLATE).setValue(value)</code>.
     * 
     * <p>Property opendma:<b>PortableSearchTemplate</b>: Content<br/>
     * [SingleValue] [Writable] [Required]<br/>
     * The content is a JSON object in the OpenDMA Portable Search Template Format (OPSTF), defined in Section III.3. Instantiating the template with user input produces an OpenDMA Object Search Expression in the opendma:ose query language.</p>
     * 
     * @param newValue
     *             The new value for Search template in the OpenDMA Portable Search Template Format (OPSTF), defined in Section III.3
     * 
     * @throws OdmaAccessDeniedException
     *             If this OdmaProperty is read-only or cannot be set by the current user
     */
    void setPortableSearchTemplate(OdmaContent newValue) throws OdmaAccessDeniedException;

}
