
package com.exlibris.dps;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlType;


/**
 * 
 * 
 * <p>Java class for premisObjectType</p>.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.</p>
 * <pre>
 * &lt;simpleType name="premisObjectType"&gt;
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&gt;
 *     &lt;enumeration value="INTELLECTUAL_ENTITY"/&gt;
 *     &lt;enumeration value="REPRESENTATION"/&gt;
 *     &lt;enumeration value="FILE"/&gt;
 *   &lt;/restriction&gt;
 * &lt;/simpleType&gt;
 * </pre>
 * 
 */
@XmlType(name = "premisObjectType")
@XmlEnum
public enum PremisObjectType {

    INTELLECTUAL_ENTITY,
    REPRESENTATION,
    FILE;

    public String value() {
        return name();
    }

    public static PremisObjectType fromValue(String v) {
        return valueOf(v);
    }

}
