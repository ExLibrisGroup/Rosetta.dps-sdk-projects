
package com.exlibris.dps;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for linkContactToProducerResponse complex type</p>.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.</p>
 * 
 * <pre>
 * &lt;complexType name="linkContactToProducerResponse"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="LinkContactToProducer" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "linkContactToProducerResponse", propOrder = {
    "linkContactToProducer"
})
public class LinkContactToProducerResponse {

    @XmlElement(name = "LinkContactToProducer")
    protected String linkContactToProducer;

    /**
     * Gets the value of the linkContactToProducer property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLinkContactToProducer() {
        return linkContactToProducer;
    }

    /**
     * Sets the value of the linkContactToProducer property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLinkContactToProducer(String value) {
        this.linkContactToProducer = value;
    }

}
