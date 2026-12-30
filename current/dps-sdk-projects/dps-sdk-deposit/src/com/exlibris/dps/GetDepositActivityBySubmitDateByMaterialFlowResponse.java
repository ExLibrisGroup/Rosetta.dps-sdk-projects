
package com.exlibris.dps;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for getDepositActivityBySubmitDateByMaterialFlowResponse complex type</p>.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.</p>
 * 
 * <pre>
 * &lt;complexType name="getDepositActivityBySubmitDateByMaterialFlowResponse"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="SubmitDateResultByMF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "getDepositActivityBySubmitDateByMaterialFlowResponse", propOrder = {
    "submitDateResultByMF"
})
public class GetDepositActivityBySubmitDateByMaterialFlowResponse {

    @XmlElement(name = "SubmitDateResultByMF")
    protected String submitDateResultByMF;

    /**
     * Gets the value of the submitDateResultByMF property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSubmitDateResultByMF() {
        return submitDateResultByMF;
    }

    /**
     * Sets the value of the submitDateResultByMF property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSubmitDateResultByMF(String value) {
        this.submitDateResultByMF = value;
    }

}
