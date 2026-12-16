package org.opendma.templates;

import org.opendma.api.OdmaRendition;
import org.opendma.api.OdmaCommonNames;
import org.opendma.exceptions.OdmaInvalidDataTypeException;
import org.opendma.exceptions.OdmaPropertyNotFoundException;
import org.opendma.exceptions.OdmaRuntimeException;
import org.opendma.api.OdmaContent;
import org.opendma.exceptions.OdmaAccessDeniedException;

/**
 * Template implementation of the interface <code>{@link OdmaRendition}</code>.<p>
 * 
 * A Rendition represents an alternative representation of an object. Repositories can accept externally provided renditions or generate them internally, either upfront or on request. If a server knows that it cannot provide a rendition, it should not expose a Rendition object for that type of rendition.
 */
public class OdmaRenditionTemplate extends OdmaObjectTemplate implements OdmaRendition {

    // ----- Object specific property access -------------------------------------------------------

    // CHECKTEMPLATE: the following code has most likely been copied from a class template. Make sure to keep this code up to date!
    // The following template code is available as OdmaRenditionTemplate

    /**
     * Returns Binary data of rendition, if online.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_RENDITIONDATA).getContent()</code>.
     * 
     * <p>Property opendma:<b>RenditionData</b>: Content<br/>
     * [SingleValue] [Writable] [Optional]<br/>
     * Reading this property when the rendition is not yet available requests its generation, unless opendma:RenditionFailed is true. The read may take longer than usual, time out, or fail with an error.</p>
     * 
     * @return Binary data of rendition, if online
     */
    public OdmaContent getRenditionData() {
        try {
            return getProperty(OdmaCommonNames.PROPERTY_RENDITIONDATA).getContent();
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

    /**
     * Sets Binary data of rendition, if online.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_RENDITIONDATA).setValue(value)</code>.
     * 
     * <p>Property opendma:<b>RenditionData</b>: Content<br/>
     * [SingleValue] [Writable] [Optional]<br/>
     * Reading this property when the rendition is not yet available requests its generation, unless opendma:RenditionFailed is true. The read may take longer than usual, time out, or fail with an error.</p>
     * 
     * @param newValue
     *             The new value for Binary data of rendition, if online
     * 
     * @throws OdmaAccessDeniedException
     *             If this OdmaProperty is read-only or cannot be set by the current user
     */
    public void setRenditionData(OdmaContent newValue) throws OdmaAccessDeniedException {
        try {
            getProperty(OdmaCommonNames.PROPERTY_RENDITIONDATA).setValue(newValue);
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

    /**
     * Returns The content type (aka MIME type) of the rendition data.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_RENDITIONCONTENTTYPE).getString()</code>.
     * 
     * <p>Property opendma:<b>RenditionContentType</b>: String<br/>
     * [SingleValue] [Writable] [Required]</p>
     * 
     * @return The content type (aka MIME type) of the rendition data
     */
    public String getRenditionContentType() {
        try {
            return getProperty(OdmaCommonNames.PROPERTY_RENDITIONCONTENTTYPE).getString();
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

    /**
     * Sets The content type (aka MIME type) of the rendition data.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_RENDITIONCONTENTTYPE).setValue(value)</code>.
     * 
     * <p>Property opendma:<b>RenditionContentType</b>: String<br/>
     * [SingleValue] [Writable] [Required]</p>
     * 
     * @param newValue
     *             The new value for The content type (aka MIME type) of the rendition data
     * 
     * @throws OdmaAccessDeniedException
     *             If this OdmaProperty is read-only or cannot be set by the current user
     */
    public void setRenditionContentType(String newValue) throws OdmaAccessDeniedException {
        try {
            getProperty(OdmaCommonNames.PROPERTY_RENDITIONCONTENTTYPE).setValue(newValue);
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

    /**
     * Returns Internal name of this rendition.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_RENDITIONNAME).getString()</code>.
     * 
     * <p>Property opendma:<b>RenditionName</b>: String<br/>
     * [SingleValue] [Writable] [Optional]</p>
     * 
     * @return Internal name of this rendition
     */
    public String getRenditionName() {
        try {
            return getProperty(OdmaCommonNames.PROPERTY_RENDITIONNAME).getString();
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

    /**
     * Sets Internal name of this rendition.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_RENDITIONNAME).setValue(value)</code>.
     * 
     * <p>Property opendma:<b>RenditionName</b>: String<br/>
     * [SingleValue] [Writable] [Optional]</p>
     * 
     * @param newValue
     *             The new value for Internal name of this rendition
     * 
     * @throws OdmaAccessDeniedException
     *             If this OdmaProperty is read-only or cannot be set by the current user
     */
    public void setRenditionName(String newValue) throws OdmaAccessDeniedException {
        try {
            getProperty(OdmaCommonNames.PROPERTY_RENDITIONNAME).setValue(newValue);
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

    /**
     * Returns Indicates if the rendition data is available on the server, or if it is created on request.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_RENDITIONONLINE).getBoolean()</code>.
     * 
     * <p>Property opendma:<b>RenditionOnLine</b>: Boolean<br/>
     * [SingleValue] [Writable] [Required]<br/>
     * A true value indicates that the rendition is available on the server and can be downloaded immediately. Setting this property to true requests background generation if the rendition is not yet available, unless opendma:RenditionFailed is true.</p>
     * 
     * @return Indicates if the rendition data is available on the server, or if it is created on request
     */
    public Boolean isRenditionOnLine() {
        try {
            return getProperty(OdmaCommonNames.PROPERTY_RENDITIONONLINE).getBoolean();
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

    /**
     * Sets Indicates if the rendition data is available on the server, or if it is created on request.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_RENDITIONONLINE).setValue(value)</code>.
     * 
     * <p>Property opendma:<b>RenditionOnLine</b>: Boolean<br/>
     * [SingleValue] [Writable] [Required]<br/>
     * A true value indicates that the rendition is available on the server and can be downloaded immediately. Setting this property to true requests background generation if the rendition is not yet available, unless opendma:RenditionFailed is true.</p>
     * 
     * @param newValue
     *             The new value for Indicates if the rendition data is available on the server, or if it is created on request
     * 
     * @throws OdmaAccessDeniedException
     *             If this OdmaProperty is read-only or cannot be set by the current user
     */
    public void setRenditionOnLine(Boolean newValue) throws OdmaAccessDeniedException {
        try {
            getProperty(OdmaCommonNames.PROPERTY_RENDITIONONLINE).setValue(newValue);
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

    /**
     * Returns Indicates that the generation of this rendition has failed.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_RENDITIONFAILED).getBoolean()</code>.
     * 
     * <p>Property opendma:<b>RenditionFailed</b>: Boolean<br/>
     * [SingleValue] [ReadOnly] [Optional]<br/>
     * A true value indicates that the server has already tried to generate this rendition and failed. The server will not attempt to generate it again when requested.</p>
     * 
     * @return Indicates that the generation of this rendition has failed
     */
    public Boolean isRenditionFailed() {
        try {
            return getProperty(OdmaCommonNames.PROPERTY_RENDITIONFAILED).getBoolean();
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

}
