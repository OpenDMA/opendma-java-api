package org.opendma.api;

import org.opendma.exceptions.OdmaAccessDeniedException;

/**
 * An Annotation represents graphical annotations associated with an object, optionally targeting a specific content element. It can expose native viewer-specific data and a portable XFDF representation.
 */
public interface OdmaAnnotation extends OdmaObject {

    /**
     * Returns The content element this annotation applies to, or null for primary content element.<br/>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_ANNOTATEDCONTENT).getReference()</code>.
     * 
     * <p>Property opendma:<b>AnnotatedContent</b>: Reference to ContentElement (opendma)<br/>
     * [SingleValue] [Writable] [Optional]</p>
     * 
     * @return The content element this annotation applies to, or null for primary content element
     */
    OdmaContentElement getAnnotatedContent();

    /**
     * Sets The content element this annotation applies to, or null for primary content element.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_ANNOTATEDCONTENT).setValue(value)</code>.
     * 
     * <p>Property opendma:<b>AnnotatedContent</b>: Reference to ContentElement (opendma)<br/>
     * [SingleValue] [Writable] [Optional]</p>
     * 
     * @param newValue
     *             The new value for The content element this annotation applies to, or null for primary content element
     * 
     * @throws OdmaAccessDeniedException
     *             If this OdmaProperty is read-only or cannot be set by the current user
     */
    void setAnnotatedContent(OdmaContentElement newValue) throws OdmaAccessDeniedException;

    /**
     * Returns The native viewer specific data.<br/>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_ANNOTATIONDATA).getContent()</code>.
     * 
     * <p>Property opendma:<b>AnnotationData</b>: Content<br/>
     * [SingleValue] [Writable] [Optional]</p>
     * 
     * @return The native viewer specific data
     */
    OdmaContent getAnnotationData();

    /**
     * Sets The native viewer specific data.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_ANNOTATIONDATA).setValue(value)</code>.
     * 
     * <p>Property opendma:<b>AnnotationData</b>: Content<br/>
     * [SingleValue] [Writable] [Optional]</p>
     * 
     * @param newValue
     *             The new value for The native viewer specific data
     * 
     * @throws OdmaAccessDeniedException
     *             If this OdmaProperty is read-only or cannot be set by the current user
     */
    void setAnnotationData(OdmaContent newValue) throws OdmaAccessDeniedException;

    /**
     * Returns The format of the native viewer specific data.<br/>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_ANNOTATIONFORMAT).getString()</code>.
     * 
     * <p>Property opendma:<b>AnnotationFormat</b>: String<br/>
     * [SingleValue] [Writable] [Optional]</p>
     * 
     * @return The format of the native viewer specific data
     */
    String getAnnotationFormat();

    /**
     * Sets The format of the native viewer specific data.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_ANNOTATIONFORMAT).setValue(value)</code>.
     * 
     * <p>Property opendma:<b>AnnotationFormat</b>: String<br/>
     * [SingleValue] [Writable] [Optional]</p>
     * 
     * @param newValue
     *             The new value for The format of the native viewer specific data
     * 
     * @throws OdmaAccessDeniedException
     *             If this OdmaProperty is read-only or cannot be set by the current user
     */
    void setAnnotationFormat(String newValue) throws OdmaAccessDeniedException;

    /**
     * Returns An XFDF 3.0 document conforming to ISO 19444-1:2019 that represents the graphical annotations.<br/>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_PORTABLEANNOTATION).getContent()</code>.
     * 
     * <p>Property opendma:<b>PortableAnnotation</b>: Content<br/>
     * [SingleValue] [Writable] [Optional]</p>
     * 
     * @return An XFDF 3.0 document conforming to ISO 19444-1:2019 that represents the graphical annotations
     */
    OdmaContent getPortableAnnotation();

    /**
     * Sets An XFDF 3.0 document conforming to ISO 19444-1:2019 that represents the graphical annotations.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_PORTABLEANNOTATION).setValue(value)</code>.
     * 
     * <p>Property opendma:<b>PortableAnnotation</b>: Content<br/>
     * [SingleValue] [Writable] [Optional]</p>
     * 
     * @param newValue
     *             The new value for An XFDF 3.0 document conforming to ISO 19444-1:2019 that represents the graphical annotations
     * 
     * @throws OdmaAccessDeniedException
     *             If this OdmaProperty is read-only or cannot be set by the current user
     */
    void setPortableAnnotation(OdmaContent newValue) throws OdmaAccessDeniedException;

}
