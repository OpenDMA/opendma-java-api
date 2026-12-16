package org.opendma.api;

import org.opendma.exceptions.OdmaAccessDeniedException;

/**
 * A Rendition represents an alternative representation of an object. Repositories can accept externally provided renditions or generate them internally, either upfront or on request. If a server knows that it cannot provide a rendition, it should not expose a Rendition object for that type of rendition.
 */
public interface OdmaRendition extends OdmaObject {

    /**
     * Returns Binary data of rendition, if online.<br/>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_RENDITIONDATA).getContent()</code>.
     * 
     * <p>Property opendma:<b>RenditionData</b>: Content<br/>
     * [SingleValue] [Writable] [Optional]<br/>
     * Reading this property when the rendition is not yet available requests its generation, unless opendma:RenditionFailed is true. The read may take longer than usual, time out, or fail with an error.</p>
     * 
     * @return Binary data of rendition, if online
     */
    OdmaContent getRenditionData();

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
    void setRenditionData(OdmaContent newValue) throws OdmaAccessDeniedException;

    /**
     * Returns The content type (aka MIME type) of the rendition data.<br/>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_RENDITIONCONTENTTYPE).getString()</code>.
     * 
     * <p>Property opendma:<b>RenditionContentType</b>: String<br/>
     * [SingleValue] [Writable] [Required]</p>
     * 
     * @return The content type (aka MIME type) of the rendition data
     */
    String getRenditionContentType();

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
    void setRenditionContentType(String newValue) throws OdmaAccessDeniedException;

    /**
     * Returns Internal name of this rendition.<br/>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_RENDITIONNAME).getString()</code>.
     * 
     * <p>Property opendma:<b>RenditionName</b>: String<br/>
     * [SingleValue] [Writable] [Optional]</p>
     * 
     * @return Internal name of this rendition
     */
    String getRenditionName();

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
    void setRenditionName(String newValue) throws OdmaAccessDeniedException;

    /**
     * Returns Indicates if the rendition data is available on the server, or if it is created on request.<br/>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_RENDITIONONLINE).getBoolean()</code>.
     * 
     * <p>Property opendma:<b>RenditionOnLine</b>: Boolean<br/>
     * [SingleValue] [Writable] [Required]<br/>
     * A true value indicates that the rendition is available on the server and can be downloaded immediately. Setting this property to true requests background generation if the rendition is not yet available, unless opendma:RenditionFailed is true.</p>
     * 
     * @return Indicates if the rendition data is available on the server, or if it is created on request
     */
    Boolean isRenditionOnLine();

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
    void setRenditionOnLine(Boolean newValue) throws OdmaAccessDeniedException;

    /**
     * Returns Indicates that the generation of this rendition has failed.<br/>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_RENDITIONFAILED).getBoolean()</code>.
     * 
     * <p>Property opendma:<b>RenditionFailed</b>: Boolean<br/>
     * [SingleValue] [ReadOnly] [Optional]<br/>
     * A true value indicates that the server has already tried to generate this rendition and failed. The server will not attempt to generate it again when requested.</p>
     * 
     * @return Indicates that the generation of this rendition has failed
     */
    Boolean isRenditionFailed();

}
