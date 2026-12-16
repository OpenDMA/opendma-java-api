package org.opendma.api;

import java.util.List;

/**
 * The TypeBasedAccess aspect is applied to opendma:Class instances to expose read permissions for instances of that class. A user has read access if its user ID or one of its group IDs is contained in InstanceReadAllowedPrincipals, but none of them is contained in InstanceReadDeniedPrincipals. InstanceAccessEvaluationMode determines whether item-based or type-based permissions are evaluated.
 */
public interface OdmaTypeBasedAccess extends OdmaObject {

    /**
     * Returns Set of principal IDs with read access to instances of this class.<br/>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_INSTANCEREADALLOWEDPRINCIPALS).getString()</code>.
     * 
     * <p>Property opendma:<b>InstanceReadAllowedPrincipals</b>: String<br/>
     * [MultiValue] [ReadOnly] [Optional]</p>
     * 
     * @return Set of principal IDs with read access to instances of this class
     */
    List<String> getInstanceReadAllowedPrincipals();

    /**
     * Returns Set of principal IDs which are explicitly denied read access to instances of this class.<br/>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_INSTANCEREADDENIEDPRINCIPALS).getString()</code>.
     * 
     * <p>Property opendma:<b>InstanceReadDeniedPrincipals</b>: String<br/>
     * [MultiValue] [ReadOnly] [Optional]</p>
     * 
     * @return Set of principal IDs which are explicitly denied read access to instances of this class
     */
    List<String> getInstanceReadDeniedPrincipals();

    /**
     * Returns Defines how EffectiveAccess and TypeBasedAccess are evaluated in access decisions.<br/>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_INSTANCEACCESSEVALUATIONMODE).getString()</code>.
     * 
     * <p>Property opendma:<b>InstanceAccessEvaluationMode</b>: String<br/>
     * [SingleValue] [ReadOnly] [Required]<br/>
     * The value "item" uses only opendma:EffectiveAccess and ignores opendma:TypeBasedAccess. The value "type" uses only opendma:TypeBasedAccess and ignores opendma:EffectiveAccess.</p>
     * 
     * @return Defines how EffectiveAccess and TypeBasedAccess are evaluated in access decisions
     */
    String getInstanceAccessEvaluationMode();

}
