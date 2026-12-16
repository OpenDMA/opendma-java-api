package org.opendma.templates;

import org.opendma.api.OdmaAnnotation;
import org.opendma.api.OdmaCommonNames;
import org.opendma.exceptions.OdmaInvalidDataTypeException;
import org.opendma.exceptions.OdmaPropertyNotFoundException;
import org.opendma.exceptions.OdmaRuntimeException;
import org.opendma.api.OdmaContentElement;
import org.opendma.exceptions.OdmaAccessDeniedException;
import org.opendma.api.OdmaContent;

/**
 * Template implementation of the interface <code>{@link OdmaAnnotation}</code>.<p>
 * 
 * An Annotation represents graphical annotations associated with an object, optionally targeting a specific content element. It can expose native viewer-specific data and a portable XFDF representation.
 */
public class OdmaAnnotationTemplate extends OdmaObjectTemplate implements OdmaAnnotation {

    // ----- Object specific property access -------------------------------------------------------

    // CHECKTEMPLATE: the following code has most likely been copied from a class template. Make sure to keep this code up to date!
    // The following template code is available as OdmaAnnotationTemplate

    /**
     * Returns The content element this annotation applies to, or null for primary content element.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_ANNOTATEDCONTENT).getReference()</code>.
     * 
     * <p>Property opendma:<b>AnnotatedContent</b>: Reference to ContentElement (opendma)<br/>
     * [SingleValue] [Writable] [Optional]</p>
     * 
     * @return The content element this annotation applies to, or null for primary content element
     */
    public OdmaContentElement getAnnotatedContent() {
        try {
            return (OdmaContentElement)getProperty(OdmaCommonNames.PROPERTY_ANNOTATEDCONTENT).getReference();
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
    public void setAnnotatedContent(OdmaContentElement newValue) throws OdmaAccessDeniedException {
        try {
            getProperty(OdmaCommonNames.PROPERTY_ANNOTATEDCONTENT).setValue(newValue);
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

    /**
     * Returns The native viewer specific data.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_ANNOTATIONDATA).getContent()</code>.
     * 
     * <p>Property opendma:<b>AnnotationData</b>: Content<br/>
     * [SingleValue] [Writable] [Optional]</p>
     * 
     * @return The native viewer specific data
     */
    public OdmaContent getAnnotationData() {
        try {
            return getProperty(OdmaCommonNames.PROPERTY_ANNOTATIONDATA).getContent();
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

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
    public void setAnnotationData(OdmaContent newValue) throws OdmaAccessDeniedException {
        try {
            getProperty(OdmaCommonNames.PROPERTY_ANNOTATIONDATA).setValue(newValue);
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

    /**
     * Returns The format of the native viewer specific data.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_ANNOTATIONFORMAT).getString()</code>.
     * 
     * <p>Property opendma:<b>AnnotationFormat</b>: String<br/>
     * [SingleValue] [Writable] [Optional]</p>
     * 
     * @return The format of the native viewer specific data
     */
    public String getAnnotationFormat() {
        try {
            return getProperty(OdmaCommonNames.PROPERTY_ANNOTATIONFORMAT).getString();
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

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
    public void setAnnotationFormat(String newValue) throws OdmaAccessDeniedException {
        try {
            getProperty(OdmaCommonNames.PROPERTY_ANNOTATIONFORMAT).setValue(newValue);
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

    /**
     * Returns An XFDF 3.0 document conforming to ISO 19444-1:2019 that represents the graphical annotations.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_PORTABLEANNOTATION).getContent()</code>.
     * 
     * <p>Property opendma:<b>PortableAnnotation</b>: Content<br/>
     * [SingleValue] [Writable] [Optional]</p>
     * 
     * @return An XFDF 3.0 document conforming to ISO 19444-1:2019 that represents the graphical annotations
     */
    public OdmaContent getPortableAnnotation() {
        try {
            return getProperty(OdmaCommonNames.PROPERTY_PORTABLEANNOTATION).getContent();
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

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
    public void setPortableAnnotation(OdmaContent newValue) throws OdmaAccessDeniedException {
        try {
            getProperty(OdmaCommonNames.PROPERTY_PORTABLEANNOTATION).setValue(newValue);
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

}
