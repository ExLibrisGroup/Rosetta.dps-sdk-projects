
package com.exlibris.dps;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for getContactResponse complex type</p>.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.</p>
 * 
 * <pre>
 * &lt;complexType name="getContactResponse"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="GetContact" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "getContactResponse", propOrder = {
    "getContact"
})
public class GetContactResponse {

    @XmlElement(name = "GetContact")
    protected String getContact;

    /**
     * Gets the value of the getContact property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGetContact() {
        return getContact;
    }

    /**
     * Sets the value of the getContact property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGetContact(String value) {
        this.getContact = value;
    }

}
