
package com.exlibris.dps;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.exlibris.dps package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private static final QName _AbortProcess_QNAME = new QName("http://dps.exlibris.com/", "abortProcess");
    private static final QName _AbortProcessResponse_QNAME = new QName("http://dps.exlibris.com/", "abortProcessResponse");
    private static final QName _ExportIE_QNAME = new QName("http://dps.exlibris.com/", "exportIE");
    private static final QName _ExportIEResponse_QNAME = new QName("http://dps.exlibris.com/", "exportIEResponse");
    private static final QName _GetHeartBit_QNAME = new QName("http://dps.exlibris.com/", "getHeartBit");
    private static final QName _GetHeartBitResponse_QNAME = new QName("http://dps.exlibris.com/", "getHeartBitResponse");
    private static final QName _GetMaintenanceProcessList_QNAME = new QName("http://dps.exlibris.com/", "getMaintenanceProcessList");
    private static final QName _GetMaintenanceProcessListResponse_QNAME = new QName("http://dps.exlibris.com/", "getMaintenanceProcessListResponse");
    private static final QName _GetProcessExecutionStatus_QNAME = new QName("http://dps.exlibris.com/", "getProcessExecutionStatus");
    private static final QName _GetProcessExecutionStatusResponse_QNAME = new QName("http://dps.exlibris.com/", "getProcessExecutionStatusResponse");
    private static final QName _GetSetMembers_QNAME = new QName("http://dps.exlibris.com/", "getSetMembers");
    private static final QName _GetSetMembersResponse_QNAME = new QName("http://dps.exlibris.com/", "getSetMembersResponse");
    private static final QName _RunProcess_QNAME = new QName("http://dps.exlibris.com/", "runProcess");
    private static final QName _RunProcessOnPids_QNAME = new QName("http://dps.exlibris.com/", "runProcessOnPids");
    private static final QName _RunProcessOnPidsResponse_QNAME = new QName("http://dps.exlibris.com/", "runProcessOnPidsResponse");
    private static final QName _RunProcessResponse_QNAME = new QName("http://dps.exlibris.com/", "runProcessResponse");
    private static final QName _UpdateSetMembers_QNAME = new QName("http://dps.exlibris.com/", "updateSetMembers");
    private static final QName _UpdateSetMembersResponse_QNAME = new QName("http://dps.exlibris.com/", "updateSetMembersResponse");
    private static final QName _UserAuthorizeException_QNAME = new QName("http://dps.exlibris.com/", "UserAuthorizeException");
    private static final QName _ProcessException_QNAME = new QName("http://dps.exlibris.com/", "ProcessException");
    private static final QName _SetNotValidException_QNAME = new QName("http://dps.exlibris.com/", "SetNotValidException");
    private static final QName _InvalidIEException_QNAME = new QName("http://dps.exlibris.com/", "InvalidIEException");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.exlibris.dps
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link AbortProcess }
     * 
     */
    public AbortProcess createAbortProcess() {
        return new AbortProcess();
    }

    /**
     * Create an instance of {@link AbortProcessResponse }
     * 
     */
    public AbortProcessResponse createAbortProcessResponse() {
        return new AbortProcessResponse();
    }

    /**
     * Create an instance of {@link ExportIE }
     * 
     */
    public ExportIE createExportIE() {
        return new ExportIE();
    }

    /**
     * Create an instance of {@link ExportIEResponse }
     * 
     */
    public ExportIEResponse createExportIEResponse() {
        return new ExportIEResponse();
    }

    /**
     * Create an instance of {@link GetHeartBit }
     * 
     */
    public GetHeartBit createGetHeartBit() {
        return new GetHeartBit();
    }

    /**
     * Create an instance of {@link GetHeartBitResponse }
     * 
     */
    public GetHeartBitResponse createGetHeartBitResponse() {
        return new GetHeartBitResponse();
    }

    /**
     * Create an instance of {@link GetMaintenanceProcessList }
     * 
     */
    public GetMaintenanceProcessList createGetMaintenanceProcessList() {
        return new GetMaintenanceProcessList();
    }

    /**
     * Create an instance of {@link GetMaintenanceProcessListResponse }
     * 
     */
    public GetMaintenanceProcessListResponse createGetMaintenanceProcessListResponse() {
        return new GetMaintenanceProcessListResponse();
    }

    /**
     * Create an instance of {@link GetProcessExecutionStatus }
     * 
     */
    public GetProcessExecutionStatus createGetProcessExecutionStatus() {
        return new GetProcessExecutionStatus();
    }

    /**
     * Create an instance of {@link GetProcessExecutionStatusResponse }
     * 
     */
    public GetProcessExecutionStatusResponse createGetProcessExecutionStatusResponse() {
        return new GetProcessExecutionStatusResponse();
    }

    /**
     * Create an instance of {@link GetSetMembers }
     * 
     */
    public GetSetMembers createGetSetMembers() {
        return new GetSetMembers();
    }

    /**
     * Create an instance of {@link GetSetMembersResponse }
     * 
     */
    public GetSetMembersResponse createGetSetMembersResponse() {
        return new GetSetMembersResponse();
    }

    /**
     * Create an instance of {@link RunProcess }
     * 
     */
    public RunProcess createRunProcess() {
        return new RunProcess();
    }

    /**
     * Create an instance of {@link RunProcessOnPids }
     * 
     */
    public RunProcessOnPids createRunProcessOnPids() {
        return new RunProcessOnPids();
    }

    /**
     * Create an instance of {@link RunProcessOnPidsResponse }
     * 
     */
    public RunProcessOnPidsResponse createRunProcessOnPidsResponse() {
        return new RunProcessOnPidsResponse();
    }

    /**
     * Create an instance of {@link RunProcessResponse }
     * 
     */
    public RunProcessResponse createRunProcessResponse() {
        return new RunProcessResponse();
    }

    /**
     * Create an instance of {@link UpdateSetMembers }
     * 
     */
    public UpdateSetMembers createUpdateSetMembers() {
        return new UpdateSetMembers();
    }

    /**
     * Create an instance of {@link UpdateSetMembersResponse }
     * 
     */
    public UpdateSetMembersResponse createUpdateSetMembersResponse() {
        return new UpdateSetMembersResponse();
    }

    /**
     * Create an instance of {@link UserAuthorizeException }
     * 
     */
    public UserAuthorizeException createUserAuthorizeException() {
        return new UserAuthorizeException();
    }

    /**
     * Create an instance of {@link ProcessException }
     * 
     */
    public ProcessException createProcessException() {
        return new ProcessException();
    }

    /**
     * Create an instance of {@link SetNotValidException }
     * 
     */
    public SetNotValidException createSetNotValidException() {
        return new SetNotValidException();
    }

    /**
     * Create an instance of {@link InvalidIEException }
     * 
     */
    public InvalidIEException createInvalidIEException() {
        return new InvalidIEException();
    }

    /**
     * Create an instance of {@link SetMembers }
     * 
     */
    public SetMembers createSetMembers() {
        return new SetMembers();
    }

    /**
     * Create an instance of {@link IeFilesInfo }
     * 
     */
    public IeFilesInfo createIeFilesInfo() {
        return new IeFilesInfo();
    }

    /**
     * Create an instance of {@link FileInfo }
     * 
     */
    public FileInfo createFileInfo() {
        return new FileInfo();
    }

    /**
     * Create an instance of {@link ExportEntityInfo }
     * 
     */
    public ExportEntityInfo createExportEntityInfo() {
        return new ExportEntityInfo();
    }

    /**
     * Create an instance of {@link Process }
     * 
     */
    public Process createProcess() {
        return new Process();
    }

    /**
     * Create an instance of {@link ProcessExecutionStatusInfo }
     * 
     */
    public ProcessExecutionStatusInfo createProcessExecutionStatusInfo() {
        return new ProcessExecutionStatusInfo();
    }

    /**
     * Create an instance of {@link PaExecutionError }
     * 
     */
    public PaExecutionError createPaExecutionError() {
        return new PaExecutionError();
    }

    /**
     * Create an instance of {@link SetMembersInfo }
     * 
     */
    public SetMembersInfo createSetMembersInfo() {
        return new SetMembersInfo();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link AbortProcess }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link AbortProcess }{@code >}
     */
    @XmlElementDecl(namespace = "http://dps.exlibris.com/", name = "abortProcess")
    public JAXBElement<AbortProcess> createAbortProcess(AbortProcess value) {
        return new JAXBElement<AbortProcess>(_AbortProcess_QNAME, AbortProcess.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link AbortProcessResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link AbortProcessResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://dps.exlibris.com/", name = "abortProcessResponse")
    public JAXBElement<AbortProcessResponse> createAbortProcessResponse(AbortProcessResponse value) {
        return new JAXBElement<AbortProcessResponse>(_AbortProcessResponse_QNAME, AbortProcessResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ExportIE }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ExportIE }{@code >}
     */
    @XmlElementDecl(namespace = "http://dps.exlibris.com/", name = "exportIE")
    public JAXBElement<ExportIE> createExportIE(ExportIE value) {
        return new JAXBElement<ExportIE>(_ExportIE_QNAME, ExportIE.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ExportIEResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ExportIEResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://dps.exlibris.com/", name = "exportIEResponse")
    public JAXBElement<ExportIEResponse> createExportIEResponse(ExportIEResponse value) {
        return new JAXBElement<ExportIEResponse>(_ExportIEResponse_QNAME, ExportIEResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetHeartBit }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetHeartBit }{@code >}
     */
    @XmlElementDecl(namespace = "http://dps.exlibris.com/", name = "getHeartBit")
    public JAXBElement<GetHeartBit> createGetHeartBit(GetHeartBit value) {
        return new JAXBElement<GetHeartBit>(_GetHeartBit_QNAME, GetHeartBit.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetHeartBitResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetHeartBitResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://dps.exlibris.com/", name = "getHeartBitResponse")
    public JAXBElement<GetHeartBitResponse> createGetHeartBitResponse(GetHeartBitResponse value) {
        return new JAXBElement<GetHeartBitResponse>(_GetHeartBitResponse_QNAME, GetHeartBitResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetMaintenanceProcessList }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetMaintenanceProcessList }{@code >}
     */
    @XmlElementDecl(namespace = "http://dps.exlibris.com/", name = "getMaintenanceProcessList")
    public JAXBElement<GetMaintenanceProcessList> createGetMaintenanceProcessList(GetMaintenanceProcessList value) {
        return new JAXBElement<GetMaintenanceProcessList>(_GetMaintenanceProcessList_QNAME, GetMaintenanceProcessList.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetMaintenanceProcessListResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetMaintenanceProcessListResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://dps.exlibris.com/", name = "getMaintenanceProcessListResponse")
    public JAXBElement<GetMaintenanceProcessListResponse> createGetMaintenanceProcessListResponse(GetMaintenanceProcessListResponse value) {
        return new JAXBElement<GetMaintenanceProcessListResponse>(_GetMaintenanceProcessListResponse_QNAME, GetMaintenanceProcessListResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetProcessExecutionStatus }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetProcessExecutionStatus }{@code >}
     */
    @XmlElementDecl(namespace = "http://dps.exlibris.com/", name = "getProcessExecutionStatus")
    public JAXBElement<GetProcessExecutionStatus> createGetProcessExecutionStatus(GetProcessExecutionStatus value) {
        return new JAXBElement<GetProcessExecutionStatus>(_GetProcessExecutionStatus_QNAME, GetProcessExecutionStatus.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetProcessExecutionStatusResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetProcessExecutionStatusResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://dps.exlibris.com/", name = "getProcessExecutionStatusResponse")
    public JAXBElement<GetProcessExecutionStatusResponse> createGetProcessExecutionStatusResponse(GetProcessExecutionStatusResponse value) {
        return new JAXBElement<GetProcessExecutionStatusResponse>(_GetProcessExecutionStatusResponse_QNAME, GetProcessExecutionStatusResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetSetMembers }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetSetMembers }{@code >}
     */
    @XmlElementDecl(namespace = "http://dps.exlibris.com/", name = "getSetMembers")
    public JAXBElement<GetSetMembers> createGetSetMembers(GetSetMembers value) {
        return new JAXBElement<GetSetMembers>(_GetSetMembers_QNAME, GetSetMembers.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetSetMembersResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetSetMembersResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://dps.exlibris.com/", name = "getSetMembersResponse")
    public JAXBElement<GetSetMembersResponse> createGetSetMembersResponse(GetSetMembersResponse value) {
        return new JAXBElement<GetSetMembersResponse>(_GetSetMembersResponse_QNAME, GetSetMembersResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RunProcess }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link RunProcess }{@code >}
     */
    @XmlElementDecl(namespace = "http://dps.exlibris.com/", name = "runProcess")
    public JAXBElement<RunProcess> createRunProcess(RunProcess value) {
        return new JAXBElement<RunProcess>(_RunProcess_QNAME, RunProcess.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RunProcessOnPids }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link RunProcessOnPids }{@code >}
     */
    @XmlElementDecl(namespace = "http://dps.exlibris.com/", name = "runProcessOnPids")
    public JAXBElement<RunProcessOnPids> createRunProcessOnPids(RunProcessOnPids value) {
        return new JAXBElement<RunProcessOnPids>(_RunProcessOnPids_QNAME, RunProcessOnPids.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RunProcessOnPidsResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link RunProcessOnPidsResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://dps.exlibris.com/", name = "runProcessOnPidsResponse")
    public JAXBElement<RunProcessOnPidsResponse> createRunProcessOnPidsResponse(RunProcessOnPidsResponse value) {
        return new JAXBElement<RunProcessOnPidsResponse>(_RunProcessOnPidsResponse_QNAME, RunProcessOnPidsResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RunProcessResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link RunProcessResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://dps.exlibris.com/", name = "runProcessResponse")
    public JAXBElement<RunProcessResponse> createRunProcessResponse(RunProcessResponse value) {
        return new JAXBElement<RunProcessResponse>(_RunProcessResponse_QNAME, RunProcessResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link UpdateSetMembers }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link UpdateSetMembers }{@code >}
     */
    @XmlElementDecl(namespace = "http://dps.exlibris.com/", name = "updateSetMembers")
    public JAXBElement<UpdateSetMembers> createUpdateSetMembers(UpdateSetMembers value) {
        return new JAXBElement<UpdateSetMembers>(_UpdateSetMembers_QNAME, UpdateSetMembers.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link UpdateSetMembersResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link UpdateSetMembersResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://dps.exlibris.com/", name = "updateSetMembersResponse")
    public JAXBElement<UpdateSetMembersResponse> createUpdateSetMembersResponse(UpdateSetMembersResponse value) {
        return new JAXBElement<UpdateSetMembersResponse>(_UpdateSetMembersResponse_QNAME, UpdateSetMembersResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link UserAuthorizeException }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link UserAuthorizeException }{@code >}
     */
    @XmlElementDecl(namespace = "http://dps.exlibris.com/", name = "UserAuthorizeException")
    public JAXBElement<UserAuthorizeException> createUserAuthorizeException(UserAuthorizeException value) {
        return new JAXBElement<UserAuthorizeException>(_UserAuthorizeException_QNAME, UserAuthorizeException.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ProcessException }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ProcessException }{@code >}
     */
    @XmlElementDecl(namespace = "http://dps.exlibris.com/", name = "ProcessException")
    public JAXBElement<ProcessException> createProcessException(ProcessException value) {
        return new JAXBElement<ProcessException>(_ProcessException_QNAME, ProcessException.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link SetNotValidException }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link SetNotValidException }{@code >}
     */
    @XmlElementDecl(namespace = "http://dps.exlibris.com/", name = "SetNotValidException")
    public JAXBElement<SetNotValidException> createSetNotValidException(SetNotValidException value) {
        return new JAXBElement<SetNotValidException>(_SetNotValidException_QNAME, SetNotValidException.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link InvalidIEException }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link InvalidIEException }{@code >}
     */
    @XmlElementDecl(namespace = "http://dps.exlibris.com/", name = "InvalidIEException")
    public JAXBElement<InvalidIEException> createInvalidIEException(InvalidIEException value) {
        return new JAXBElement<InvalidIEException>(_InvalidIEException_QNAME, InvalidIEException.class, null, value);
    }

}
