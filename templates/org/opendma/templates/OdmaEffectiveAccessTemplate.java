package org.opendma.templates;

import org.opendma.api.OdmaEffectiveAccess;
import org.opendma.api.OdmaCommonNames;
import org.opendma.exceptions.OdmaInvalidDataTypeException;
import org.opendma.exceptions.OdmaPropertyNotFoundException;
import org.opendma.exceptions.OdmaRuntimeException;
import java.util.List;

/**
 * Template implementation of the interface <code>{@link OdmaEffectiveAccess}</code>.<p>
 * 
 * The EffectiveAccess aspect exposes read permissions for an individual object. A user has read access if its user ID or one of its group IDs is contained in ReadAllowedPrincipals, but none of them is contained in ReadDeniedPrincipals.
 */
public class OdmaEffectiveAccessTemplate extends OdmaObjectTemplate implements OdmaEffectiveAccess {

    // ----- Object specific property access -------------------------------------------------------

    // CHECKTEMPLATE: the following code has most likely been copied from a class template. Make sure to keep this code up to date!
    // The following template code is available as OdmaEffectiveAccessTemplate

    /**
     * Returns Set of principal IDs with read access to this object.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_READALLOWEDPRINCIPALS).getString()</code>.
     * 
     * <p>Property opendma:<b>ReadAllowedPrincipals</b>: String<br/>
     * [MultiValue] [ReadOnly] [Optional]</p>
     * 
     * @return Set of principal IDs with read access to this object
     */
    public List<String> getReadAllowedPrincipals() {
        try {
            return getProperty(OdmaCommonNames.PROPERTY_READALLOWEDPRINCIPALS).getString();
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

    /**
     * Returns Set of principal IDs which are explicitly denied read access to this object.<br>
     * Shortcut for <code>getProperty(OdmaTypes.PROPERTY_READDENIEDPRINCIPALS).getString()</code>.
     * 
     * <p>Property opendma:<b>ReadDeniedPrincipals</b>: String<br/>
     * [MultiValue] [ReadOnly] [Optional]</p>
     * 
     * @return Set of principal IDs which are explicitly denied read access to this object
     */
    public List<String> getReadDeniedPrincipals() {
        try {
            return getProperty(OdmaCommonNames.PROPERTY_READDENIEDPRINCIPALS).getString();
        }
        catch(OdmaInvalidDataTypeException oidte) {
            throw new OdmaRuntimeException("Invalid data type of system property",oidte);
        }
        catch(OdmaPropertyNotFoundException oonfe) {
            throw new OdmaRuntimeException("Predefined system property missing",oonfe);
        }
    }

}
