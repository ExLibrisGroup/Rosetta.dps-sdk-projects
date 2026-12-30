
package com.exlibris.dps;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for getInternalUserIdByExternalIdResponse complex type</p>.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.</p>
 * 
 * <pre>
 * &lt;complexType name="getInternalUserIdByExternalIdResponse"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="GetInternalUserIdByExternalId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "getInternalUserIdByExternalIdResponse", propOrder = {
    "getInternalUserIdByExternalId"
})
public class GetInternalUserIdByExternalIdResponse {

    @XmlElement(name = "GetInternalUserIdByExternalId")
    protected String getInternalUserIdByExternalId;

    /**
     * Gets the value of the getInternalUserIdByExternalId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGetInternalUserIdByExternalId() {
        return getInternalUserIdByExternalId;
    }

    /**
     * Sets the value of the getInternalUserIdByExternalId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGetInternalUserIdByExternalId(String value) {
        this.getInternalUserIdByExternalId = value;
    }

}
