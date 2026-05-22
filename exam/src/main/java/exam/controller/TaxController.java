package exam.controller;

import exam.entity.CheckReq;
import exam.entity.SubmitReq;
import exam.entity.SubmitResp;
import exam.entity.ViewReq;
import exam.service.TaxService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class TaxController {

    @Autowired
    private TaxService taxService;

    @GetMapping("/submit")
    public String submit() {
        // TODO post request
        SubmitReq submitReq = new SubmitReq();
        taxService.submit(submitReq);
        // TODO build submit response
        // SubmitResp submitResp = new SubmitResp();
        return "success";
    }

    @GetMapping("/view")
    public String viewTaxFile(@RequestParam String caseNo) {
        ViewReq viewReq = new ViewReq();
        viewReq.setCaseNo(caseNo);
        return taxService.view(viewReq);
    }

    @GetMapping("/check")
    public String checkTaxFile(@RequestParam String caseNo) {
        CheckReq checkReq = new CheckReq();
        checkReq.setCaseNo(caseNo);
        return taxService.check(checkReq);
    }

}
