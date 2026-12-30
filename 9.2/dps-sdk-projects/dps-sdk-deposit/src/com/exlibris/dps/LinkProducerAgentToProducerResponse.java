
package com.exlibris.dps;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for linkProducerAgentToProducerResponse complex type</p>.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.</p>
 * 
 * <pre>
 * &lt;complexType name="linkProducerAgentToProducerResponse"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="LinkProducerAgentToProducer" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "linkProducerAgentToProducerResponse", propOrder = {
    "linkProducerAgentToProducer"
})
public class LinkProducerAgentToProducerResponse {

    @XmlElement(name = "LinkProducerAgentToProducer")
    protected String linkProducerAgentToProducer;

    /**
     * Gets the value of the linkProducerAgentToProducer property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLinkProducerAgentToProducer() {
        return linkProducerAgentToProducer;
    }

    /**
     * Sets the value of the linkProducerAgentToProducer property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLinkProducerAgentToProducer(String value) {
        this.linkProducerAgentToProducer = value;
    }

}
