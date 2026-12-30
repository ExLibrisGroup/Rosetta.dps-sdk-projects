
package com.exlibris.dps;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for getProducersOfProducerAgentResponse complex type</p>.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.</p>
 * 
 * <pre>
 * &lt;complexType name="getProducersOfProducerAgentResponse"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="ProducersResult" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "getProducersOfProducerAgentResponse", propOrder = {
    "producersResult"
})
public class GetProducersOfProducerAgentResponse {

    @XmlElement(name = "ProducersResult")
    protected String producersResult;

    /**
     * Gets the value of the producersResult property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getProducersResult() {
        return producersResult;
    }

    /**
     * Sets the value of the producersResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setProducersResult(String value) {
        this.producersResult = value;
    }

}
