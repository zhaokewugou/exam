package exam.dao;

import exam.entity.Tax;
import org.springframework.stereotype.Repository;

@Repository
public class TaxDao {

    public String submitTax(Tax tax) {
        // TODO write tax data to database
        return "success";
    }

}
