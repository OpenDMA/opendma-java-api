package org.opendma.api;


/**
 * The <i>CompositeDocument</i> specific version of the <code>{@link OdmaDocument}</code> interface
 * offering short-cuts to all defined OpenDMA properties.
 * 
 * A CompositeDocument extends Document with relationships to component documents. ComponentLinks is the authoritative relationship; Components is a derived property for convenience. Component links are not guaranteed to be loop free.
 */
public interface OdmaCompositeDocument extends OdmaDocument {

    /**
     * Returns Set of directly contained/referenced child documents.<br/>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_COMPONENTS).getReferenceIterable()</code>.
     * 
     * <p>Property opendma:<b>Components</b>: Reference to Document (opendma)<br/>
     * [MultiValue] [ReadOnly] [Optional]<br/>
     * This is a derived convenience property. The authoritative relationships are exposed by opendma:ComponentLinks.</p>
     * 
     * @return Set of directly contained/referenced child documents
     */
    Iterable<OdmaDocument> getComponents();

    /**
     * Returns Set of links between this Composite Document and the contained documents.<br/>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_COMPONENTLINKS).getReferenceIterable()</code>.
     * 
     * <p>Property opendma:<b>ComponentLinks</b>: Reference to ComponentLink (opendma)<br/>
     * [MultiValue] [ReadOnly] [Optional]<br/>
     * These links define the authoritative component relationships. They are not guaranteed to be loop free.</p>
     * 
     * @return Set of links between this Composite Document and the contained documents
     */
    Iterable<OdmaComponentLink> getComponentLinks();

}
