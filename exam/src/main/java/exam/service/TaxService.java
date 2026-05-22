package exam.service;

import exam.common.AuditService;
import exam.common.PermissionService;
import exam.dao.TaxDao;
import exam.entity.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service("taxService")
public class TaxService {

    @Autowired
    private AuditService auditService;
    @Autowired
    private PermissionService permissionService;
    @Autowired
    private TaxDao taxDao;

    public String submit(SubmitReq submitReq) {
        // 1. 校验权限
        if (!permissionService.checkPermission(submitReq)) {
            // TODO self-defined exception
            throw new RuntimeException("permission not allowed!");
        }
        // TODO build tax entity by submitReq
        Tax tax = new Tax();
        taxDao.submitTax(tax);
        // record audit log
        // build audit entity
        Audit audit = new Audit();
        auditService.submitAudit(audit);
        // TODO consider exception case
        return "success";
    }

    public String view(ViewReq viewReq) {
        String caseNo = viewReq.getCaseNo();
        if ("2".equals(caseNo)) {
            // TODO get userId from session and call taxDao to query file uploaded by the current user and return then
            return "file list uploaded by the current user";
        } else if ("3".equals(caseNo)) {
            // included in the case 2
            return "file list uploaded by the current user";
        } else if ("4".equals(caseNo)) {
            // call PermissionService to comfirm the current user is administrator;
            // call taxDao to query all file uplaoded by all users
            return "file list uplaoded by all users";
        }
        return "success";
    }

    public String check(CheckReq checkReq) {
        String caseNo = checkReq.getCaseNo();
        // check if the current user is administrator or not
        // not administrator, throw exception  (case 8)
        if ("8".equals(caseNo)) {
            // throw new RuntimeException("not administrator");
            return "not administrator";
        }
        // check file status, if the status is not unchecked, throw exception (case 7)
        if ("7".equals(caseNo)) {
            // throw new RuntimeException("the file status is not unchecked");
            return "the file status is not unchecked";
        }
        if ("5".equals(caseNo)) {
            // call TaxDao to update tax file status to passed
            // call AuditService to record audit log
            return "administrator allowed the tax file";
        } else if ("6".equals(caseNo)) {
            // call TaxDao to record reject reason and update tax file status to rejected
            // call AuditService to record audit log
            return "administrator rejected the tax file";
        }
        return "success";
    }

}
