import proxy.Account;
import proxy.BankAccountService;
import proxy.BankWs;

import java.util.List;

public class ClientWS {

    public static void main(String[] args) {
        BankAccountService proxyws = new BankWs().getBankAccountServicePort();
        System.out.println(proxyws.conversionEuroToDh(100));
        System.out.println("----------------------------");
        Account account = proxyws.getAccount(3);
        System.out.println(account.getCode());
        System.out.println(account.getBalance());
        System.out.println(account.getCreateAt());
        System.out.println("----------------------------");
        List<Account> accounts = proxyws.getAccounts();
        for (Account a : accounts) {
            System.out.println(a.getCode() + " " + a.getBalance() + " at " + a.getCreateAt() );
        }
    }
}
