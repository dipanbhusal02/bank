import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

public class Bank {
    HashMap<String, Account> accounts = new HashMap<>();

    public Bank(String name) {

    }

    public String getBankName() {
        return "My Developers Bank";
    }

    public List<String> getAllAccountsNames() {
        List<String> names = new ArrayList<>();
        for (Account acc : accounts.values()) {
            names.add(acc.getUserName());

        }
            return names;


    }

    public void addAccount(String name, int acnumber) {
        Account account = new Account(name, String.valueOf(acnumber));
        accounts.put(String.valueOf(acnumber), account);
    }

    public void removeAccount(int acnumber) {
        Account account = accounts.get(String.valueOf(acnumber));
        if (accounts.containsKey(String.valueOf(acnumber))) {
            accounts.remove(String.valueOf(acnumber), account);
            System.out.println("Account " + acnumber + " has been removed");

        }

    }
}
