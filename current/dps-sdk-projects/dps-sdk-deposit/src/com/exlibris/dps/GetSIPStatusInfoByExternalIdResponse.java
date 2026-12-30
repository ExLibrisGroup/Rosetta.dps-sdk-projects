
package com.exlibris.dps;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for getSIPStatusInfoByExternalIdResponse complex type</p>.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.</p>
 * 
 * <pre>
 * &lt;complexType name="getSIPStatusInfoByExternalIdResponse"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="SipStatusInfo" type="{http://dps.exlibris.com/}sipStatusInfo" maxOccurs="unbounded" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "getSIPStatusInfoByExternalIdResponse", propOrder = {
    "sipStatusInfo"
})
public class GetSIPStatusInfoByExternalIdResponse  {

    @XmlElement(name = "SipStatusInfo")
    protected List<SipStatusInfo> sipStatusInfo;

    /**
     * Gets the value of the sipStatusInfo property.
     * 
     * <p>This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the sipStatusInfo property.</p>
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * </p>
     * <pre>
     * getSipStatusInfo().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link SipStatusInfo }
     * </p>
     * 
     * 
     * @return
     *     The value of the sipStatusInfo property.
     */
    public List<SipStatusInfo> getSipStatusInfo() {
        if (sipStatusInfo == null) {
            sipStatusInfo = new ArrayList<SipStatusInfo>();
        }
        return this.sipStatusInfo;
    }

}
