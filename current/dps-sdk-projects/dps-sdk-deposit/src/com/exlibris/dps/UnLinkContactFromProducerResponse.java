
package com.exlibris.dps;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for unLinkContactFromProducerResponse complex type</p>.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.</p>
 * 
 * <pre>
 * &lt;complexType name="unLinkContactFromProducerResponse"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="UnLinkContactFromProducer" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "unLinkContactFromProducerResponse", propOrder = {
    "unLinkContactFromProducer"
})
public class UnLinkContactFromProducerResponse {

    @XmlElement(name = "UnLinkContactFromProducer")
    protected String unLinkContactFromProducer;

    /**
     * Gets the value of the unLinkContactFromProducer property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUnLinkContactFromProducer() {
        return unLinkContactFromProducer;
    }

    /**
     * Sets the value of the unLinkContactFromProducer property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUnLinkContactFromProducer(String value) {
        this.unLinkContactFromProducer = value;
    }

}
