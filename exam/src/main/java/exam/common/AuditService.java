package exam.common;

import exam.entity.Audit;
import org.springframework.stereotype.Component;

@Component
public class AuditService {

    public String submitAudit(Audit audit) {
        // TODO write audit data to database
        return "success";
    }

}
