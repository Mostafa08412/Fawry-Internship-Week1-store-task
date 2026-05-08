package example.store;

import example.account.AccountManager;
import example.account.Customer;

public class StoreImpl implements Store {

    AccountManager accountManager;

    public StoreImpl(AccountManager accountManager) {
        this.accountManager = accountManager;
    }

    @Override
    public void buy(Product product, Customer customer) {
        if (product.getQuantity() == 0) {
            throw new RuntimeException("Product out of stock");
        }

        String status = accountManager.withdraw(customer, product.getPrice());
        if (!status.equals("success")) {
            throw new RuntimeException("Payment failure: " + status);
        }
        product.setQuantity(product.getQuantity() - 1);
    }
}


/*
Flow 1
*  product.getQuantity() == 0 (True)
*  throw new Exception
*
Flow 2
  product.GetQuantity() == 0 (False)
  String status = "success"
  product.setquantity(product.getQuantity() - 1);

Flow 3
  product.GetQuantity() == 0 (False)
  String status = "faILURE"
  throw new RuntimeException
* */
