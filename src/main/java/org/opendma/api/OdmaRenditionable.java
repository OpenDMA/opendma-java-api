package org.opendma.api;


/**
 * The Renditionable aspect exposes the renditions derived from an object.
 */
public interface OdmaRenditionable extends OdmaObject {

    /**
     * Returns Set of renditions derived from this object.<br/>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_RENDITIONS).getReferenceIterable()</code>.
     * 
     * <p>Property opendma:<b>Renditions</b>: Reference to Rendition (opendma)<br/>
     * [MultiValue] [ReadOnly] [Optional]</p>
     * 
     * @return Set of renditions derived from this object
     */
    Iterable<OdmaRendition> getRenditions();

}
