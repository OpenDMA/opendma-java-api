package org.opendma.api;

import org.opendma.exceptions.OdmaAccessDeniedException;

/**
 * A ComponentLink represents a link from a composite document to a component document and defines its ordering among the components of that composite document.
 */
public interface OdmaComponentLink extends OdmaObject {

    /**
     * Returns The Composite Document that owns this Link.<br/>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_PARENTCOMPOSITE).getReference()</code>.
     * 
     * <p>Property opendma:<b>ParentComposite</b>: Reference to CompositeDocument (opendma)<br/>
     * [SingleValue] [Writable] [Required]</p>
     * 
     * @return The Composite Document that owns this Link
     */
    OdmaCompositeDocument getParentComposite();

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
    void setParentComposite(OdmaCompositeDocument newValue) throws OdmaAccessDeniedException;

    /**
     * Returns Component Document contained in the Composite Document.<br/>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_COMPONENT).getReference()</code>.
     * 
     * <p>Property opendma:<b>Component</b>: Reference to Document (opendma)<br/>
     * [SingleValue] [Writable] [Required]</p>
     * 
     * @return Component Document contained in the Composite Document
     */
    OdmaDocument getComponent();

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
    void setComponent(OdmaDocument newValue) throws OdmaAccessDeniedException;

    /**
     * Returns Defines the component's ordering among the other components of the same parent composite document.<br/>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_COMPONENTORDER).getInteger()</code>.
     * 
     * <p>Property opendma:<b>ComponentOrder</b>: Integer<br/>
     * [SingleValue] [Writable] [Required]</p>
     * 
     * @return Defines the component's ordering among the other components of the same parent composite document
     */
    Integer getComponentOrder();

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
    void setComponentOrder(Integer newValue) throws OdmaAccessDeniedException;

}
