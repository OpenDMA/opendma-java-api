package org.opendma.templates;

import org.opendma.api.OdmaTypeBasedAccess;
import org.opendma.api.OdmaCommonNames;
import org.opendma.exceptions.OdmaInvalidDataTypeException;
import org.opendma.exceptions.OdmaPropertyNotFoundException;
import org.opendma.exceptions.OdmaRuntimeException;
import java.util.List;

/**
 * Template implementation of the interface <code>{@link OdmaTypeBasedAccess}</code>.<p>
 * 
 * The TypeBasedAccess aspect is applied to opendma:Class instances to expose read permissions for instances of that class. A user has read access if its user ID or one of its group IDs is contained in InstanceReadAllowedPrincipals, but none of them is contained in InstanceReadDeniedPrincipals. InstanceAccessEvaluationMode determines whether item-based or type-based permissions are evaluated.
 */
public class OdmaTypeBasedAccessTemplate extends OdmaObjectTemplate implements OdmaTypeBasedAccess {

    // ----- Object specific property access -------------------------------------------------------

    // CHECKTEMPLATE: the following code has most likely been copied from a class template. Make sure to keep this code up to date!
    // The following template code is available as OdmaTypeBasedAccessTemplate

    /**
     * Returns Set of principal IDs with read access to instances of this class.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_INSTANCEREADALLOWEDPRINCIPALS).getString()</code>.
     * 
     * <p>Property opendma:<b>InstanceReadAllowedPrincipals</b>: String<br/>
     * [MultiValue] [ReadOnly] [Optional]</p>
     * 
     * @return Set of principal IDs with read access to instances of this class
     */
    public List<String> getInstanceReadAllowedPrincipals() {
        try {
            return getProperty(OdmaCommonNames.PROPERTY_INSTANCEREADALLOWEDPRINCIPALS).getString();
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

    /**
     * Returns Set of principal IDs which are explicitly denied read access to instances of this class.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_INSTANCEREADDENIEDPRINCIPALS).getString()</code>.
     * 
     * <p>Property opendma:<b>InstanceReadDeniedPrincipals</b>: String<br/>
     * [MultiValue] [ReadOnly] [Optional]</p>
     * 
     * @return Set of principal IDs which are explicitly denied read access to instances of this class
     */
    public List<String> getInstanceReadDeniedPrincipals() {
        try {
            return getProperty(OdmaCommonNames.PROPERTY_INSTANCEREADDENIEDPRINCIPALS).getString();
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

    /**
     * Returns Defines how EffectiveAccess and TypeBasedAccess are evaluated in access decisions.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_INSTANCEACCESSEVALUATIONMODE).getString()</code>.
     * 
     * <p>Property opendma:<b>InstanceAccessEvaluationMode</b>: String<br/>
     * [SingleValue] [ReadOnly] [Required]<br/>
     * The value "item" uses only opendma:EffectiveAccess and ignores opendma:TypeBasedAccess. The value "type" uses only opendma:TypeBasedAccess and ignores opendma:EffectiveAccess.</p>
     * 
     * @return Defines how EffectiveAccess and TypeBasedAccess are evaluated in access decisions
     */
    public String getInstanceAccessEvaluationMode() {
        try {
            return getProperty(OdmaCommonNames.PROPERTY_INSTANCEACCESSEVALUATIONMODE).getString();
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

}
