package org.opendma.templates;

import org.opendma.api.OdmaComponentLink;
import org.opendma.api.OdmaCommonNames;
import org.opendma.exceptions.OdmaInvalidDataTypeException;
import org.opendma.exceptions.OdmaPropertyNotFoundException;
import org.opendma.exceptions.OdmaRuntimeException;
import org.opendma.api.OdmaCompositeDocument;
import org.opendma.exceptions.OdmaAccessDeniedException;
import org.opendma.api.OdmaDocument;

/**
 * Template implementation of the interface <code>{@link OdmaComponentLink}</code>.<p>
 * 
 * A ComponentLink represents a link from a composite document to a component document and defines its ordering among the components of that composite document.
 */
public class OdmaComponentLinkTemplate extends OdmaObjectTemplate implements OdmaComponentLink {

    // ----- Object specific property access -------------------------------------------------------

    // CHECKTEMPLATE: the following code has most likely been copied from a class template. Make sure to keep this code up to date!
    // The following template code is available as OdmaComponentLinkTemplate

    /**
     * Returns The Composite Document that owns this Link.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_PARENTCOMPOSITE).getReference()</code>.
     * 
     * <p>Property opendma:<b>ParentComposite</b>: Reference to CompositeDocument (opendma)<br/>
     * [SingleValue] [Writable] [Required]</p>
     * 
     * @return The Composite Document that owns this Link
     */
    public OdmaCompositeDocument getParentComposite() {
        try {
            return (OdmaCompositeDocument)getProperty(OdmaCommonNames.PROPERTY_PARENTCOMPOSITE).getReference();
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
     * Sets The Composite Document that owns this Link.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_PARENTCOMPOSITE).setValue(value)</code>.
     * 
     * <p>Property opendma:<b>ParentComposite</b>: Reference to CompositeDocument (opendma)<br/>
     * [SingleValue] [Writable] [Required]</p>
     * 
     * @param newValue
     *             The new value for The Composite Document that owns this Link
     * 
     * @throws OdmaAccessDeniedException
     *             If this OdmaProperty is read-only or cannot be set by the current user
     */
    public void setParentComposite(OdmaCompositeDocument newValue) throws OdmaAccessDeniedException {
        try {
            getProperty(OdmaCommonNames.PROPERTY_PARENTCOMPOSITE).setValue(newValue);
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

    /**
     * Returns Component Document contained in the Composite Document.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_COMPONENT).getReference()</code>.
     * 
     * <p>Property opendma:<b>Component</b>: Reference to Document (opendma)<br/>
     * [SingleValue] [Writable] [Required]</p>
     * 
     * @return Component Document contained in the Composite Document
     */
    public OdmaDocument getComponent() {
        try {
            return (OdmaDocument)getProperty(OdmaCommonNames.PROPERTY_COMPONENT).getReference();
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
     * Sets Component Document contained in the Composite Document.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_COMPONENT).setValue(value)</code>.
     * 
     * <p>Property opendma:<b>Component</b>: Reference to Document (opendma)<br/>
     * [SingleValue] [Writable] [Required]</p>
     * 
     * @param newValue
     *             The new value for Component Document contained in the Composite Document
     * 
     * @throws OdmaAccessDeniedException
     *             If this OdmaProperty is read-only or cannot be set by the current user
     */
    public void setComponent(OdmaDocument newValue) throws OdmaAccessDeniedException {
        try {
            getProperty(OdmaCommonNames.PROPERTY_COMPONENT).setValue(newValue);
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

    /**
     * Returns Defines the component's ordering among the other components of the same parent composite document.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_COMPONENTORDER).getInteger()</code>.
     * 
     * <p>Property opendma:<b>ComponentOrder</b>: Integer<br/>
     * [SingleValue] [Writable] [Required]</p>
     * 
     * @return Defines the component's ordering among the other components of the same parent composite document
     */
    public Integer getComponentOrder() {
        try {
            return getProperty(OdmaCommonNames.PROPERTY_COMPONENTORDER).getInteger();
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

    /**
     * Sets Defines the component's ordering among the other components of the same parent composite document.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_COMPONENTORDER).setValue(value)</code>.
     * 
     * <p>Property opendma:<b>ComponentOrder</b>: Integer<br/>
     * [SingleValue] [Writable] [Required]</p>
     * 
     * @param newValue
     *             The new value for Defines the component's ordering among the other components of the same parent composite document
     * 
     * @throws OdmaAccessDeniedException
     *             If this OdmaProperty is read-only or cannot be set by the current user
     */
    public void setComponentOrder(Integer newValue) throws OdmaAccessDeniedException {
        try {
            getProperty(OdmaCommonNames.PROPERTY_COMPONENTORDER).setValue(newValue);
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

}
