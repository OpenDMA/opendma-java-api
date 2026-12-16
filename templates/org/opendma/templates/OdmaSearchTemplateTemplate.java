package org.opendma.templates;

import org.opendma.api.OdmaSearchTemplate;
import org.opendma.api.OdmaCommonNames;
import org.opendma.exceptions.OdmaInvalidDataTypeException;
import org.opendma.exceptions.OdmaPropertyNotFoundException;
import org.opendma.exceptions.OdmaRuntimeException;
import org.opendma.exceptions.OdmaAccessDeniedException;
import org.opendma.api.OdmaContent;

/**
 * Template implementation of the interface <code>{@link OdmaSearchTemplate}</code>.<p>
 * 
 * A SearchTemplate describes a reusable search template whose content follows the OpenDMA Portable Search Template Format (OPSTF).
 */
public class OdmaSearchTemplateTemplate extends OdmaObjectTemplate implements OdmaSearchTemplate {

    // ----- Object specific property access -------------------------------------------------------

    // CHECKTEMPLATE: the following code has most likely been copied from a class template. Make sure to keep this code up to date!
    // The following template code is available as OdmaSearchTemplateTemplate

    /**
     * Returns Display name of this search template.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_SEARCHTEMPLATENAME).getString()</code>.
     * 
     * <p>Property opendma:<b>SearchTemplateName</b>: String<br/>
     * [SingleValue] [Writable] [Required]</p>
     * 
     * @return Display name of this search template
     */
    public String getSearchTemplateName() {
        try {
            return getProperty(OdmaCommonNames.PROPERTY_SEARCHTEMPLATENAME).getString();
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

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
    public void setSearchTemplateName(String newValue) throws OdmaAccessDeniedException {
        try {
            getProperty(OdmaCommonNames.PROPERTY_SEARCHTEMPLATENAME).setValue(newValue);
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

    /**
     * Returns Description of this search template.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_SEARCHTEMPLATEDESCRIPTION).getString()</code>.
     * 
     * <p>Property opendma:<b>SearchTemplateDescription</b>: String<br/>
     * [SingleValue] [Writable] [Optional]</p>
     * 
     * @return Description of this search template
     */
    public String getSearchTemplateDescription() {
        try {
            return getProperty(OdmaCommonNames.PROPERTY_SEARCHTEMPLATEDESCRIPTION).getString();
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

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
    public void setSearchTemplateDescription(String newValue) throws OdmaAccessDeniedException {
        try {
            getProperty(OdmaCommonNames.PROPERTY_SEARCHTEMPLATEDESCRIPTION).setValue(newValue);
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

    /**
     * Returns Search template in the OpenDMA Portable Search Template Format (OPSTF), defined in Section III.3.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_PORTABLESEARCHTEMPLATE).getContent()</code>.
     * 
     * <p>Property opendma:<b>PortableSearchTemplate</b>: Content<br/>
     * [SingleValue] [Writable] [Required]<br/>
     * The content is a JSON object in the OpenDMA Portable Search Template Format (OPSTF), defined in Section III.3. Instantiating the template with user input produces an OpenDMA Object Search Expression in the opendma:ose query language.</p>
     * 
     * @return Search template in the OpenDMA Portable Search Template Format (OPSTF), defined in Section III.3
     */
    public OdmaContent getPortableSearchTemplate() {
        try {
            return getProperty(OdmaCommonNames.PROPERTY_PORTABLESEARCHTEMPLATE).getContent();
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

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
    public void setPortableSearchTemplate(OdmaContent newValue) throws OdmaAccessDeniedException {
        try {
            getProperty(OdmaCommonNames.PROPERTY_PORTABLESEARCHTEMPLATE).setValue(newValue);
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

}
