
package com.exlibris.dps;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for unLinkProducerAgentFromProducerResponse complex type</p>.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.</p>
 * 
 * <pre>
 * &lt;complexType name="unLinkProducerAgentFromProducerResponse"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="UnLinkProducerAgentFromProducer" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "unLinkProducerAgentFromProducerResponse", propOrder = {
    "unLinkProducerAgentFromProducer"
})
public class UnLinkProducerAgentFromProducerResponse {

    @XmlElement(name = "UnLinkProducerAgentFromProducer")
    protected String unLinkProducerAgentFromProducer;

    /**
     * Gets the value of the unLinkProducerAgentFromProducer property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUnLinkProducerAgentFromProducer() {
        return unLinkProducerAgentFromProducer;
    }

    /**
     * Sets the value of the unLinkProducerAgentFromProducer property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUnLinkProducerAgentFromProducer(String value) {
        this.unLinkProducerAgentFromProducer = value;
    }

}
