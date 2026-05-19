import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Task1 {

    public List<LoanAccount> getOverdueLoans(List<LoanAccount> accounts) {
       // loanAccount can be a Dto here , with getter and setter methood.
    	
        // FIX: Initialize list instead of null to avoid NullPointerException 
        List<LoanAccount> result = new ArrayList<>();

        // FIX : if accounts is already null then simply return results.
        if (accounts == null) 
        {
            return result;
        }

        Date today = new Date(); // get the current date.

        for (LoanAccount account : accounts) 
        {
            // FIX: Skip null account objects to avoid NullPointerException
            if (account == null) 
            {
                continue;
            }
            // FIX: dueDate may be null for restructured accounts
            // Check for null before calling before()
            if (account.getDueDate() != null && account.getDueDate().before(today)) 
            {
                // Existing logic retained:
                // only overdue loans with positive outstanding balance
                if (account.getOutstandingBalance() > 0) 
                {
                    result.add(account);
                }
            }
        }

        return result;
    }
}