package org.opendma.api;

import java.util.List;

/**
 * The EffectiveAccess aspect exposes read permissions for an individual object. A user has read access if its user ID or one of its group IDs is contained in ReadAllowedPrincipals, but none of them is contained in ReadDeniedPrincipals.
 */
public interface OdmaEffectiveAccess extends OdmaObject {

    /**
     * Returns Set of principal IDs with read access to this object.<br/>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_READALLOWEDPRINCIPALS).getString()</code>.
     * 
     * <p>Property opendma:<b>ReadAllowedPrincipals</b>: String<br/>
     * [MultiValue] [ReadOnly] [Optional]</p>
     * 
     * @return Set of principal IDs with read access to this object
     */
    List<String> getReadAllowedPrincipals();

    /**
     * Returns Set of principal IDs which are explicitly denied read access to this object.<br/>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_READDENIEDPRINCIPALS).getString()</code>.
     * 
     * <p>Property opendma:<b>ReadDeniedPrincipals</b>: String<br/>
     * [MultiValue] [ReadOnly] [Optional]</p>
     * 
     * @return Set of principal IDs which are explicitly denied read access to this object
     */
    List<String> getReadDeniedPrincipals();

}
