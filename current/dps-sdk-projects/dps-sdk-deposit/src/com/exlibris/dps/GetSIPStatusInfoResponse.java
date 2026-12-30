
package com.exlibris.dps;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for getSIPStatusInfoResponse complex type</p>.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.</p>
 * 
 * <pre>
 * &lt;complexType name="getSIPStatusInfoResponse"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="SipStatusInfo" type="{http://dps.exlibris.com/}sipStatusInfo" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "getSIPStatusInfoResponse", propOrder = {
    "sipStatusInfo"
})
public class GetSIPStatusInfoResponse {

    @XmlElement(name = "SipStatusInfo")
    protected SipStatusInfo sipStatusInfo;

    /**
     * Gets the value of the sipStatusInfo property.
     * 
     * @return
     *     possible object is
     *     {@link SipStatusInfo }
     *     
     */
    public SipStatusInfo getSipStatusInfo() {
        return sipStatusInfo;
    }

    /**
     * Sets the value of the sipStatusInfo property.
     * 
     * @param value
     *     allowed object is
     *     {@link SipStatusInfo }
     *     
     */
    public void setSipStatusInfo(SipStatusInfo value) {
        this.sipStatusInfo = value;
    }

}
