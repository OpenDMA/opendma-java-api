package org.opendma.api;


/**
 * The Annotatable aspect exposes the graphical annotations associated with an object.
 */
public interface OdmaAnnotatable extends OdmaObject {

    /**
     * Returns Set of graphical annotations associated with this object.<br/>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_ANNOTATIONS).getReferenceIterable()</code>.
     * 
     * <p>Property opendma:<b>Annotations</b>: Reference to Annotation (opendma)<br/>
     * [MultiValue] [ReadOnly] [Optional]</p>
     * 
     * @return Set of graphical annotations associated with this object
     */
    Iterable<OdmaAnnotation> getAnnotations();

}
