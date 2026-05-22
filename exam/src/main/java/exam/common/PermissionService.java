package exam.common;

import exam.entity.SubmitReq;
import org.springframework.stereotype.Component;

@Component
public class PermissionService {

    public boolean checkPermission(SubmitReq taxReq) {
        return true;
    }

}
